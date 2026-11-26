package com.cf.ucenter.auth.service.impl;

import com.cf.framework.domain.ucenter.ext.UserBasicInfo;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.crypto.RSASSASigner;
import com.nimbusds.jose.crypto.RSASSAVerifier;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.net.URL;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * JWT 令牌服务，替代 Spring Security OAuth2 的 JwtAccessTokenConverter。
 */
@Service
public class JwtTokenService {

    @Value("${encrypt.key-store.location:classpath:/xc.keystore}")
    private String keyStoreLocation;
    @Value("${encrypt.key-store.secret:xuechengkeystore}")
    private String keyStoreSecret;
    @Value("${encrypt.key-store.alias:xckey}")
    private String keyStoreAlias;
    @Value("${encrypt.key-store.password:xuecheng}")
    private String keyStorePassword;

    private volatile RSAKey rsaKey;

    private RSAKey getRsaKey() {
        if (rsaKey == null) {
            synchronized (this) {
                if (rsaKey == null) {
                    rsaKey = loadRsaKey();
                }
            }
        }
        return rsaKey;
    }

    private RSAKey loadRsaKey() {
        try {
            Resource resource = resolveResource(keyStoreLocation);
            KeyStore keyStore;
            try {
                keyStore = loadKeyStore(resource, "JKS");
            } catch (Exception e) {
                keyStore = loadKeyStore(resource, "PKCS12");
            }
            PrivateKey privateKey = (PrivateKey) keyStore.getKey(keyStoreAlias, keyStorePassword.toCharArray());
            Certificate certificate = keyStore.getCertificate(keyStoreAlias);
            PublicKey publicKey = certificate.getPublicKey();
            return new RSAKey.Builder((java.security.interfaces.RSAPublicKey) publicKey)
                    .privateKey(privateKey)
                    .keyID("cf-key")
                    .build();
        } catch (Exception e) {
            throw new IllegalStateException("加载JWT密钥失败", e);
        }
    }

    private KeyStore loadKeyStore(Resource resource, String type) throws Exception {
        KeyStore keyStore = KeyStore.getInstance(type);
        try (InputStream inputStream = resource.getInputStream()) {
            keyStore.load(inputStream, keyStoreSecret.toCharArray());
        }
        return keyStore;
    }

    private Resource resolveResource(String location) throws Exception {
        if (location.startsWith("classpath:")) {
            return new ClassPathResource(location.substring("classpath:".length()));
        }
        return new UrlResource(new URL(location));
    }

    /**
     * 生成访问令牌
     */
    public String createAccessToken(UserJwt userJwt, String clientId, String scope, long expiresIn) {
        Map<String, Object> claims = buildUserClaims(userJwt);
        claims.put("client_id", clientId);
        claims.put("scope", scope);
        claims.put("grant_type", "password");
        claims.put("jti", UUID.randomUUID().toString().replace("-", ""));
        return sign(claims, expiresIn);
    }

    /**
     * 生成刷新令牌
     */
    public String createRefreshToken(UserJwt userJwt, String clientId, String scope, long expiresIn) {
        Map<String, Object> claims = buildUserClaims(userJwt);
        claims.put("client_id", clientId);
        claims.put("scope", scope);
        claims.put("grant_type", "refresh_token");
        claims.put("jti", UUID.randomUUID().toString().replace("-", ""));
        return sign(claims, expiresIn);
    }

    /**
     * 根据基础用户信息生成jwt令牌
     */
    public String createToken(UserBasicInfo userBasicInfo, long expiresIn) {
        Map<String, Object> claims = new LinkedHashMap<>();
        claims.put("user_name", userBasicInfo.getUsername());
        claims.put("name", userBasicInfo.getName());
        claims.put("id", userBasicInfo.getId());
        claims.put("utype", userBasicInfo.getUtype());
        claims.put("userpic", userBasicInfo.getUserpic());
        claims.put("companyId", userBasicInfo.getCompanyId());
        claims.put("roleFlag", userBasicInfo.getRoleFlag());
        claims.put("lastLoginTime", userBasicInfo.getLastLoginTime());
        claims.put("authorities", userBasicInfo.getAuthorities() == null ? new ArrayList<String>() : userBasicInfo.getAuthorities());
        claims.put("jti", UUID.randomUUID().toString().replace("-", ""));
        return sign(claims, expiresIn);
    }

    private Map<String, Object> buildUserClaims(UserJwt userJwt) {
        Map<String, Object> claims = new LinkedHashMap<>();
        claims.put("user_name", userJwt.getUsername());
        claims.put("name", userJwt.getName());
        claims.put("id", userJwt.getId());
        claims.put("utype", userJwt.getUtype());
        claims.put("userpic", userJwt.getUserpic());
        claims.put("companyId", userJwt.getCompanyId());
        claims.put("roleFlag", userJwt.getRoleFlag());
        claims.put("lastLoginTime", userJwt.getLastLoginTime());
        List<String> authorities = new ArrayList<>();
        for (GrantedAuthority authority : userJwt.getAuthorities()) {
            authorities.add(authority.getAuthority());
        }
        claims.put("authorities", authorities);
        return claims;
    }

    private String sign(Map<String, Object> claims, long expiresIn) {
        long now = System.currentTimeMillis() / 1000;
        Date issueTime = new Date(now * 1000);
        Date expirationTime = new Date((now + expiresIn) * 1000);
        JWTClaimsSet.Builder claimsBuilder = new JWTClaimsSet.Builder();
        claims.forEach(claimsBuilder::claim);
        JWTClaimsSet claimsSet = claimsBuilder
                .issueTime(issueTime)
                .expirationTime(expirationTime)
                .build();
        try {
            JWSHeader header = new JWSHeader.Builder(JWSAlgorithm.RS256)
                    .keyID(getRsaKey().getKeyID())
                    .build();
            SignedJWT signedJWT = new SignedJWT(header, claimsSet);
            signedJWT.sign(new RSASSASigner(getRsaKey()));
            return signedJWT.serialize();
        } catch (Exception e) {
            throw new IllegalStateException("生成JWT令牌失败", e);
        }
    }

    /**
     * 校验令牌并返回claims，校验失败抛出异常
     */
    public JWTClaimsSet verify(String token) throws Exception {
        SignedJWT signedJWT = SignedJWT.parse(token);
        RSASSAVerifier verifier = new RSASSAVerifier(getRsaKey().toRSAPublicKey());
        if (!signedJWT.verify(verifier)) {
            throw new IllegalArgumentException("jwt verify failed");
        }
        JWTClaimsSet claimsSet = signedJWT.getJWTClaimsSet();
        Date expirationTime = claimsSet.getExpirationTime();
        if (expirationTime != null && expirationTime.before(new Date())) {
            throw new IllegalArgumentException("jwt expired");
        }
        return claimsSet;
    }

    public String getJti(String token) throws Exception {
        return SignedJWT.parse(token).getJWTClaimsSet().getJWTID();
    }

    public boolean isRefreshToken(String token) throws Exception {
        return "refresh_token".equals(SignedJWT.parse(token).getJWTClaimsSet().getStringClaim("grant_type"));
    }
}

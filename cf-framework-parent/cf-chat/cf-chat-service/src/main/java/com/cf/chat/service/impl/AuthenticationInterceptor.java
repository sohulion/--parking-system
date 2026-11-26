package com.cf.chat.service.impl;

import com.alibaba.fastjson.JSON;
import com.cf.framework.domain.ucenter.ext.UserBasicInfo;
import com.cf.framework.domain.ucenter.response.AuthCode;
import com.cf.framework.exception.ExceptionCast;
import com.nimbusds.jose.JWSVerifier;
import com.nimbusds.jose.crypto.RSASSAVerifier;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jwt.SignedJWT;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.stream.Collectors;

@Component
public class AuthenticationInterceptor{

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    public UserBasicInfo parseJwt(String jwt) throws Exception
    {
        Resource resource = new ClassPathResource("publickey.txt");
        InputStreamReader inputStreamReader = new InputStreamReader(resource.getInputStream());


        BufferedReader br = new BufferedReader(inputStreamReader);
        String publickey = br.lines().collect(Collectors.joining("\n"));

        //校验jwt令牌
        SignedJWT signedJWT = SignedJWT.parse(jwt);
        JWSVerifier verifier = new RSASSAVerifier(RSAKey.parse(publickey).toRSAPublicKey());
        if (!signedJWT.verify(verifier)) {
            throw new Exception("jwt verify failed");
        }
        UserBasicInfo userBasicInfo = JSON.parseObject(signedJWT.getJWTClaimsSet().toJSONObject().toString(), UserBasicInfo.class);
        if(!stringRedisTemplate.boundSetOps("user:"+userBasicInfo.getUsername()).isMember(jwt)){
            ExceptionCast.cast(AuthCode.AUTH_LOGIN_TOKEN_EXPIRED);
        }
        return userBasicInfo;
    }
}

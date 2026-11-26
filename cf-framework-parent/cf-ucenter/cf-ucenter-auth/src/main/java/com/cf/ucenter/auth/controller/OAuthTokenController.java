package com.cf.ucenter.auth.controller;

import com.cf.ucenter.auth.service.impl.JwtTokenService;
import com.cf.ucenter.auth.service.impl.UserDetailsServiceImpl;
import com.cf.ucenter.auth.service.impl.UserJwt;
import com.cf.ucenter.domain.CfUser;
import com.cf.ucenter.service.CfUserService;
import com.nimbusds.jwt.JWTClaimsSet;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 兼容原 /oauth/token 协议的令牌端点。
 */
@RestController
@RequestMapping("/oauth")
public class OAuthTokenController {

    private static final long DEFAULT_ACCESS_TOKEN_VALIDITY = 43200L;
    private static final long DEFAULT_REFRESH_TOKEN_VALIDITY = 2592000L;

    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private JwtTokenService jwtTokenService;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private UserDetailsServiceImpl userDetailsService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @DubboReference(version = "1.0.0", retries = 0, timeout = 5000, check = false)
    private CfUserService cfUserService;

    @PostMapping("/token")
    public ResponseEntity<Map<String, Object>> token(HttpServletRequest request) {
        Map<String, String> params = new LinkedHashMap<>();
        request.getParameterMap().forEach((key, values) -> {
            if (values != null && values.length > 0) {
                params.put(key, values[0]);
            }
        });
        String[] clientCredentials = resolveClientCredentials(request, params);
        Map<String, Object> clientDetails = loadClientDetails(clientCredentials[0]);
        if (clientDetails == null || !matchesClientSecret(clientCredentials[1], clientDetails)) {
            return error(HttpStatus.UNAUTHORIZED, "invalid_client", "客户端认证失败");
        }

        String grantType = params.getOrDefault("grant_type", "password");
        try {
            if ("refresh_token".equals(grantType)) {
                return refreshToken(params, clientDetails);
            }
            return passwordToken(params, clientDetails);
        } catch (Exception e) {
            return error(HttpStatus.BAD_REQUEST, "invalid_grant", e.getMessage() == null ? "认证失败" : e.getMessage());
        }
    }

    @PostMapping("/check_token")
    public ResponseEntity<Map<String, Object>> checkToken(HttpServletRequest request) {
        String token = request.getParameter("token");
        if (token == null) {
            return error(HttpStatus.BAD_REQUEST, "invalid_request", "缺少token参数");
        }
        try {
            JWTClaimsSet claimsSet = jwtTokenService.verify(token);
            return ResponseEntity.ok(new LinkedHashMap<>(claimsSet.getClaims()));
        } catch (Exception e) {
            return error(HttpStatus.BAD_REQUEST, "invalid_token", "令牌无效");
        }
    }

    private ResponseEntity<Map<String, Object>> passwordToken(Map<String, String> params, Map<String, Object> clientDetails) throws Exception {
        String username = params.get("username");
        String password = params.get("password");
        if (username == null || password == null) {
            return error(HttpStatus.BAD_REQUEST, "invalid_request", "用户名或密码不能为空");
        }
        UserJwt userJwt;
        if ("sms".equals(params.get("auth_type"))) {
            // 短信验证码已由 IntegrationAuthenticationFilter 校验
            CfUser cfUser = cfUserService.findByPhone(username);
            if (cfUser == null) {
                return error(HttpStatus.BAD_REQUEST, "invalid_grant", "该手机号未注册");
            }
            userJwt = userDetailsService.getUserDetails(cfUser);
        } else {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(username, password));
            userJwt = (UserJwt) authentication.getPrincipal();
        }
        return buildTokenResponse(userJwt, clientDetails);
    }

    private ResponseEntity<Map<String, Object>> refreshToken(Map<String, String> params, Map<String, Object> clientDetails) throws Exception {
        String refreshToken = params.get("refresh_token");
        if (refreshToken == null) {
            return error(HttpStatus.BAD_REQUEST, "invalid_request", "缺少refresh_token参数");
        }
        JWTClaimsSet claimsSet = jwtTokenService.verify(refreshToken);
        if (!"refresh_token".equals(claimsSet.getStringClaim("grant_type"))) {
            return error(HttpStatus.BAD_REQUEST, "invalid_grant", "刷新令牌无效");
        }
        String username = claimsSet.getStringClaim("user_name");
        UserDetails userDetails = userDetailsService.loadUserByUsername(username);
        if (userDetails == null) {
            return error(HttpStatus.BAD_REQUEST, "invalid_grant", "用户不存在");
        }
        return buildTokenResponse((UserJwt) userDetails, clientDetails);
    }

    private ResponseEntity<Map<String, Object>> buildTokenResponse(UserJwt userJwt, Map<String, Object> clientDetails) throws Exception {
        String clientId = String.valueOf(clientDetails.get("client_id"));
        String scope = clientDetails.get("scope") == null ? "all" : String.valueOf(clientDetails.get("scope"));
        long accessValidity = numberValue(clientDetails.get("access_token_validity"), DEFAULT_ACCESS_TOKEN_VALIDITY);
        long refreshValidity = numberValue(clientDetails.get("refresh_token_validity"), DEFAULT_REFRESH_TOKEN_VALIDITY);

        String accessToken = jwtTokenService.createAccessToken(userJwt, clientId, scope, accessValidity);
        String refreshToken = jwtTokenService.createRefreshToken(userJwt, clientId, scope, refreshValidity);

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("access_token", accessToken);
        body.put("token_type", "bearer");
        body.put("refresh_token", refreshToken);
        body.put("expires_in", accessValidity);
        body.put("scope", scope);
        body.put("jti", jwtTokenService.getJti(accessToken));
        return ResponseEntity.ok(body);
    }

    private String[] resolveClientCredentials(HttpServletRequest request, Map<String, String> params) {
        String authorization = request.getHeader("Authorization");
        if (authorization != null && authorization.startsWith("Basic ")) {
            String decoded = new String(Base64.getDecoder().decode(authorization.substring(6)), StandardCharsets.UTF_8);
            int index = decoded.indexOf(':');
            if (index > 0) {
                return new String[]{decoded.substring(0, index), decoded.substring(index + 1)};
            }
        }
        return new String[]{params.get("client_id"), params.get("client_secret")};
    }

    private Map<String, Object> loadClientDetails(String clientId) {
        if (clientId == null) {
            return null;
        }
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(
                "select client_id, client_secret, authorized_grant_types, scope, access_token_validity, refresh_token_validity "
                        + "from oauth_client_details where client_id = ?", clientId);
        return rows.isEmpty() ? null : rows.get(0);
    }

    private boolean matchesClientSecret(String rawSecret, Map<String, Object> clientDetails) {
        if (rawSecret == null) {
            return false;
        }
        Object stored = clientDetails.get("client_secret");
        if (stored == null) {
            return false;
        }
        String storedSecret = String.valueOf(stored);
        if (storedSecret.startsWith("$2a$") || storedSecret.startsWith("$2b$") || storedSecret.startsWith("$2y$")) {
            return passwordEncoder.matches(rawSecret, storedSecret);
        }
        return rawSecret.equals(storedSecret);
    }

    private long numberValue(Object value, long defaultValue) {
        if (value instanceof Number) {
            return ((Number) value).longValue();
        }
        if (value != null) {
            try {
                return Long.parseLong(String.valueOf(value));
            } catch (NumberFormatException ignored) {
                return defaultValue;
            }
        }
        return defaultValue;
    }

    private ResponseEntity<Map<String, Object>> error(HttpStatus status, String error, String description) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("error", error);
        body.put("error_description", description);
        return ResponseEntity.status(status).body(body);
    }
}

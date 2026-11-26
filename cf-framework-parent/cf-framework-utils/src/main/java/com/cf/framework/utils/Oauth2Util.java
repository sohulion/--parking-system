package com.cf.framework.utils;

import com.alibaba.fastjson.JSON;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import org.apache.commons.lang3.StringUtils;

import jakarta.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

/**
 * Created by mrt on 2026/11/23.
 */
public class Oauth2Util {

    public static Map<String,String> getJwtClaimsFromHeader(HttpServletRequest request) {
        if (request == null) {
            return null;
        }
        //取出头信息
        String authorization = request.getHeader("Authorization");
        if (StringUtils.isEmpty(authorization) || authorization.indexOf("Bearer") < 0) {
            return null;
        }
        //从Bearer 后边开始取出token
        String token = authorization.substring(7);
        Map<String,String> map = null;
        try {
            //解析jwt
            SignedJWT signedJWT = SignedJWT.parse(token);
            JWTClaimsSet claims = signedJWT.getJWTClaimsSet();
            //将jwt转为Map
            map = new HashMap<>();
            for (Map.Entry<String, Object> entry : claims.getClaims().entrySet()) {
                Object value = entry.getValue();
                map.put(entry.getKey(), value == null ? null
                        : (value instanceof String ? (String) value : JSON.toJSONString(value)));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return map;
    }
}

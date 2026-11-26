package com.cf.ucenter.auth.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.alibaba.fastjson.JSON;
import com.cf.framework.domain.response.CommonCode;
import com.cf.framework.domain.ucenter.ext.AuthToken;
import com.cf.framework.domain.ucenter.ext.UserBasicInfo;
import com.cf.framework.domain.ucenter.response.AuthCode;
import com.cf.framework.domain.ucenter.response.UcenterCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.framework.utils.IdWorker;
import com.cf.framework.utils.SpringUtil;
import com.cf.framework.utils.StringTools;
import com.cf.sms.service.SmsService;
import com.cf.ucenter.dao.mapper.CfAuthMapper;
import com.cf.ucenter.dao.mapper.CfUserAuthMapper;
import com.cf.ucenter.domain.*;
import com.cf.ucenter.request.CfAuthQuery;
import com.cf.ucenter.request.CfRoleAuthQuery;
import com.cf.ucenter.service.AuthService;
import com.cf.ucenter.service.CfRoleAuthService;
import com.cf.ucenter.service.CfUserService;
import com.github.pagehelper.PageHelper;
import com.nimbusds.jwt.JWTClaimsSet;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.ResponseErrorHandler;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * @author Administrator
 * @version 1.0
 **/
@DubboService(version = "1.0.0", loadbalance = "roundrobin")
public class AuthServiceImpl implements AuthService {

    @Value("${auth.tokenValiditySeconds}")
    int tokenValiditySeconds;
    @Autowired
    JwtTokenService jwtTokenService;
    @Autowired
    StringRedisTemplate stringRedisTemplate;
    @Autowired
    private CfAuthMapper cfAuthMapper;
    @Autowired
    private CfUserAuthMapper cfUserAuthMapper;
    @Autowired
    IdWorker idWorker;
    @Autowired
    RestTemplate restTemplate;
    @DubboReference(version = "1.0.0", retries = 0, timeout = 5000, check = false)
    private CfRoleAuthService cfRoleAuthService;

    @DubboReference(version = "1.0.0", retries = 0, timeout = 5000, check = false)
    private SmsService smsService;
    @DubboReference(version = "1.0.0", retries = 0, timeout = 5000, check = false)
    private CfUserService cfUserService;

    public final static Long loginTimeOut = 604800l;

    //用户认证申请令牌，将令牌存储到redis
    public AuthToken login(String username, String password, String clientId, String clientSecret) {

        //请求spring security申请令牌
        AuthToken authToken = this.applyToken(username, password, clientId, clientSecret, "password");
        if(authToken == null){
            ExceptionCast.cast(AuthCode.AUTH_LOGIN_APPLYTOKEN_FAIL);
        }
//        //用户身份令牌
//        String access_token = authToken.getAccess_token();
//        //存储到redis中的内容
//        String jsonString = JSON.toJSONString(authToken);
//        //将令牌存储到redis
//        boolean result = this.saveToken(access_token, jsonString, tokenValiditySeconds);
//        if (!result) {
//            ExceptionCast.cast(AuthCode.AUTH_LOGIN_TOKEN_SAVEFAIL);
//        }

        stringRedisTemplate.boundSetOps("user:"+username).add(authToken.getJwt_token());
        stringRedisTemplate.expire("user:"+username, AuthServiceImpl.loginTimeOut, TimeUnit.SECONDS);

        return authToken;

    }

    @Override
    public AuthToken loginByPhone(String phone, String smsCode, String clientId, String clientSecret) {
        //请求spring security申请令牌
        AuthToken authToken = this.applyToken(phone, smsCode, clientId, clientSecret, "sms");
        if(authToken == null){
            ExceptionCast.cast(AuthCode.AUTH_LOGIN_APPLYTOKEN_FAIL);
        }
        CfUser cfUser = cfUserService.findByPhone(phone);
        if(cfUser==null){
            ExceptionCast.cast(UcenterCode.PHONE_IS_NOT_REGISTERED);
        }
        stringRedisTemplate.boundSetOps("user:"+phone).add(authToken.getJwt_token());
        stringRedisTemplate.expire("user:"+phone, AuthServiceImpl.loginTimeOut, TimeUnit.SECONDS);

        return authToken;
    }

    /**
     *
     * @param access_token 用户身份令牌
     * @param content  内容就是AuthToken对象的内容
     * @param ttl 过期时间
     * @return
     */
    private boolean saveToken(String access_token,String content,long ttl){
        String key = "user_token:" + access_token;
        stringRedisTemplate.boundValueOps(key).set(content,ttl, TimeUnit.SECONDS);
        Long expire = stringRedisTemplate.getExpire(key, TimeUnit.SECONDS);
        return expire>0;
    }
    //删除token
    public boolean delToken(String access_token){
        String key = "user_token:" + access_token;
        stringRedisTemplate.delete(key);
        return true;
    }

    public void logout(String tokenString) {
        // JWT 为无状态令牌，服务端无需保存或注销
    }

    //从redis查询令牌
    public AuthToken getUserToken(String token){
        String key = "user_token:" + token;
        //从redis中取到令牌信息
        String value = stringRedisTemplate.opsForValue().get(key);
        //转成对象
        try {
            AuthToken authToken = JSON.parseObject(value, AuthToken.class);
            return authToken;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

    }
    //申请令牌
    private AuthToken applyToken(String username, String password, String clientId, String clientSecret, String grantType){
        //从eureka中获取认证服务的地址（因为spring security在认证服务中）
        //从eureka中获取认证服务的一个实例的地址
//        ServiceInstance serviceInstance = loadBalancerClient.choose(XcServiceList.XC_SERVICE_UCENTER_AUTH);
        //此地址就是http://ip:port
//        URI uri = serviceInstance.getUri();
        //令牌申请的地址 http://localhost:40400/auth/oauth/token
        String authUrl = "http://localhost:8082/auth/oauth/token";
        //定义header
        LinkedMultiValueMap<String, String> header = new LinkedMultiValueMap<>();
        String httpBasic = getHttpBasic(clientId, clientSecret);
        header.add("Authorization",httpBasic);

        //定义body
        LinkedMultiValueMap<String, String> body = new LinkedMultiValueMap<>();
        body.add("grant_type","password");
        body.add("username",username);
        body.add("password",password);
        body.add("auth_type",grantType);

        HttpEntity<MultiValueMap<String, String>> httpEntity = new HttpEntity<>(body, header);
        //String url, HttpMethod method, @Nullable HttpEntity<?> requestEntity, Class<T> responseType, Object... uriVariables

        //设置restTemplate远程调用时候，对400和401不让报错，正确返回数据
        restTemplate.setErrorHandler(new ResponseErrorHandler() {
            @Override
            public boolean hasError(ClientHttpResponse response) throws IOException {
                return false;
            }

            @Override
            public void handleError(ClientHttpResponse response) throws IOException {
            }
        });

        ResponseEntity<Map> exchange = restTemplate.exchange(authUrl, HttpMethod.POST, httpEntity, Map.class);

        //申请令牌信息
        Map bodyMap = exchange.getBody();
        if(bodyMap == null ||
            bodyMap.get("access_token") == null ||
                bodyMap.get("refresh_token") == null ||
                bodyMap.get("jti") == null){

            //解析spring security返回的错误信息
            if(bodyMap!=null && bodyMap.get("error_description")!=null){
                String error_description = (String) bodyMap.get("error_description");
                if(error_description.indexOf("UserDetailsServiceImpl returned null")>=0){
                    ExceptionCast.cast(AuthCode.AUTH_ACCOUNT_NOTEXISTS);
                }else if(error_description.indexOf("坏的凭证")>=0){
                    ExceptionCast.cast(AuthCode.AUTH_CREDENTIAL_ERROR);
                }
            }


            return null;
        }
        AuthToken authToken = new AuthToken();
        authToken.setAccess_token((String) bodyMap.get("jti"));//用户身份令牌
        authToken.setRefresh_token((String) bodyMap.get("refresh_token"));//刷新令牌
        authToken.setJwt_token((String) bodyMap.get("access_token"));//jwt令牌
        return authToken;
    }

    @Override
    public AuthToken createJwtToken(UserBasicInfo userBasicInfo) {
        //jwt令牌的内容
        userBasicInfo.setUserpic(StringTools.getRandomString("",10));
        //生成jwt令牌
        AuthToken authToken = new AuthToken();
        Long exp = userBasicInfo.getExp()!=null && userBasicInfo.getExp().longValue()>0 ? userBasicInfo.getExp() : AuthServiceImpl.loginTimeOut;
        authToken.setJwt_token(jwtTokenService.createToken(userBasicInfo, exp));
        stringRedisTemplate.opsForSet().pop("user:"+userBasicInfo.getUsername());
        stringRedisTemplate.boundSetOps("user:"+userBasicInfo.getUsername()).add(authToken.getJwt_token());
        stringRedisTemplate.expire("user:"+userBasicInfo.getUsername(), exp, TimeUnit.SECONDS);
        return authToken;
    }

    //获取httpbasic的串
    private String getHttpBasic(String clientId,String clientSecret){
        String string = clientId+":"+clientSecret;
        //将串进行base64编码
        return "Basic "+ java.util.Base64.getEncoder().encodeToString(string.getBytes(java.nio.charset.StandardCharsets.UTF_8));
    }

    @Override
    public String checkJwtToken(String jwtString) {
        try {
            JWTClaimsSet claimsSet = jwtTokenService.verify(jwtString);
            UserBasicInfo userBasicInfo = JSON.parseObject(claimsSet.toJSONObject().toString(), UserBasicInfo.class);
            if(userBasicInfo.getExp()!=null && userBasicInfo.getExp()*1000<=System.currentTimeMillis()){
                ExceptionCast.cast(AuthCode.AUTH_LOGIN_TOKEN_EXPIRED);
            }
            return claimsSet.toJSONObject().toString();
        } catch (Exception e) {
            ExceptionCast.cast(AuthCode.AUTH_LOGIN_TOKEN_EXPIRED);
            return null;
        }
    }

    @Override
    public List<CfAuth> recursiveQuery(Byte authLevel, String whereVal) {
        QueryWrapper<CfAuth> cfAuthExample = Wrappers.query();
        QueryWrapper<CfAuth> criteria = cfAuthExample;
        criteria.eq("level", authLevel);
        if(authLevel==1){
            criteria.eq("module", whereVal);
        }else if(authLevel==2){
            criteria.eq("controller", whereVal);
        }
        cfAuthExample.orderByAsc("sort_index");
        List<CfAuth> cfAuths = cfAuthMapper.selectList(cfAuthExample);
        if(cfAuths!=null && authLevel<2){
            if(authLevel==0){
                Integer index = 0;
                for (CfAuth cfAuth: cfAuths){
                    List<CfAuth> cfAuthsChildren = recursiveQuery((byte) (authLevel + 1), cfAuth.getModule());
                    cfAuths.get(index).setChildren(cfAuthsChildren);
                    index++;
                }
            }else if(authLevel==1){
                Integer index = 0;
                for (CfAuth cfAuth: cfAuths){
                    List<CfAuth> cfAuthsChildren = recursiveQuery((byte) (authLevel + 1), cfAuth.getController());
                    cfAuths.get(index).setChildren(cfAuthsChildren);
                    index++;
                }
            }
        }
        return cfAuths;
    }

    @Override
    public List<CfAuth> getAuthsByUid(String uid) {
        List<CfAuth> cfAuths = selectByUidAndLevel(uid, (byte) 0, true);
        if(cfAuths==null){
            return null;
        }
        return cfAuths;
    }

    @Override
    public List<CfAuth> selectByUidAndLevel(String uid, Byte level, Boolean recursive) {
        List<CfAuth> cfAuths = cfAuthMapper.selectByUidAndRoleIdAndLevel(uid, level);
        if(!recursive){
            return cfAuths;
        }
        if(recursive && level==0){
            Integer index = 0;
            for (CfAuth cfAuth: cfAuths){
                List<CfAuth> cfAuthsChildren = selectByUidAndModuleAndLevel(uid, cfAuth.getModule(), (byte) (level + 1), true);
                cfAuths.get(index).setChildren(cfAuthsChildren);
                index++;
            }
        }
        return cfAuths;
    }

    @Override
    public List<CfAuth> selectByUidAndModuleAndLevel(String uid, String module, Byte level, Boolean recursive) {
        if(!recursive){
            return cfAuthMapper.selectByUidAndModuleAndLevel(uid, module, level);
        }
        List<CfAuth> cfAuths = cfAuthMapper.selectByUidAndModuleAndLevel(uid, module, level);
        Integer index = 0;
        for (CfAuth cfAuth: cfAuths){
            List<CfAuth> cfAuthsChildren = selectByUidAndControllerAndLevel(uid, cfAuth.getController(), (byte) (level + 1));
            cfAuths.get(index).setChildren(cfAuthsChildren);
            index++;
        }
        return cfAuths;
    }

    @Override
    public List<CfAuth> selectByUidAndControllerAndLevel(String uid, String controller, Byte level) {
        return cfAuthMapper.selectByUidAndControllerAndLevel(uid, controller, level);
    }

    @Override
    public List<CfAuth> getAuthsByRoleId(String roleId) {
        List<CfAuth> cfAuths = selectByRoleIdAndLevel(roleId, (byte) 0, true);
        if(cfAuths==null){
            return null;
        }
        return cfAuths;
    }

    @Override
    public List<CfAuth> selectByRoleIdAndLevel(String roleId, Byte level, Boolean recursive) {
        if(!recursive){
            return cfAuthMapper.selectByRoleIdAndLevel(roleId, level);
        }
        List<CfAuth> cfAuths = cfAuthMapper.selectByRoleIdAndLevel(roleId, level);
        if(recursive && level==0){
            Integer index = 0;
            for (CfAuth cfAuth: cfAuths){
                List<CfAuth> cfAuthsChildren = selectByRoleIdAndModuleAndLevel(roleId, cfAuth.getModule(), (byte) (level + 1), true);
                cfAuths.get(index).setChildren(cfAuthsChildren);
                index++;
            }
        }
        return cfAuths;
    }

    @Override
    public List<CfAuth> selectByRoleIdAndModuleAndLevel(String roleId, String module, Byte level, Boolean recursive) {
        if(!recursive){
            return cfAuthMapper.selectByRoleIdAndModuleAndLevel(roleId, module, level);
        }
        List<CfAuth> cfAuths = cfAuthMapper.selectByRoleIdAndModuleAndLevel(roleId, module, level);
        Integer index = 0;
        for (CfAuth cfAuth: cfAuths){
            List<CfAuth> cfAuthsChildren = selectByRoleIdAndControllerAndLevel(roleId, cfAuth.getController(), (byte) (level + 1));
            cfAuths.get(index).setChildren(cfAuthsChildren);
            index++;
        }
        return cfAuths;
    }

    @Override
    public List<CfAuth> selectByRoleIdAndControllerAndLevel(String roleId, String controller, Byte level) {
        return cfAuthMapper.selectByRoleIdAndControllerAndLevel(roleId, controller, level);
    }

    @Override
    public CfAuth addAuth(CfAuth cfAuth) {
        cfAuth.setId(idWorker.nextId());
        makeAuthLevel(cfAuth);
        cfAuthMapper.insert(cfAuth);
        return cfAuth;
    }

    @Override
    public CfAuth updateAuth(CfAuth cfAuth) {
        CfAuth cfAuthOld = cfAuthMapper.selectById(cfAuth.getId());
        Boolean checkIsExistSubordinate = checkIsExistSubordinate(cfAuthOld);
        makeAuthLevel(cfAuth);
        if(checkIsExistSubordinate && !cfAuthOld.getLevel().equals(cfAuth.getLevel())){
            ExceptionCast.cast(AuthCode.AUTH_EXIST_SUBORDINATE_FORBID_MOVE);
        }
        cfAuthMapper.updateById(cfAuth);
        return cfAuth;
    }

    @Override
    public Integer deleteAuth(String id) {
        CfAuth cfAuth = cfAuthMapper.selectById(id);
        if(cfAuth==null){
            ExceptionCast.cast(CommonCode.NO_MORE_DATAS);
        }
        Boolean checkIsExistSubordinate = checkIsExistSubordinate(cfAuth);
        if(checkIsExistSubordinate){
            ExceptionCast.cast(AuthCode.AUTH_EXIST_SUBORDINATE);
        }
        return cfAuthMapper.deleteById(id);
    }

    @Override
    public CfAuth makeAuthLevel(CfAuth cfAuth) {
        if(StringUtils.isNotEmpty(cfAuth.getModule()) && StringUtils.isNotEmpty(cfAuth.getController()) && StringUtils.isNotEmpty(cfAuth.getMethod())){
            cfAuth.setLevel((byte)2);
            cfAuth.setPath(cfAuth.getModule()+"-"+cfAuth.getController()+"-"+cfAuth.getMethod());
            return cfAuth;
        }else if(StringUtils.isNotEmpty(cfAuth.getModule()) && StringUtils.isNotEmpty(cfAuth.getController()) && StringUtils.isEmpty(cfAuth.getMethod())){
            cfAuth.setLevel((byte)1);
            cfAuth.setPath(cfAuth.getModule()+"-"+cfAuth.getController());
            return cfAuth;
        }else if(StringUtils.isNotEmpty(cfAuth.getModule()) && StringUtils.isEmpty(cfAuth.getController()) && StringUtils.isEmpty(cfAuth.getMethod())){
            cfAuth.setLevel((byte)0);
            cfAuth.setPath(cfAuth.getModule());
            return cfAuth;
        }else{
            ExceptionCast.cast(AuthCode.AUTH_MODULE_CONTROLLER_METHOD_FORMAT_ERROR);
            return null;
        }
    }

    @Override
    public Boolean checkIsExistSubordinate(CfAuth cfAuth) {
        if(cfAuth.getLevel()<2){
            QueryWrapper<CfAuth> cfAuthExample = Wrappers.query();
            QueryWrapper<CfAuth> criteria = cfAuthExample;
            if(cfAuth.getLevel()==0){
                criteria.eq("level", (byte)1).eq("module", cfAuth.getModule());
            }else {
                criteria.eq("level", (byte)2).eq("module", cfAuth.getController());
            }
            List<CfAuth> cfAuths = cfAuthMapper.selectList(cfAuthExample);
            if(cfAuths!=null){
                return true;
            }
        }
        return false;
    }

    @Override
    public Integer addUserAuths(List<CfUserAuth> cfUserAuths) {
        return cfUserAuthMapper.batchInsert(cfUserAuths);
    }

    @Override
    public Integer deleteUserAuths(String uid) {
        QueryWrapper<CfUserAuth> cfUserAuthExample = Wrappers.query();
        QueryWrapper<CfUserAuth> criteria = cfUserAuthExample;
        criteria.eq("uid", uid);
        return cfUserAuthMapper.delete(cfUserAuthExample);
    }

    @Override
    public void flushUserAuths(List<CfUserAuth> cfUserAuths) {
        if(cfUserAuths==null || cfUserAuths.size()==0){
            ExceptionCast.cast(AuthCode.HAVE_NOT_USER_AUTH);
        }
        deleteUserAuths(cfUserAuths.get(0).getUid());
        addUserAuths(cfUserAuths);
    }

    @Override
    public void removeCheckPointDutyByUid(String uid) {
        cfUserAuthMapper.removeCheckPointDutyByUid(uid);
    }

    @Override
    public String[] getAuthPathByRoleId(String roleId) {
        return cfAuthMapper.getAuthPathByRoleId(roleId);
    }

    @Override
    public QueryWrapper<CfAuth> getExampleByQuery(CfAuthQuery cfAuthQuery) {
        QueryWrapper<CfAuth> cfAuthExample = Wrappers.query();

        QueryWrapper<CfAuth> criteria = cfAuthExample;
        if(cfAuthQuery.getIds()!=null && cfAuthQuery.getIds().size()>0){
            criteria.in("id", cfAuthQuery.getIds());
        }
        if(cfAuthQuery.getLevel()!=null){
            criteria.eq("level", cfAuthQuery.getLevel());
        }
        if(StringUtils.isNotEmpty(cfAuthQuery.getPath())){
            criteria.eq("path", cfAuthQuery.getPath());
        }
        if(StringUtils.isNotEmpty(cfAuthQuery.getModule())){
            criteria.eq("module", cfAuthQuery.getModule());
        }
        if(StringUtils.isNotEmpty(cfAuthQuery.getController())){
            criteria.eq("controller", cfAuthQuery.getController());
        }
        if(cfAuthQuery.getBreadcrumbHidden()!=null){
            criteria.eq("breadcrumb_hidden", cfAuthQuery.getBreadcrumbHidden());
        }
        if(cfAuthQuery.getShowMenu()!=null){
            criteria.eq("show_menu", cfAuthQuery.getShowMenu());
        }

        if(StringUtils.isNotEmpty(cfAuthQuery.getOrderBy())){
            cfAuthExample.last("order by " + cfAuthQuery.getOrderBy());
        }
        if(cfAuthQuery.getPage()!=null && cfAuthQuery.getSize()!=null){
            PageHelper.startPage(cfAuthQuery.getPage(), cfAuthQuery.getSize());
        }
        return cfAuthExample;
    }

    @Override
    public List<CfAuth> getListByQuery(CfAuthQuery cfAuthQuery) {
        return cfAuthMapper.selectList(getExampleByQuery(cfAuthQuery));
    }

    @Override
    public List<CfAuth> getFullAuthsByRoleId(String roleId) {

        CfAuthQuery cfAuthQuery = new CfAuthQuery();
        cfAuthQuery.setLevel((byte)0);
        cfAuthQuery.setIds(new ArrayList<>());

        CfRoleAuthQuery cfRoleAuthQuery = new CfRoleAuthQuery();
        cfRoleAuthQuery.setRoleId(roleId);
        List<CfRoleAuth> cfRoleAuthList = cfRoleAuthService.getListByQuery(cfRoleAuthQuery);
        if(cfRoleAuthList==null || cfRoleAuthList.size()==0){
            return null;
        }else{
            for (CfRoleAuth cfRoleAuth: cfRoleAuthList){
                cfAuthQuery.getIds().add(cfRoleAuth.getAuthId());
            }
        }
        cfAuthQuery.setOrderBy("sort_index asc");
        cfAuthQuery.setShowMenu((byte)1);
        List<CfAuth> cfAuthList = getListByQuery(cfAuthQuery);
        if(cfAuthList==null || cfAuthList.size()==0){
            return null;
        }
        for (CfAuth cfAuth: cfAuthList){
            cfAuth.setMeta(new CfAuthMeta());
            cfAuth.getMeta().setIcon(cfAuth.getIcon());
            cfAuth.getMeta().setTitle(cfAuth.getName());
            if(cfAuth.getBreadcrumbHidden()==(byte)0){
                cfAuth.getMeta().setBreadcrumbHidden(false);
            }else{
                cfAuth.getMeta().setBreadcrumbHidden(true);
            }
            cfAuth.setPath(cfAuth.getRouterPath());
            cfAuth.setName(cfAuth.getRouterName());
            //查找它的子级
            cfAuthQuery.setLevel((byte)1);
            cfAuthQuery.setIds(null);
            cfAuthQuery.setModule(cfAuth.getModule());
            List<CfAuth> controllerAuthList = getListByQuery(cfAuthQuery);
            if(controllerAuthList!=null && controllerAuthList.size()>0){
                for (CfAuth controllerCfAuth: controllerAuthList){
                    controllerCfAuth.setMeta(new CfAuthMeta());
                    controllerCfAuth.getMeta().setIcon(controllerCfAuth.getIcon());
                    controllerCfAuth.getMeta().setTitle(controllerCfAuth.getName());
                    if(controllerCfAuth.getBreadcrumbHidden()==(byte)0){
                        controllerCfAuth.getMeta().setBreadcrumbHidden(false);
                    }else{
                        controllerCfAuth.getMeta().setBreadcrumbHidden(true);
                    }
                    controllerCfAuth.setPath(controllerCfAuth.getRouterPath());
                    controllerCfAuth.setName(controllerCfAuth.getRouterName());
                    //找到它的子级别
                    //start
                    cfAuthQuery.setLevel((byte)2);
                    cfAuthQuery.setIds(null);
                    cfAuthQuery.setModule(null);
                    cfAuthQuery.setController(controllerCfAuth.getController());
                    List<CfAuth> methodAuthList = getListByQuery(cfAuthQuery);
                    if(methodAuthList!=null && methodAuthList.size()>0){
                        for (CfAuth methodCfAuth: methodAuthList){
                            methodCfAuth.setMeta(new CfAuthMeta());
                            methodCfAuth.getMeta().setIcon(methodCfAuth.getIcon());
                            methodCfAuth.getMeta().setTitle(methodCfAuth.getName());
                            if(methodCfAuth.getBreadcrumbHidden()==(byte)0){
                                methodCfAuth.getMeta().setBreadcrumbHidden(false);
                            }else{
                                methodCfAuth.getMeta().setBreadcrumbHidden(true);
                            }
                            methodCfAuth.setPath(methodCfAuth.getRouterPath());
                            methodCfAuth.setName(methodCfAuth.getRouterName());
                        }
                        controllerCfAuth.setChildren(methodAuthList);
                    }
                }
                cfAuth.setChildren(controllerAuthList);
            }
        }
        return cfAuthList;
    }
}

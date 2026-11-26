package com.cf.ucenter.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.alibaba.fastjson.JSONObject;
import com.cf.framework.domain.response.CommonCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.framework.utils.IdWorker;
import com.cf.ucenter.dao.mapper.CfRoleAuthMapper;
import com.cf.ucenter.dao.mapper.CfRoleMapper;
import com.cf.ucenter.domain.CfRole;
import com.cf.ucenter.domain.CfRoleAuth;
import com.cf.ucenter.request.CfRoleForm;
import com.cf.ucenter.request.CfRoleQuery;
import com.cf.ucenter.service.CfRoleService;
import com.cf.ucenter.service.CfUserRoleService;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 角色管理
 *
 * @ClassName CfRoleServiceImpl
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfRoleServiceImpl implements CfRoleService {

    @Autowired
    private CfRoleMapper cfRoleMapper;
    @Autowired
    private CfRoleAuthMapper cfRoleAuthMapper;
    @Autowired
    private IdWorker idWorker;
    @Autowired
    private CfUserRoleService cfUserRoleService;

    @Override
    public List<CfRole> list() {
        return cfRoleMapper.selectList(Wrappers.query());
    }

    @Override
    public CfRole add(CfRole cfRole) {
        cfRole.setId(idWorker.nextId());
        Integer effectRows = cfRoleMapper.insert(cfRole);
        if(effectRows>0){
            return cfRole;
        }
        return null;
    }

    @Override
    public CfRole update(CfRoleForm cfRoleForm) {
        CfRole cfRole = new CfRole();
        BeanUtils.copyProperties(cfRoleForm, cfRole);
        if(cfRole.getIcon()==null){
            cfRole.setIcon("");
        }
        Integer effectRows = cfRoleMapper.updateById(cfRole);
        if(effectRows==0){
            return null;
        }
        if(StringUtils.isNotEmpty(cfRoleForm.getAuthIds())){
            ArrayList<CfRoleAuth> cfRoleAuths = new ArrayList<>();
            String[] authIds = cfRoleForm.getAuthIds().split(",");
            for(String authId: authIds){
                CfRoleAuth cfRoleAuth = new CfRoleAuth();
                cfRoleAuth.setId(idWorker.nextId());
                cfRoleAuth.setAuthId(authId);
                cfRoleAuth.setRoleId(cfRoleForm.getId());
                cfRoleAuths.add(cfRoleAuth);
            }
            updateRoleAuth(cfRoleAuths, cfRoleForm.getId());
        }
        return cfRole;
    }

    @Override
    public Integer delete(String id) {
        int i = cfRoleMapper.deleteById(id);
        deleteRoleAuthByRoleId(id);
        cfUserRoleService.deleteUserRoleByRoleId(id);
        return i;
    }

    @Override
    public Integer deleteRoleAuthByRoleId(String roleId) {
        QueryWrapper<CfRoleAuth> cfRoleAuthExample = Wrappers.query();
        QueryWrapper<CfRoleAuth> criteria = cfRoleAuthExample;
        criteria.eq("role_id", roleId);
        return cfRoleAuthMapper.delete(cfRoleAuthExample);
    }

    @Override
    public Integer updateRoleAuth(List<CfRoleAuth> cfRoleAuths, String roleId) {
        deleteRoleAuthByRoleId(roleId);
        Integer effectRows = 0;
        if(cfRoleAuths!=null && cfRoleAuths.size()>0){
            effectRows = cfRoleAuthMapper.batchInsert(cfRoleAuths);
            if(effectRows<cfRoleAuths.size()){
                ExceptionCast.cast(CommonCode.FAIL);
            }
        }
        return effectRows;
    }

    @Override
    public List<CfRole> getRolesByUid(String uid) {
        return cfRoleMapper.selectContainDepartmentByUid(uid);
    }

    @Override
    public QueryWrapper<CfRole> getExampleByQuery(CfRoleQuery cfRoleQuery) {
        QueryWrapper<CfRole> cfRoleExample = Wrappers.query();
        QueryWrapper<CfRole> criteria = cfRoleExample;
        if(cfRoleQuery.getFlagKey()!=null){
            criteria.eq("flag_key", cfRoleQuery.getFlagKey());
        }
        if(cfRoleQuery.getDepartmentId()!=null){
            criteria.eq("department_id", cfRoleQuery.getDepartmentId());
        }
        if(StringUtils.isNotEmpty(cfRoleQuery.getOrderBy())){
            cfRoleExample.last("order by " + cfRoleQuery.getOrderBy());
        }
        if(cfRoleQuery.getPage()!=null && cfRoleQuery.getSize()!=null){
            PageHelper.startPage(cfRoleQuery.getPage(), cfRoleQuery.getSize());
        }
        return cfRoleExample;
    }

    @Override
    public List<CfRole> getListByQuery(CfRoleQuery cfRoleQuery) {
        return cfRoleMapper.selectList(getExampleByQuery(cfRoleQuery));
    }

    @Override
    public Integer countByQuery(CfRoleQuery cfRoleQuery) {
        cfRoleQuery.setPage(null);
        return cfRoleMapper.selectCount(getExampleByQuery(cfRoleQuery)).intValue();
    }

    @Override
    public Integer deleteByQuery(CfRoleQuery cfRoleQuery) {
        return cfRoleMapper.delete(getExampleByQuery(cfRoleQuery));
    }
}

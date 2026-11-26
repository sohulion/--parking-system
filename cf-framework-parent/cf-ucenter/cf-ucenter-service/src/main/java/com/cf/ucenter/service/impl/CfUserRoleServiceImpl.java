package com.cf.ucenter.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.framework.domain.response.CommonCode;
import com.cf.framework.domain.ucenter.response.RoleCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.framework.utils.IdWorker;
import com.cf.ucenter.dao.mapper.CfRoleAuthMapper;
import com.cf.ucenter.dao.mapper.CfRoleMapper;
import com.cf.ucenter.dao.mapper.CfUserRoleMapper;
import com.cf.ucenter.domain.*;
import com.cf.ucenter.request.CfRoleForm;
import com.cf.ucenter.request.CfUserRoleQuery;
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

/**
 * 用户角色管理
 *
 * @ClassName CfUserRoleServiceImpl
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfUserRoleServiceImpl implements CfUserRoleService {

    @Autowired
    private CfUserRoleMapper cfUserRoleMapper;
    @Autowired
    private CfRoleMapper cfRoleMapper;
    @Autowired
    private IdWorker idWorker;

    @Override
    public Integer deleteUserRoles(String uid) {
        QueryWrapper<CfUserRole> cfUserRoleExample = Wrappers.query();
        QueryWrapper<CfUserRole> criteria = cfUserRoleExample;
        criteria.eq("uid", uid);
        return cfUserRoleMapper.delete(cfUserRoleExample);
    }

    @Override
    public Integer deleteUserRoleByRoleId(String roleId) {
        QueryWrapper<CfUserRole> cfUserRoleExample = Wrappers.query();
        QueryWrapper<CfUserRole> criteria = cfUserRoleExample;
        criteria.eq("role_id", roleId);
        return cfUserRoleMapper.delete(cfUserRoleExample);
    }

    @Override
    public Integer deleteUserRoleByRoleFlagKey(String uid, String roleFlagKey) {
        QueryWrapper<CfRole> cfRoleExample = Wrappers.query();
        QueryWrapper<CfRole> criteria1 = cfRoleExample;
        criteria1.eq("flag_key", roleFlagKey);
        List<CfRole> cfRoles = cfRoleMapper.selectList(cfRoleExample);
        if(cfRoles==null || cfRoles.size()==0){
            return null;
        }

        QueryWrapper<CfUserRole> cfUserRoleExample = Wrappers.query();
        QueryWrapper<CfUserRole> criteria = cfUserRoleExample;
        criteria.eq("role_id", cfRoles.get(0).getId());
        criteria.eq("uid", uid);
        return cfUserRoleMapper.delete(cfUserRoleExample);
    }

    @Override
    public Integer addCfUserRoles(List<CfUserRole> cfUserRoles) {
        return cfUserRoleMapper.batchInsert(cfUserRoles);
    }

    @Override
    public List<CfUserRole> flushUserRoles(List<CfUserRole> cfUserRoles) {
        if(cfUserRoles==null || cfUserRoles.size()==0){
            ExceptionCast.cast(RoleCode.HAVE_NOT_USER_ROLES);
        }
        deleteUserRoles(cfUserRoles.get(0).getUid());
        addCfUserRoles(cfUserRoles);
        return cfUserRoles;
    }

    @Override
    public List<CfUserRole> selectByUidAndRoleKey(List<CfUserRole> cfUserRoles, String uid, String flagKey) {

        QueryWrapper<CfRole> cfRoleExample = Wrappers.query();
        QueryWrapper<CfRole> criteria1 = cfRoleExample;
        criteria1.eq("flag_key", flagKey);
        List<CfRole> cfRoles = cfRoleMapper.selectList(cfRoleExample);
        if(cfRoles==null || cfRoles.size()==0){
            return null;
        }

        QueryWrapper<CfUserRole> cfUserRoleExample = Wrappers.query();
        QueryWrapper<CfUserRole> criteria = cfUserRoleExample;
        criteria.eq("role_id", cfRoles.get(0).getId());
        criteria.eq("uid", uid);
        return cfUserRoleMapper.selectList(cfUserRoleExample);
    }

    @Override
    public CfUserRole addByUidAndRoleKey(String uid, String flagKey) {
        QueryWrapper<CfRole> cfRoleExample = Wrappers.query();
        QueryWrapper<CfRole> criteria1 = cfRoleExample;
        criteria1.eq("flag_key", flagKey);
        List<CfRole> cfRoles = cfRoleMapper.selectList(cfRoleExample);
        if(cfRoles==null && cfRoles.size()==0){
            return null;
        }
        CfUserRole cfUserRole = new CfUserRole();
        cfUserRole.setId(idWorker.nextId());
        cfUserRole.setUid(uid);
        cfUserRole.setRoleId(cfRoles.get(0).getId());
        ArrayList<CfUserRole> cfUserRoles = new ArrayList<>();
        cfUserRoles.add(cfUserRole);
        flushUserRoles(cfUserRoles);
        return cfUserRole;
    }

    @Override
    public QueryWrapper<CfUserRole> getExampleByQuery(CfUserRoleQuery cfUserRoleQuery) {
        QueryWrapper<CfUserRole> cfUserRoleExample = Wrappers.query();
        QueryWrapper<CfUserRole> criteria = cfUserRoleExample;
        if(cfUserRoleQuery.getUid()!=null){
            criteria.eq("uid", cfUserRoleQuery.getUid());
        }
        if(cfUserRoleQuery.getRoleId()!=null){
            criteria.eq("role_id", cfUserRoleQuery.getRoleId());
        }
        if(StringUtils.isNotEmpty(cfUserRoleQuery.getOrderBy())){
            cfUserRoleExample.last("order by " + cfUserRoleQuery.getOrderBy());
        }
        if(cfUserRoleQuery.getPage()!=null && cfUserRoleQuery.getSize()!=null){
            PageHelper.startPage(cfUserRoleQuery.getPage(), cfUserRoleQuery.getSize());
        }
        return cfUserRoleExample;
    }

    @Override
    public List<CfUserRole> getListByQuery(CfUserRoleQuery cfUserRoleQuery) {
        return cfUserRoleMapper.selectList(getExampleByQuery(cfUserRoleQuery));
    }

    @Override
    public Integer countByQuery(CfUserRoleQuery cfUserRoleQuery) {
        cfUserRoleQuery.setPage(null);
        return cfUserRoleMapper.selectCount(getExampleByQuery(cfUserRoleQuery)).intValue();
    }

    @Override
    public Integer deleteByQuery(CfUserRoleQuery cfUserRoleQuery) {
        return cfUserRoleMapper.delete(getExampleByQuery(cfUserRoleQuery));
    }
}

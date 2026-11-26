package com.cf.ucenter.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.framework.utils.IdWorker;
import com.cf.ucenter.dao.mapper.CfRoleAuthMapper;
import com.cf.ucenter.domain.CfRoleAuth;
import com.cf.ucenter.request.CfRoleAuthQuery;
import com.cf.ucenter.service.CfRoleAuthService;
import com.github.pagehelper.PageHelper;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 角色权限管理
 *
 * @ClassName CfRoleAuthServiceImpl
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfRoleAuthServiceImpl implements CfRoleAuthService {

    @Autowired
    private CfRoleAuthMapper cfRoleAuthMapper;
    @Autowired
    private IdWorker idWorker;


    @Override
    public CfRoleAuth add(CfRoleAuth cfRoleAuth) {
        cfRoleAuth.setId(idWorker.nextId());
        cfRoleAuthMapper.insert(cfRoleAuth);
        return cfRoleAuth;
    }

    @Override
    public CfRoleAuth update(CfRoleAuth cfRoleAuth) {
        cfRoleAuthMapper.updateById(cfRoleAuth);
        return cfRoleAuth;
    }

    @Override
    public Integer delete(String id) {
        return cfRoleAuthMapper.deleteById(id);
    }

    @Override
    public Integer deleteByQuery(CfRoleAuthQuery cfRoleAuthQuery) {
        return cfRoleAuthMapper.delete(getExampleByQuery(cfRoleAuthQuery));
    }

    @Override
    public QueryWrapper<CfRoleAuth> getExampleByQuery(CfRoleAuthQuery cfRoleAuthQuery) {

        QueryWrapper<CfRoleAuth> cfRoleAuthExample = Wrappers.query();
        QueryWrapper<CfRoleAuth> criteria = cfRoleAuthExample;

        if(cfRoleAuthQuery.getAuthId()!=null){
            criteria.eq("auth_id", cfRoleAuthQuery.getAuthId());
        }
        if(cfRoleAuthQuery.getRoleId()!=null){
            criteria.eq("role_id", cfRoleAuthQuery.getRoleId());
        }

        if(cfRoleAuthQuery.getPage()!=null && cfRoleAuthQuery.getSize()!=null){
            PageHelper.startPage(cfRoleAuthQuery.getPage(), cfRoleAuthQuery.getSize());
        }

        return cfRoleAuthExample;
    }

    @Override
    public List<CfRoleAuth> getListByQuery(CfRoleAuthQuery cfRoleAuthQuery) {
        return cfRoleAuthMapper.selectList(getExampleByQuery(cfRoleAuthQuery));
    }

    @Override
    public Integer countByQuery(CfRoleAuthQuery cfRoleAuthQuery) {
        return cfRoleAuthMapper.selectCount(getExampleByQuery(cfRoleAuthQuery)).intValue();
    }
}

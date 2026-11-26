package com.cf.ucenter.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.framework.domain.response.CommonCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.framework.utils.IdWorker;
import com.cf.ucenter.dao.mapper.CfThirdPartySystemCallKeysMapper;
import com.cf.ucenter.domain.CfThirdPartySystemCallKeys;
import com.cf.ucenter.request.CfThirdPartySystemCallKeysQuery;
import com.cf.ucenter.service.CfThirdPartySystemCallKeysService;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfThirdPartySystemCallKeysServiceImpl implements CfThirdPartySystemCallKeysService {

    @Autowired
    private CfThirdPartySystemCallKeysMapper cfThirdPartySystemCallKeysMapper;
    @Autowired
    private IdWorker idWorker;


    @Override
    public CfThirdPartySystemCallKeys add(CfThirdPartySystemCallKeys cfThirdPartySystemCallKeys) {
        if(cfThirdPartySystemCallKeys.getKeyId()==null){
            cfThirdPartySystemCallKeys.setKeyId(idWorker.nextLongId());
        }
        cfThirdPartySystemCallKeysMapper.insert(cfThirdPartySystemCallKeys);
        return cfThirdPartySystemCallKeys;
    }

    @Override
    public CfThirdPartySystemCallKeys update(CfThirdPartySystemCallKeys cfThirdPartySystemCallKeys) {
        cfThirdPartySystemCallKeysMapper.updateById(cfThirdPartySystemCallKeys);
        return cfThirdPartySystemCallKeys;
    }

    @Override
    public Integer delete(Long id) {
        return cfThirdPartySystemCallKeysMapper.deleteById(id);
    }

    @Override
    public CfThirdPartySystemCallKeys findById(Long id) {
        return cfThirdPartySystemCallKeysMapper.selectById(id);
    }

    @Override
    public CfThirdPartySystemCallKeys findById(Long id, boolean expectEmpty) {
        CfThirdPartySystemCallKeys cfThirdPartySystemCallKeys = findById(id);
        if(expectEmpty && cfThirdPartySystemCallKeys!=null){
            ExceptionCast.cast(CommonCode.DUPLICATE_DATA);
        }
        if(!expectEmpty && cfThirdPartySystemCallKeys==null){
            ExceptionCast.cast(CommonCode.NO_MORE_DATAS);
        }
        return cfThirdPartySystemCallKeys;
    }

    @Override
    public List<CfThirdPartySystemCallKeys> getListByQuery(CfThirdPartySystemCallKeysQuery cfThirdPartySystemCallKeysQuery) {
        return cfThirdPartySystemCallKeysMapper.selectList(getExampleByQuery(cfThirdPartySystemCallKeysQuery));
    }

    @Override
    public Integer countByQuery(CfThirdPartySystemCallKeysQuery cfThirdPartySystemCallKeysQuery) {
        cfThirdPartySystemCallKeysQuery.setPage(null);
        return cfThirdPartySystemCallKeysMapper.selectCount(getExampleByQuery(cfThirdPartySystemCallKeysQuery)).intValue();
    }

    @Override
    public QueryWrapper<CfThirdPartySystemCallKeys> getExampleByQuery(CfThirdPartySystemCallKeysQuery cfThirdPartySystemCallKeysQuery) {
        QueryWrapper<CfThirdPartySystemCallKeys> cfThirdPartySystemCallKeysExample = Wrappers.query();
        QueryWrapper<CfThirdPartySystemCallKeys> criteria = cfThirdPartySystemCallKeysExample;

        if(StringUtils.isNotEmpty(cfThirdPartySystemCallKeysQuery.getUseScenes())){
            criteria.eq("use_scenes", cfThirdPartySystemCallKeysQuery.getUseScenes());
        }
        if(StringUtils.isNotEmpty(cfThirdPartySystemCallKeysQuery.getCompanyName())){
            criteria.like("company_name", "%"+cfThirdPartySystemCallKeysQuery.getCompanyName()+"%");
        }

        if(StringUtils.isNotEmpty(cfThirdPartySystemCallKeysQuery.getOrderBy())){
            cfThirdPartySystemCallKeysExample.last("order by " + cfThirdPartySystemCallKeysQuery.getOrderBy());
        }
        if(cfThirdPartySystemCallKeysQuery.getPage()!=null && cfThirdPartySystemCallKeysQuery.getSize()!=null){
            PageHelper.startPage(cfThirdPartySystemCallKeysQuery.getPage(), cfThirdPartySystemCallKeysQuery.getSize());
        }
        return cfThirdPartySystemCallKeysExample;
    }
}

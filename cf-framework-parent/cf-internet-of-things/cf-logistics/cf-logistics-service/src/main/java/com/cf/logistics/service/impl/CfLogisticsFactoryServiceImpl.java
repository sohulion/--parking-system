package com.cf.logistics.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.framework.domain.response.CommonCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.framework.utils.IdWorker;
import com.cf.logistics.dao.mapper.CfLogisticsFactoryMapper;
import com.cf.logistics.domain.CfLogisticsFactory;
import com.cf.logistics.domain.request.CfLogisticsFactoryQuery;
import com.cf.logistics.service.CfLogisticsFactoryService;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfLogisticsFactoryServiceImpl implements CfLogisticsFactoryService {

    @Autowired
    private CfLogisticsFactoryMapper cfLogisticsFactoryMapper;
    @Autowired
    private IdWorker idWorker;

    @Override
    public CfLogisticsFactory add(CfLogisticsFactory cfLogisticsFactory) {
        cfLogisticsFactory.setId(idWorker.nextLongId());
        cfLogisticsFactoryMapper.insert(cfLogisticsFactory);
        return cfLogisticsFactory;
    }

    @Override
    public CfLogisticsFactory update(CfLogisticsFactory cfLogisticsFactory) {
        cfLogisticsFactoryMapper.updateById(cfLogisticsFactory);
        return cfLogisticsFactory;
    }

    @Override
    public Integer delete(Long id) {
        return cfLogisticsFactoryMapper.deleteById(id);
    }

    @Override
    public CfLogisticsFactory findById(Long id) {
        return cfLogisticsFactoryMapper.selectById(id);
    }

    @Override
    public CfLogisticsFactory findById(Long id, boolean expectEmpty) {
        CfLogisticsFactory cfLogisticsFactory = findById(id);
        if(expectEmpty && cfLogisticsFactory!=null){
            ExceptionCast.cast(CommonCode.DUPLICATE_DATA);
        }
        if(!expectEmpty && cfLogisticsFactory==null){
            ExceptionCast.cast(CommonCode.NO_MORE_DATAS);
        }
        return cfLogisticsFactory;
    }

    @Override
    public QueryWrapper<CfLogisticsFactory> getExampleByQuery(CfLogisticsFactoryQuery cfLogisticsFactoryQuery) {
        QueryWrapper<CfLogisticsFactory> cfLogisticsFactoryExample = Wrappers.query();
        QueryWrapper<CfLogisticsFactory> criteria = cfLogisticsFactoryExample;
        if(StringUtils.isNotEmpty(cfLogisticsFactoryQuery.getFactoryName())){
            criteria.like("factory_name", "%"+cfLogisticsFactoryQuery.getFactoryName()+"%");
        }

        if(StringUtils.isNotEmpty(cfLogisticsFactoryQuery.getOrderBy())){
            cfLogisticsFactoryExample.last("order by " + cfLogisticsFactoryQuery.getOrderBy());
        }
        if(cfLogisticsFactoryQuery.getPage()!=null && cfLogisticsFactoryQuery.getSize()!=null){
            PageHelper.startPage(cfLogisticsFactoryQuery.getPage(), cfLogisticsFactoryQuery.getSize());
        }
        return cfLogisticsFactoryExample;
    }

    @Override
    public List<CfLogisticsFactory> getListByQuery(CfLogisticsFactoryQuery cfLogisticsFactoryQuery) {
        return cfLogisticsFactoryMapper.selectList(getExampleByQuery(cfLogisticsFactoryQuery));
    }

    @Override
    public Integer countByQuery(CfLogisticsFactoryQuery cfLogisticsFactoryQuery) {
        cfLogisticsFactoryQuery.setPage(null);
        cfLogisticsFactoryQuery.setOrderBy(null);
        return cfLogisticsFactoryMapper.selectCount(getExampleByQuery(cfLogisticsFactoryQuery)).intValue();
    }

    @Override
    public List<CfLogisticsFactory> selectNearLogisticsFactory(CfLogisticsFactoryQuery cfLogisticsFactoryQuery) {
        return cfLogisticsFactoryMapper.selectNearLogisticsFactory(cfLogisticsFactoryQuery);
    }
}

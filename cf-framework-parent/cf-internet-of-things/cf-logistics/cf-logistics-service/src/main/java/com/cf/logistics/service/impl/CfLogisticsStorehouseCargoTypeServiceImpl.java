package com.cf.logistics.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.framework.utils.IdWorker;
import com.cf.logistics.dao.mapper.CfLogisticsStorehouseCargoTypeMapper;
import com.cf.logistics.domain.CfLogisticsStorehouseCargoType;
import com.cf.logistics.domain.request.CfLogisticsStorehouseCargoTypeQuery;
import com.cf.logistics.service.CfLogisticsStorehouseCargoTypeService;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfLogisticsStorehouseCargoTypeServiceImpl implements CfLogisticsStorehouseCargoTypeService {

    @Autowired
    private CfLogisticsStorehouseCargoTypeMapper cfLogisticsStorehouseCargoTypeMapper;
    @Autowired
    private IdWorker idWorker;

    @Override
    public CfLogisticsStorehouseCargoType add(CfLogisticsStorehouseCargoType cfLogisticsStorehouseCargoType) {
        cfLogisticsStorehouseCargoType.setId(idWorker.nextLongId());
        cfLogisticsStorehouseCargoTypeMapper.insert(cfLogisticsStorehouseCargoType);
        return cfLogisticsStorehouseCargoType;
    }

    @Override
    public CfLogisticsStorehouseCargoType update(CfLogisticsStorehouseCargoType cfLogisticsStorehouseCargoType) {
        cfLogisticsStorehouseCargoTypeMapper.updateById(cfLogisticsStorehouseCargoType);
        return cfLogisticsStorehouseCargoType;
    }

    @Override
    public Integer delete(Long id) {
        return cfLogisticsStorehouseCargoTypeMapper.deleteById(id);
    }

    @Override
    public Integer deleteByQuery(CfLogisticsStorehouseCargoTypeQuery cfLogisticsStorehouseCargoTypeQuery) {
        return cfLogisticsStorehouseCargoTypeMapper.delete(getExampleByQuery(cfLogisticsStorehouseCargoTypeQuery));
    }

    @Override
    public List<CfLogisticsStorehouseCargoType> getListByQuery(CfLogisticsStorehouseCargoTypeQuery cfLogisticsStorehouseCargoTypeQuery) {
        return cfLogisticsStorehouseCargoTypeMapper.selectList(getExampleByQuery(cfLogisticsStorehouseCargoTypeQuery));
    }

    @Override
    public Integer countByQuery(CfLogisticsStorehouseCargoTypeQuery cfLogisticsStorehouseCargoTypeQuery) {
        cfLogisticsStorehouseCargoTypeQuery.setPage(null);
        cfLogisticsStorehouseCargoTypeQuery.setOrderBy(null);
        return cfLogisticsStorehouseCargoTypeMapper.selectCount(getExampleByQuery(cfLogisticsStorehouseCargoTypeQuery)).intValue();
    }

    @Override
    public QueryWrapper<CfLogisticsStorehouseCargoType> getExampleByQuery(CfLogisticsStorehouseCargoTypeQuery cfLogisticsStorehouseCargoTypeQuery) {
        QueryWrapper<CfLogisticsStorehouseCargoType> cfLogisticsStorehouseCargoTypeExample = Wrappers.query();
        QueryWrapper<CfLogisticsStorehouseCargoType> criteria = cfLogisticsStorehouseCargoTypeExample;
        if(cfLogisticsStorehouseCargoTypeQuery.getLogisticsStorehouseId()!=null){
            criteria.eq("logistics_storehouse_id", cfLogisticsStorehouseCargoTypeQuery.getLogisticsStorehouseId());
        }
        if(StringUtils.isNotEmpty(cfLogisticsStorehouseCargoTypeQuery.getOrderBy())){
            cfLogisticsStorehouseCargoTypeExample.last("order by " + cfLogisticsStorehouseCargoTypeQuery.getOrderBy());
        }
        if(cfLogisticsStorehouseCargoTypeQuery.getPage()!=null && cfLogisticsStorehouseCargoTypeQuery.getSize()!=null){
            PageHelper.startPage(cfLogisticsStorehouseCargoTypeQuery.getPage(), cfLogisticsStorehouseCargoTypeQuery.getSize());
        }
        return cfLogisticsStorehouseCargoTypeExample;
    }
}

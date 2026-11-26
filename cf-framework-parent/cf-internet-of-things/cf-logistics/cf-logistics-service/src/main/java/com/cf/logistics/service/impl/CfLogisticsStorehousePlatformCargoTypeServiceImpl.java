package com.cf.logistics.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.framework.utils.IdWorker;
import com.cf.logistics.dao.mapper.CfLogisticsStorehousePlatformCargoTypeMapper;
import com.cf.logistics.domain.CfLogisticsStorehouse;
import com.cf.logistics.domain.CfLogisticsStorehousePlatformCargoType;
import com.cf.logistics.domain.request.CfLogisticsStorehousePlatformCargoTypeQuery;
import com.cf.logistics.service.CfLogisticsStorehousePlatformCargoTypeService;
import com.cf.logistics.service.CfLogisticsStorehouseService;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfLogisticsStorehousePlatformCargoTypeServiceImpl implements CfLogisticsStorehousePlatformCargoTypeService {

    @Autowired
    private CfLogisticsStorehousePlatformCargoTypeMapper cfLogisticsStorehousePlatformCargoTypeMapper;
    @Autowired
    private IdWorker idWorker;
    @Autowired
    private CfLogisticsStorehouseService cfLogisticsStorehouseService;

    @Override
    public CfLogisticsStorehousePlatformCargoType add(CfLogisticsStorehousePlatformCargoType cfLogisticsStorehousePlatformCargoType) {
        cfLogisticsStorehousePlatformCargoType.setId(idWorker.nextLongId());
        bindFactoryId(cfLogisticsStorehousePlatformCargoType);
        cfLogisticsStorehousePlatformCargoTypeMapper.insert(cfLogisticsStorehousePlatformCargoType);
        return cfLogisticsStorehousePlatformCargoType;
    }

    @Override
    public CfLogisticsStorehousePlatformCargoType update(CfLogisticsStorehousePlatformCargoType cfLogisticsStorehousePlatformCargoType) {
        bindFactoryId(cfLogisticsStorehousePlatformCargoType);
        cfLogisticsStorehousePlatformCargoTypeMapper.updateById(cfLogisticsStorehousePlatformCargoType);
        return cfLogisticsStorehousePlatformCargoType;
    }

    /**
     * 绑定工厂id
     * @param cfLogisticsStorehousePlatformCargoType
     */
    private void bindFactoryId(CfLogisticsStorehousePlatformCargoType cfLogisticsStorehousePlatformCargoType){
        cfLogisticsStorehousePlatformCargoType.setFactoryId(cfLogisticsStorehouseService.findById(cfLogisticsStorehousePlatformCargoType.getLogisticsStorehouseId(), false).getFactoryId());
    }

    @Override
    public Integer delete(Long id) {
        return cfLogisticsStorehousePlatformCargoTypeMapper.deleteById(id);
    }

    @Override
    public Integer deleteByQuery(CfLogisticsStorehousePlatformCargoTypeQuery cfLogisticsStorehousePlatformCargoTypeQuery) {
        return cfLogisticsStorehousePlatformCargoTypeMapper.delete(getExampleByQuery(cfLogisticsStorehousePlatformCargoTypeQuery));
    }

    @Override
    public List<CfLogisticsStorehousePlatformCargoType> getListByQuery(CfLogisticsStorehousePlatformCargoTypeQuery cfLogisticsStorehousePlatformCargoTypeQuery) {
        return cfLogisticsStorehousePlatformCargoTypeMapper.selectList(getExampleByQuery(cfLogisticsStorehousePlatformCargoTypeQuery));
    }

    @Override
    public Integer countByQuery(CfLogisticsStorehousePlatformCargoTypeQuery cfLogisticsStorehousePlatformCargoTypeQuery) {
        cfLogisticsStorehousePlatformCargoTypeQuery.setPage(null);
        cfLogisticsStorehousePlatformCargoTypeQuery.setOrderBy(null);
        return cfLogisticsStorehousePlatformCargoTypeMapper.selectCount(getExampleByQuery(cfLogisticsStorehousePlatformCargoTypeQuery)).intValue();
    }

    @Override
    public QueryWrapper<CfLogisticsStorehousePlatformCargoType> getExampleByQuery(CfLogisticsStorehousePlatformCargoTypeQuery cfLogisticsStorehousePlatformCargoTypeQuery) {
        QueryWrapper<CfLogisticsStorehousePlatformCargoType> cfLogisticsStorehousePlatformCargoTypeExample = Wrappers.query();
        QueryWrapper<CfLogisticsStorehousePlatformCargoType> criteria = cfLogisticsStorehousePlatformCargoTypeExample;
        if(cfLogisticsStorehousePlatformCargoTypeQuery.getLogisticsStorehouseId()!=null){
            criteria.eq("logistics_storehouse_id", cfLogisticsStorehousePlatformCargoTypeQuery.getLogisticsStorehouseId());
        }
        if(cfLogisticsStorehousePlatformCargoTypeQuery.getLogisticsStorehousePlatformId()!=null){
            criteria.eq("logistics_storehouse_platform_id", cfLogisticsStorehousePlatformCargoTypeQuery.getLogisticsStorehousePlatformId());
        }
        if(cfLogisticsStorehousePlatformCargoTypeQuery.getLogisticsStorehousePlatformIds()!=null && cfLogisticsStorehousePlatformCargoTypeQuery.getLogisticsStorehousePlatformIds().size()>0){
            criteria.in("logistics_storehouse_platform_id", cfLogisticsStorehousePlatformCargoTypeQuery.getLogisticsStorehousePlatformIds());
        }
        if(cfLogisticsStorehousePlatformCargoTypeQuery.getFactoryId()!=null){
            criteria.eq("factory_id", cfLogisticsStorehousePlatformCargoTypeQuery.getFactoryId());
        }
        if(cfLogisticsStorehousePlatformCargoTypeQuery.getCargoType()!=null){
            criteria.eq("cargo_type", cfLogisticsStorehousePlatformCargoTypeQuery.getCargoType());
        }
        if(StringUtils.isNotEmpty(cfLogisticsStorehousePlatformCargoTypeQuery.getOrderBy())){
            cfLogisticsStorehousePlatformCargoTypeExample.last("order by " + cfLogisticsStorehousePlatformCargoTypeQuery.getOrderBy());
        }
        if(cfLogisticsStorehousePlatformCargoTypeQuery.getPage()!=null && cfLogisticsStorehousePlatformCargoTypeQuery.getSize()!=null){
            PageHelper.startPage(cfLogisticsStorehousePlatformCargoTypeQuery.getPage(), cfLogisticsStorehousePlatformCargoTypeQuery.getSize());
        }
        return cfLogisticsStorehousePlatformCargoTypeExample;
    }
}

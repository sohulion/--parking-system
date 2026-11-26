package com.cf.logistics.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.framework.domain.response.CommonCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.framework.utils.IdWorker;
import com.cf.logistics.dao.mapper.CfLogisticsStorehouseMapper;
import com.cf.logistics.domain.CfLogisticsStorehouse;
import com.cf.logistics.domain.request.CfLogisticsStorehouseQuery;
import com.cf.logistics.service.CfLogisticsStorehouseService;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfLogisticsStorehouseServiceImpl implements CfLogisticsStorehouseService {

    @Autowired
    private CfLogisticsStorehouseMapper cfLogisticsStorehouseMapper;
    @Autowired
    private IdWorker idWorker;

    @Override
    public CfLogisticsStorehouse add(CfLogisticsStorehouse cfLogisticsStorehouse) {
        if(cfLogisticsStorehouse.getId()==null){
            cfLogisticsStorehouse.setId(idWorker.nextLongId());
        }
        cfLogisticsStorehouseMapper.insert(cfLogisticsStorehouse);
        return cfLogisticsStorehouse;
    }

    @Override
    public CfLogisticsStorehouse update(CfLogisticsStorehouse cfLogisticsStorehouse) {
        cfLogisticsStorehouseMapper.updateById(cfLogisticsStorehouse);
        return cfLogisticsStorehouse;
    }

    @Override
    public int updateByQuery(CfLogisticsStorehouse cfLogisticsStorehouse, CfLogisticsStorehouseQuery cfLogisticsStorehouseQuery) {
        return cfLogisticsStorehouseMapper.update(cfLogisticsStorehouse,getExampleByQuery(cfLogisticsStorehouseQuery));
    }

    @Override
    public int delete(Long id) {
        return cfLogisticsStorehouseMapper.deleteById(id);
    }

    @Override
    public CfLogisticsStorehouse findById(Long id) {
        return cfLogisticsStorehouseMapper.selectById(id);
    }

    @Override
    public CfLogisticsStorehouse findById(Long id, boolean expectEmpty) {
        CfLogisticsStorehouse cfLogisticsStorehouse = findById(id);
        if(expectEmpty && cfLogisticsStorehouse!=null){
            ExceptionCast.cast(CommonCode.DUPLICATE_DATA);
        }
        if(!expectEmpty && cfLogisticsStorehouse==null){
            ExceptionCast.cast(CommonCode.NO_MORE_DATAS,"指定的物流仓库不存在");
        }
        return cfLogisticsStorehouse;
    }

    @Override
    public List<CfLogisticsStorehouse> getListByQuery(CfLogisticsStorehouseQuery cfLogisticsStorehouseQuery) {
        return cfLogisticsStorehouseMapper.selectList(getExampleByQuery(cfLogisticsStorehouseQuery));
    }

    @Override
    public Integer countByQuery(CfLogisticsStorehouseQuery cfLogisticsStorehouseQuery) {
        cfLogisticsStorehouseQuery.setPage(null);
        cfLogisticsStorehouseQuery.setOrderBy(null);
        return cfLogisticsStorehouseMapper.selectCount(getExampleByQuery(cfLogisticsStorehouseQuery)).intValue();
    }

    @Override
    public QueryWrapper<CfLogisticsStorehouse> getExampleByQuery(CfLogisticsStorehouseQuery cfLogisticsStorehouseQuery) {
        QueryWrapper<CfLogisticsStorehouse> cfLogisticsStorehouseExample = Wrappers.query();
        QueryWrapper<CfLogisticsStorehouse> criteria = cfLogisticsStorehouseExample;

        if(cfLogisticsStorehouseQuery.getIds()!=null && cfLogisticsStorehouseQuery.getIds().size()>0){
            criteria.in("id", cfLogisticsStorehouseQuery.getIds());
        }
        if(StringUtils.isNotEmpty(cfLogisticsStorehouseQuery.getStorehouseName())){
            criteria.like("storehouse_name", "%"+cfLogisticsStorehouseQuery.getStorehouseName()+"%");
        }
        if(cfLogisticsStorehouseQuery.getCountryId()!=null){
            criteria.eq("country_id", cfLogisticsStorehouseQuery.getCountryId());
        }
        if(cfLogisticsStorehouseQuery.getProvinceId()!=null){
            criteria.eq("province_id", cfLogisticsStorehouseQuery.getProvinceId());
        }
        if(cfLogisticsStorehouseQuery.getStateOrCityId()!=null){
            criteria.eq("state_or_city_id", cfLogisticsStorehouseQuery.getStateOrCityId());
        }
        if(cfLogisticsStorehouseQuery.getZoneOrCountyId()!=null){
            criteria.eq("zone_or_county_id", cfLogisticsStorehouseQuery.getZoneOrCountyId());
        }
        if(cfLogisticsStorehouseQuery.getFactoryId()!=null){
            criteria.eq("factory_id", cfLogisticsStorehouseQuery.getFactoryId());
        }

        if(StringUtils.isNotEmpty(cfLogisticsStorehouseQuery.getOrderBy())){
            cfLogisticsStorehouseExample.last("order by " + cfLogisticsStorehouseQuery.getOrderBy());
        }
        if(cfLogisticsStorehouseQuery.getPage()!=null && cfLogisticsStorehouseQuery.getSize()!=null){
            PageHelper.startPage(cfLogisticsStorehouseQuery.getPage(), cfLogisticsStorehouseQuery.getSize());
        }
        return cfLogisticsStorehouseExample;
    }

    @Override
    public List<CfLogisticsStorehouse> selectNearLogisticsStorehouse(CfLogisticsStorehouseQuery cfLogisticsStorehouseQuery) {
        return cfLogisticsStorehouseMapper.selectNearLogisticsStorehouse(cfLogisticsStorehouseQuery);
    }

    @Override
    public List<CfLogisticsStorehouse> selectListByQuery(CfLogisticsStorehouseQuery cfLogisticsStorehouseQuery) {
        return cfLogisticsStorehouseMapper.selectListByQuery(cfLogisticsStorehouseQuery);
    }
}

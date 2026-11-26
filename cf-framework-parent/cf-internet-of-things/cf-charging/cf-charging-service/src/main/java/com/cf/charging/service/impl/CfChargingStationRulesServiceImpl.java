package com.cf.charging.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.carpark.domain.CfCarParkChargingRules;
import com.cf.charging.dao.mapper.CfChargingStationRulesMapper;
import com.cf.charging.domain.CfChargingStationRules;
import com.cf.charging.domain.request.CfChargingStationRulesQuery;
import com.cf.charging.service.CfChargingStationRulesService;
import com.cf.framework.domain.carpark.response.CarParkCode;
import com.cf.framework.domain.response.CommonCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.framework.utils.DateUtil;
import com.cf.framework.utils.IdWorker;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfChargingStationRulesServiceImpl implements CfChargingStationRulesService {

    @Autowired
    private CfChargingStationRulesMapper cfChargingStationRulesMapper;
    @Autowired
    private IdWorker idWorker;

    @Override
    public CfChargingStationRules add(CfChargingStationRules cfChargingStationRules) throws Exception {
        cfChargingStationRules.setId(idWorker.nextId());
        cfChargingStationRules.setCreateTime(System.currentTimeMillis());
        cfChargingStationRules.setUpdateTime(cfChargingStationRules.getCreateTime());
        validAndHandleChargingRulesStartEndTime(cfChargingStationRules);
        cfChargingStationRulesMapper.insert(cfChargingStationRules);
        cfChargingStationRules.setStartTime(DateUtil.MillisecondBaseOnTheDayToTimestamp(cfChargingStationRules.getStartTime()));
        cfChargingStationRules.setEndTime(DateUtil.MillisecondBaseOnTheDayToTimestamp(cfChargingStationRules.getEndTime()));
        return cfChargingStationRules;
    }

    @Override
    public CfChargingStationRules update(CfChargingStationRules cfChargingStationRules) throws Exception {
        cfChargingStationRules.setUpdateTime(System.currentTimeMillis());
        validAndHandleChargingRulesStartEndTime(cfChargingStationRules);
        cfChargingStationRulesMapper.updateById(cfChargingStationRules);
        cfChargingStationRules.setStartTime(DateUtil.MillisecondBaseOnTheDayToTimestamp(cfChargingStationRules.getStartTime()));
        cfChargingStationRules.setEndTime(DateUtil.MillisecondBaseOnTheDayToTimestamp(cfChargingStationRules.getEndTime()));
        return cfChargingStationRules;
    }

    @Override
    public Integer delete(String id) {
        return cfChargingStationRulesMapper.deleteById(id);
    }

    @Override
    public QueryWrapper<CfChargingStationRules> getExampleByQuery(CfChargingStationRulesQuery cfChargingStationRulesQuery) {
        QueryWrapper<CfChargingStationRules> cfChargingStationRulesExample = Wrappers.query();
        QueryWrapper<CfChargingStationRules> criteria = cfChargingStationRulesExample;

        if(cfChargingStationRulesQuery.getMinStartTime()!=null && cfChargingStationRulesQuery.getMinStartTime()>0){
            criteria.ge("start_time", cfChargingStationRulesQuery.getMinStartTime());
        }
        if(cfChargingStationRulesQuery.getMaxStartTime()!=null && cfChargingStationRulesQuery.getMaxStartTime()>0){
            criteria.le("start_time", cfChargingStationRulesQuery.getMaxStartTime());
        }
        if(cfChargingStationRulesQuery.getMinEndTime()!=null && cfChargingStationRulesQuery.getMinEndTime()>0){
            criteria.ge("end_time", cfChargingStationRulesQuery.getMinEndTime());
        }
        if(cfChargingStationRulesQuery.getMaxEndTime()!=null && cfChargingStationRulesQuery.getMaxEndTime()>0){
            criteria.le("end_time", cfChargingStationRulesQuery.getMaxEndTime());
        }
        if(cfChargingStationRulesQuery.getStatus()!=null){
            criteria.eq("status", cfChargingStationRulesQuery.getStatus());
        }
        if(StringUtils.isNotEmpty(cfChargingStationRulesQuery.getChargingStationId())){
            criteria.eq("charging_station_id", cfChargingStationRulesQuery.getChargingStationId());
        }
        if(cfChargingStationRulesQuery.getChargingDeviceType()!=null){
            criteria.eq("charging_device_type", cfChargingStationRulesQuery.getChargingDeviceType());
        }

        if(StringUtils.isNotEmpty(cfChargingStationRulesQuery.getOrderBy())){
            cfChargingStationRulesExample.last("order by " + cfChargingStationRulesQuery.getOrderBy());
        }else{
            cfChargingStationRulesExample.orderByAsc("start_time");
        }
        if(cfChargingStationRulesQuery.getPage()!=null && cfChargingStationRulesQuery.getSize()!=null){
            PageHelper.startPage(cfChargingStationRulesQuery.getPage(), cfChargingStationRulesQuery.getSize());
        }
        return cfChargingStationRulesExample;
    }

    @Override
    public List<CfChargingStationRules> getListByQuery(CfChargingStationRulesQuery cfChargingStationRulesQuery) {
        return cfChargingStationRulesMapper.selectList(getExampleByQuery(cfChargingStationRulesQuery));
    }

    @Override
    public Integer countByQuery(CfChargingStationRulesQuery cfChargingStationRulesQuery) {
        cfChargingStationRulesQuery.setPage(null);
        return cfChargingStationRulesMapper.selectCount(getExampleByQuery(cfChargingStationRulesQuery)).intValue();
    }

    @Override
    public CfChargingStationRules validAndHandleChargingRulesStartEndTime(CfChargingStationRules cfChargingStationRules) {
        if(cfChargingStationRules.getEndTime()<=cfChargingStationRules.getStartTime()){
            ExceptionCast.cast(CarParkCode.END_TIME_MUST_BE_GREATER_THAN_START_TIME);
        }
        try {
            cfChargingStationRules.setStartTime(DateUtil.getMillisecondBaseOnTheDay(cfChargingStationRules.getStartTime()));
            cfChargingStationRules.setEndTime(DateUtil.getMillisecondBaseOnTheDay(cfChargingStationRules.getEndTime()));
        } catch (Exception e) {
            ExceptionCast.cast(CommonCode.SERVER_ERROR, e.getMessage());
        }
        return cfChargingStationRules;
    }
}

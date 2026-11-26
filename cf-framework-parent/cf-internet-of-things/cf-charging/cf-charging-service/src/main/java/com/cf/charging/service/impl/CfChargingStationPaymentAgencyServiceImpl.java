package com.cf.charging.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.charging.dao.mapper.CfChargingStationPaymentAgencyMapper;
import com.cf.charging.domain.CfChargingStationPaymentAgency;
import com.cf.charging.domain.request.CfChargingStationPaymentAgencyQuery;
import com.cf.charging.service.CfChargingStationPaymentAgencyService;
import com.cf.framework.utils.IdWorker;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfChargingStationPaymentAgencyServiceImpl implements CfChargingStationPaymentAgencyService {

    @Autowired
    private CfChargingStationPaymentAgencyMapper cfChargingStationPaymentAgencyMapper;
    @Autowired
    private IdWorker idWorker;

    @Override
    public CfChargingStationPaymentAgency add(CfChargingStationPaymentAgency cfChargingStationPaymentAgency) {
        cfChargingStationPaymentAgency.setId(idWorker.nextId());
        cfChargingStationPaymentAgencyMapper.insert(cfChargingStationPaymentAgency);
        return cfChargingStationPaymentAgency;
    }

    @Override
    public CfChargingStationPaymentAgency update(CfChargingStationPaymentAgency cfChargingStationPaymentAgency) {
        cfChargingStationPaymentAgencyMapper.updateById(cfChargingStationPaymentAgency);
        return cfChargingStationPaymentAgency;
    }

    @Override
    public Integer delete(String id) {
        return cfChargingStationPaymentAgencyMapper.deleteById(id);
    }

    @Override
    public QueryWrapper<CfChargingStationPaymentAgency> getExampleByQuery(CfChargingStationPaymentAgencyQuery cfChargingStationPaymentAgencyQuery) {
        QueryWrapper<CfChargingStationPaymentAgency> cfChargingStationPaymentAgencyExample = Wrappers.query();
        QueryWrapper<CfChargingStationPaymentAgency> criteria = cfChargingStationPaymentAgencyExample;

        if(StringUtils.isNotEmpty(cfChargingStationPaymentAgencyQuery.getChargingStationId())){
            criteria.eq("charging_station_id", cfChargingStationPaymentAgencyQuery.getChargingStationId());
        }
        if(cfChargingStationPaymentAgencyQuery.getChargingStationIds()!=null && cfChargingStationPaymentAgencyQuery.getChargingStationIds().size()>0){
            criteria.in("charging_station_id", cfChargingStationPaymentAgencyQuery.getChargingStationIds());
        }
        if(StringUtils.isNotEmpty(cfChargingStationPaymentAgencyQuery.getUserPaymentAgency())){
            criteria.eq("user_payment_agency", cfChargingStationPaymentAgencyQuery.getUserPaymentAgency());
        }
        if(StringUtils.isNotEmpty(cfChargingStationPaymentAgencyQuery.getOrderBy())){
            cfChargingStationPaymentAgencyExample.last("order by " + cfChargingStationPaymentAgencyQuery.getOrderBy());
        }
        if(cfChargingStationPaymentAgencyQuery.getPage()!=null && cfChargingStationPaymentAgencyQuery.getSize()!=null){
            PageHelper.startPage(cfChargingStationPaymentAgencyQuery.getPage(), cfChargingStationPaymentAgencyQuery.getSize());
        }
        return cfChargingStationPaymentAgencyExample;
    }

    @Override
    public List<CfChargingStationPaymentAgency> getListByQuery(CfChargingStationPaymentAgencyQuery cfChargingStationPaymentAgencyQuery) {
        return cfChargingStationPaymentAgencyMapper.selectList(getExampleByQuery(cfChargingStationPaymentAgencyQuery));
    }

    @Override
    public Integer countByQuery(CfChargingStationPaymentAgencyQuery cfChargingStationPaymentAgencyQuery) {
        cfChargingStationPaymentAgencyQuery.setPage(null);
        return cfChargingStationPaymentAgencyMapper.selectCount(getExampleByQuery(cfChargingStationPaymentAgencyQuery)).intValue();
    }
}

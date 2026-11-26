package com.cf.carpark.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.carpark.dao.mapper.CfCarParkWhitelistIssuedLogMapper;
import com.cf.carpark.domain.CfCarParkWhitelistIssuedLog;
import com.cf.carpark.domain.request.CfCarParkWhitelistIssuedLogQuery;
import com.cf.carpark.service.CfCarParkWhitelistIssuedLogService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfCarParkWhitelistIssuedLogServiceImpl implements CfCarParkWhitelistIssuedLogService {

    @Autowired
    private CfCarParkWhitelistIssuedLogMapper cfCarParkWhitelistIssuedLogMapper;

    @Override
    public Integer batchAdd(List<CfCarParkWhitelistIssuedLog> cfCarParkWhitelistIssuedLogList) {
        return cfCarParkWhitelistIssuedLogMapper.batchAdd(cfCarParkWhitelistIssuedLogList);
    }

    @Override
    public List<CfCarParkWhitelistIssuedLog> getListByQuery(CfCarParkWhitelistIssuedLogQuery cfCarParkWhitelistIssuedLogQuery) {
        return cfCarParkWhitelistIssuedLogMapper.selectList(getExampleByQuery(cfCarParkWhitelistIssuedLogQuery));
    }

    @Override
    public QueryWrapper<CfCarParkWhitelistIssuedLog> getExampleByQuery(CfCarParkWhitelistIssuedLogQuery cfCarParkWhitelistIssuedLogQuery) {
        QueryWrapper<CfCarParkWhitelistIssuedLog> cfCarParkWhitelistIssuedLogExample = Wrappers.query();
        QueryWrapper<CfCarParkWhitelistIssuedLog> criteria = cfCarParkWhitelistIssuedLogExample;
        if(cfCarParkWhitelistIssuedLogQuery.getDeviceSn()!=null){
            criteria.eq("device_sn", cfCarParkWhitelistIssuedLogQuery.getDeviceSn());
        }
        if(cfCarParkWhitelistIssuedLogQuery.getNumberPlate()!=null){
            criteria.eq("number_plate", cfCarParkWhitelistIssuedLogQuery.getNumberPlate());
        }
        if(cfCarParkWhitelistIssuedLogQuery.getNumberPlates()!=null && cfCarParkWhitelistIssuedLogQuery.getNumberPlates().size()>0){
            criteria.in("number_plate", cfCarParkWhitelistIssuedLogQuery.getNumberPlates());
        }
        return cfCarParkWhitelistIssuedLogExample;
    }

    @Override
    public Integer deleteByQuery(CfCarParkWhitelistIssuedLogQuery cfCarParkWhitelistIssuedLogQuery) {
        return cfCarParkWhitelistIssuedLogMapper.delete(getExampleByQuery(cfCarParkWhitelistIssuedLogQuery));
    }
}

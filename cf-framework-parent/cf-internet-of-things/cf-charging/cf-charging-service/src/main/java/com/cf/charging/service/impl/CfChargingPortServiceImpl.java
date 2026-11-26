package com.cf.charging.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.charging.dao.mapper.CfChargingPortMapper;
import com.cf.charging.domain.CfChargingPort;
import com.cf.charging.domain.request.CfChargingPortQuery;
import com.cf.charging.service.CfChargingPortService;
import com.cf.framework.utils.IdWorker;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfChargingPortServiceImpl implements CfChargingPortService {

    @Autowired
    private CfChargingPortMapper cfChargingPortMapper;
    @Autowired
    private IdWorker idWorker;

    @Override
    public CfChargingPort add(CfChargingPort cfChargingPort) {
        cfChargingPort.setId(idWorker.nextId());
        cfChargingPortMapper.insert(cfChargingPort);
        return cfChargingPort;
    }

    @Override
    public CfChargingPort update(CfChargingPort cfChargingPort) {
        cfChargingPortMapper.updateById(cfChargingPort);
        return cfChargingPort;
    }

    @Override
    public Integer updateByQuery(CfChargingPort cfChargingPort, CfChargingPortQuery cfChargingPortQuery) {
        return cfChargingPortMapper.update(cfChargingPort, getExampleByQuery(cfChargingPortQuery));
    }

    @Override
    public Integer delete(String id) {
        return cfChargingPortMapper.deleteById(id);
    }

    @Override
    public QueryWrapper<CfChargingPort> getExampleByQuery(CfChargingPortQuery cfChargingPortQuery) {
        QueryWrapper<CfChargingPort> cfChargingPortExample = Wrappers.query();
        QueryWrapper<CfChargingPort> criteria = cfChargingPortExample;
        if(cfChargingPortQuery.getId()!=null){
            criteria.eq("id", cfChargingPortQuery.getId());
        }
        if(cfChargingPortQuery.getChargingStationId()!=null){
            criteria.eq("charging_station_id", cfChargingPortQuery.getChargingStationId());
        }
        if(cfChargingPortQuery.getChargingDeviceId()!=null){
            criteria.eq("charging_device_id", cfChargingPortQuery.getChargingDeviceId());
        }
        if(cfChargingPortQuery.getPortNumber()!=null){
            criteria.eq("port_number", cfChargingPortQuery.getPortNumber());
        }
        if(StringUtils.isNotEmpty(cfChargingPortQuery.getOrderBy())){
            cfChargingPortExample.last("order by " + cfChargingPortQuery.getOrderBy());
        }
        if(cfChargingPortQuery.getPage()!=null && cfChargingPortQuery.getSize()!=null){
            PageHelper.startPage(cfChargingPortQuery.getPage(), cfChargingPortQuery.getSize());
        }
        return cfChargingPortExample;
    }

    @Override
    public List<CfChargingPort> getListByQuery(CfChargingPortQuery cfChargingPortQuery) {
        return cfChargingPortMapper.selectList(getExampleByQuery(cfChargingPortQuery));
    }

    @Override
    public Integer countByQuery(CfChargingPortQuery cfChargingPortQuery) {
        cfChargingPortQuery.setPage(null);
        return cfChargingPortMapper.selectCount(getExampleByQuery(cfChargingPortQuery)).intValue();
    }
}

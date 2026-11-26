package com.cf.charging.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.charging.dao.mapper.CfChargingStationDeviceMapper;
import com.cf.charging.domain.CfChargingStationDevice;
import com.cf.charging.domain.request.CfChargingStationDeviceQuery;
import com.cf.charging.service.CfChargingStationDeviceService;
import com.cf.framework.domain.charging.response.ChargingCode;
import com.cf.framework.domain.response.CommonCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.framework.utils.IdWorker;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfChargingStationDeviceServiceImpl implements CfChargingStationDeviceService {

    @Autowired
    private CfChargingStationDeviceMapper cfChargingStationDeviceMapper;
    @Autowired
    private IdWorker idWorker;

    @Override
    public CfChargingStationDevice add(CfChargingStationDevice cfChargingStationDevice) {
        cfChargingStationDevice.setId(idWorker.nextId());
        cfChargingStationDeviceMapper.insert(cfChargingStationDevice);
        return cfChargingStationDevice;
    }

    @Override
    public CfChargingStationDevice update(CfChargingStationDevice cfChargingStationDevice) {
        cfChargingStationDeviceMapper.updateById(cfChargingStationDevice);
        return cfChargingStationDevice;
    }

    @Override
    public Integer delete(String id) {
        return cfChargingStationDeviceMapper.deleteById(id);
    }

    @Override
    public CfChargingStationDevice findById(String id) {
        return cfChargingStationDeviceMapper.selectById(id);
    }

    @Override
    public CfChargingStationDevice findById(String id, boolean expectEmpty) {
        CfChargingStationDevice cfChargingStationDevice = findById(id);
        if(expectEmpty && cfChargingStationDevice!=null){
            ExceptionCast.cast(CommonCode.DUPLICATE_DATA);
        }else if(!expectEmpty && cfChargingStationDevice==null){
            ExceptionCast.cast(ChargingCode.BIND_LICENSE_PLATES_REPEATEDLY);
        }
        return cfChargingStationDevice;
    }

    @Override
    public QueryWrapper<CfChargingStationDevice> getExampleByQuery(CfChargingStationDeviceQuery cfChargingStationDeviceQuery) {
        QueryWrapper<CfChargingStationDevice> cfChargingStationDeviceExample = Wrappers.query();
        QueryWrapper<CfChargingStationDevice> criteria = cfChargingStationDeviceExample;

        if(cfChargingStationDeviceQuery.getId()!=null){
            criteria.eq("id", cfChargingStationDeviceQuery.getId());
        }
        if(cfChargingStationDeviceQuery.getIds()!=null && cfChargingStationDeviceQuery.getIds().size()>0){
            criteria.in("id", cfChargingStationDeviceQuery.getIds());
        }
        if(cfChargingStationDeviceQuery.getChargingStationId()!=null){
            criteria.eq("charging_station_id", cfChargingStationDeviceQuery.getChargingStationId());
        }
        if(cfChargingStationDeviceQuery.getBarCode()!=null){
            criteria.eq("bar_code", cfChargingStationDeviceQuery.getBarCode());
        }
        if(cfChargingStationDeviceQuery.getBarCodes()!=null && cfChargingStationDeviceQuery.getBarCodes().size()>0){
            criteria.in("bar_code", cfChargingStationDeviceQuery.getBarCodes());
        }
        if(cfChargingStationDeviceQuery.getNoticed()!=null){
            criteria.eq("noticed", cfChargingStationDeviceQuery.getNoticed());
        }
        if(cfChargingStationDeviceQuery.getModel()!=null){
            criteria.eq("model", cfChargingStationDeviceQuery.getModel());
        }
        if(cfChargingStationDeviceQuery.getBrand()!=null){
            criteria.eq("brand", cfChargingStationDeviceQuery.getBrand());
        }
        if(cfChargingStationDeviceQuery.getStatus()!=null){
            criteria.eq("status", cfChargingStationDeviceQuery.getStatus());
        }
        if(cfChargingStationDeviceQuery.getMinLastOnlineTime()!=null){
            criteria.ge("last_online_time", cfChargingStationDeviceQuery.getMinLastOnlineTime());
        }
        if(cfChargingStationDeviceQuery.getMaxLastOnlineTime()!=null){
            criteria.le("last_online_time", cfChargingStationDeviceQuery.getMaxLastOnlineTime());
        }
        if(StringUtils.isNotEmpty(cfChargingStationDeviceQuery.getLinkMode())){
            criteria.eq("link_mode", cfChargingStationDeviceQuery.getLinkMode());
        }
        if(cfChargingStationDeviceQuery.getType()!=null){
            criteria.eq("type", cfChargingStationDeviceQuery.getType());
        }
        if(StringUtils.isNotEmpty(cfChargingStationDeviceQuery.getCheckpointId())){
            criteria.eq("checkpoint_id", cfChargingStationDeviceQuery.getCheckpointId());
        }
        if(StringUtils.isNotEmpty(cfChargingStationDeviceQuery.getProductId())){
            criteria.eq("product_id", cfChargingStationDeviceQuery.getProductId());
        }
        if(cfChargingStationDeviceQuery.getUsername()!=null){
            criteria.eq("username", cfChargingStationDeviceQuery.getUsername());
        }
        if(cfChargingStationDeviceQuery.getPassword()!=null){
            criteria.eq("password", cfChargingStationDeviceQuery.getPassword());
        }
        if(cfChargingStationDeviceQuery.getMacAddress()!=null){
            criteria.eq("mac_address", cfChargingStationDeviceQuery.getMacAddress());
        }
        
        if(StringUtils.isNotEmpty(cfChargingStationDeviceQuery.getOrderBy())){
            cfChargingStationDeviceExample.last("order by " + cfChargingStationDeviceQuery.getOrderBy());
        }
        if(cfChargingStationDeviceQuery.getPage()!=null && cfChargingStationDeviceQuery.getSize()!=null){
            PageHelper.startPage(cfChargingStationDeviceQuery.getPage(), cfChargingStationDeviceQuery.getSize());
        }
        
        return cfChargingStationDeviceExample;
    }

    @Override
    public List<CfChargingStationDevice> getListByQuery(CfChargingStationDeviceQuery cfChargingStationDeviceQuery) {
        return cfChargingStationDeviceMapper.selectList(getExampleByQuery(cfChargingStationDeviceQuery));
    }

    @Override
    public Integer countByQuery(CfChargingStationDeviceQuery cfChargingStationDeviceQuery) {
        cfChargingStationDeviceQuery.setPage(null);
        return cfChargingStationDeviceMapper.selectCount(getExampleByQuery(cfChargingStationDeviceQuery)).intValue();
    }
}

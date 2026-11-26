package com.cf.charging.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.charging.dao.mapper.CfChargingStationDeviceLinkUserMapper;
import com.cf.charging.domain.CfChargingStationDeviceLinkUser;
import com.cf.charging.domain.request.CfChargingStationDeviceLinkUserQuery;
import com.cf.charging.service.CfChargingStationDeviceLinkUserService;
import com.cf.framework.utils.IdWorker;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfChargingStationDeviceLinkUserServiceImpl implements CfChargingStationDeviceLinkUserService {

    @Autowired
    private CfChargingStationDeviceLinkUserMapper cfChargingStationDeviceLinkUserMapper;
    @Autowired
    private IdWorker idWorker;

    @Override
    public CfChargingStationDeviceLinkUser add(CfChargingStationDeviceLinkUser cfChargingStationDeviceLinkUser) {
        cfChargingStationDeviceLinkUser.setId(idWorker.nextId());
        cfChargingStationDeviceLinkUserMapper.insert(cfChargingStationDeviceLinkUser);
        return cfChargingStationDeviceLinkUser;
    }

    @Override
    public CfChargingStationDeviceLinkUser update(CfChargingStationDeviceLinkUser cfChargingStationDeviceLinkUser) {
        cfChargingStationDeviceLinkUserMapper.updateById(cfChargingStationDeviceLinkUser);
        return cfChargingStationDeviceLinkUser;
    }

    @Override
    public Integer updateByQuery(CfChargingStationDeviceLinkUser cfChargingStationDeviceLinkUser, CfChargingStationDeviceLinkUserQuery cfChargingStationDeviceLinkUserQuery) {
        return cfChargingStationDeviceLinkUserMapper.update(cfChargingStationDeviceLinkUser, getExampleByQuery(cfChargingStationDeviceLinkUserQuery));
    }

    @Override
    public Integer delete(String id) {
        return cfChargingStationDeviceLinkUserMapper.deleteById(id);
    }

    @Override
    public QueryWrapper<CfChargingStationDeviceLinkUser> getExampleByQuery(CfChargingStationDeviceLinkUserQuery cfChargingStationDeviceLinkUserQuery) {
        QueryWrapper<CfChargingStationDeviceLinkUser> cfChargingStationDeviceLinkUserExample = Wrappers.query();
        QueryWrapper<CfChargingStationDeviceLinkUser> criteria = cfChargingStationDeviceLinkUserExample;

        if(cfChargingStationDeviceLinkUserQuery.getChargingStationId()!=null){
            criteria.eq("charging_station_id", cfChargingStationDeviceLinkUserQuery.getChargingStationId());
        }
        if(cfChargingStationDeviceLinkUserQuery.getUid()!=null){
            criteria.eq("uid", cfChargingStationDeviceLinkUserQuery.getUid());
        }
        if(cfChargingStationDeviceLinkUserQuery.getDeviceId()!=null){
            criteria.eq("device_id", cfChargingStationDeviceLinkUserQuery.getDeviceId());
        }

        if(StringUtils.isNotEmpty(cfChargingStationDeviceLinkUserQuery.getOrderBy())){
            cfChargingStationDeviceLinkUserExample.last("order by " + cfChargingStationDeviceLinkUserQuery.getOrderBy());
        }
        if(cfChargingStationDeviceLinkUserQuery.getPage()!=null && cfChargingStationDeviceLinkUserQuery.getSize()!=null){
            PageHelper.startPage(cfChargingStationDeviceLinkUserQuery.getPage(), cfChargingStationDeviceLinkUserQuery.getSize());
        }
        return cfChargingStationDeviceLinkUserExample;
    }

    @Override
    public List<CfChargingStationDeviceLinkUser> getListByQuery(CfChargingStationDeviceLinkUserQuery cfChargingStationDeviceLinkUserQuery) {
        return cfChargingStationDeviceLinkUserMapper.selectList(getExampleByQuery(cfChargingStationDeviceLinkUserQuery));
    }

    @Override
    public Integer countByQuery(CfChargingStationDeviceLinkUserQuery cfChargingStationDeviceLinkUserQuery) {
        cfChargingStationDeviceLinkUserQuery.setPage(null);
        return cfChargingStationDeviceLinkUserMapper.selectCount(getExampleByQuery(cfChargingStationDeviceLinkUserQuery)).intValue();
    }

    @Override
    public Integer deleteByQuery(CfChargingStationDeviceLinkUserQuery cfChargingStationDeviceLinkUserQuery) {
        return cfChargingStationDeviceLinkUserMapper.delete(getExampleByQuery(cfChargingStationDeviceLinkUserQuery));
    }

    @Override
    public Integer batchAdd(List<CfChargingStationDeviceLinkUser> cfChargingStationDeviceLinkUserList) {
        String batchAddLinkSQL = "insert into cf_charging_station_device_link_user (id, device_id, uid, charging_station_id) values ";
        for(CfChargingStationDeviceLinkUser cfChargingStationDeviceLinkUser: cfChargingStationDeviceLinkUserList){
            batchAddLinkSQL += "('"+idWorker.nextId()+"','"+cfChargingStationDeviceLinkUser.getDeviceId()+"','"+cfChargingStationDeviceLinkUser.getUid()+"','"+cfChargingStationDeviceLinkUser.getChargingStationId()+"'),";
        }
        batchAddLinkSQL = batchAddLinkSQL.substring(0, batchAddLinkSQL.length()-1);
        return cfChargingStationDeviceLinkUserMapper.batchAdd(batchAddLinkSQL);
    }
}

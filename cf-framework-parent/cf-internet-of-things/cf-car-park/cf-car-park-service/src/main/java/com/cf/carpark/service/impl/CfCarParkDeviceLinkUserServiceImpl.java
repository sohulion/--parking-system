package com.cf.carpark.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.carpark.dao.mapper.CfCarParkDeviceLinkUserMapper;
import com.cf.carpark.domain.CfCarParkDeviceLinkUser;
import com.cf.carpark.domain.request.CfCarParkDeviceLinkUserQuery;
import com.cf.carpark.service.CfCarParkDeviceLinkUserService;
import com.cf.framework.utils.IdWorker;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfCarParkDeviceLinkUserServiceImpl implements CfCarParkDeviceLinkUserService {

    @Autowired
    private CfCarParkDeviceLinkUserMapper cfCarParkDeviceLinkUserMapper;
    @Autowired
    private IdWorker idWorker;

    @Override
    public CfCarParkDeviceLinkUser add(CfCarParkDeviceLinkUser cfCarParkDeviceLinkUser) {
        cfCarParkDeviceLinkUser.setId(idWorker.nextId());
        cfCarParkDeviceLinkUserMapper.insert(cfCarParkDeviceLinkUser);
        return cfCarParkDeviceLinkUser;
    }

    @Override
    public Integer batchAdd(List<CfCarParkDeviceLinkUser> cfCarParkDeviceLinkUsers) {
        String batchAddLinkSQL = "insert into cf_car_park_device_link_user (id, device_id, check_point_id, uid, car_park_id) values ";
        for(CfCarParkDeviceLinkUser cfCarParkDeviceLinkUser: cfCarParkDeviceLinkUsers){
            batchAddLinkSQL += "('"+idWorker.nextId()+"','"+cfCarParkDeviceLinkUser.getDeviceId()+"','"+cfCarParkDeviceLinkUser.getCheckPointId()+"','"+cfCarParkDeviceLinkUser.getUid()+"','"+cfCarParkDeviceLinkUser.getCarParkId()+"'),";
        }
        batchAddLinkSQL = batchAddLinkSQL.substring(0, batchAddLinkSQL.length()-1);
        return cfCarParkDeviceLinkUserMapper.batchAdd(batchAddLinkSQL);
    }

    @Override
    public Integer deleteByQuery(CfCarParkDeviceLinkUserQuery cfCarParkDeviceLinkUserQuery) {
        return cfCarParkDeviceLinkUserMapper.delete(getExampleByQuery(cfCarParkDeviceLinkUserQuery));
    }

    @Override
    public List<CfCarParkDeviceLinkUser> getListByQuery(CfCarParkDeviceLinkUserQuery cfCarParkDeviceLinkUserQuery) {
        return cfCarParkDeviceLinkUserMapper.selectList(getExampleByQuery(cfCarParkDeviceLinkUserQuery));
    }

    @Override
    public QueryWrapper<CfCarParkDeviceLinkUser> getExampleByQuery(CfCarParkDeviceLinkUserQuery cfCarParkDeviceLinkUserQuery) {
        QueryWrapper<CfCarParkDeviceLinkUser> cfCarParkDeviceLinkUserExample = Wrappers.query();
        QueryWrapper<CfCarParkDeviceLinkUser> criteria = cfCarParkDeviceLinkUserExample;
        if(cfCarParkDeviceLinkUserQuery.getDeviceId()!=null){
            criteria.eq("device_id", cfCarParkDeviceLinkUserQuery.getDeviceId());
        }
        if(cfCarParkDeviceLinkUserQuery.getCheckPointId()!=null){
            criteria.eq("check_point_id", cfCarParkDeviceLinkUserQuery.getCheckPointId());
        }
        if(cfCarParkDeviceLinkUserQuery.getUid()!=null){
            criteria.eq("uid", cfCarParkDeviceLinkUserQuery.getUid());
        }
        if(cfCarParkDeviceLinkUserQuery.getCarParkId()!=null){
            criteria.eq("car_park_id", cfCarParkDeviceLinkUserQuery.getCarParkId());
        }
        if(cfCarParkDeviceLinkUserQuery.getDeviceIds()!=null && cfCarParkDeviceLinkUserQuery.getDeviceIds().size()>0){
            criteria.in("device_id", cfCarParkDeviceLinkUserQuery.getDeviceIds());
        }
        return cfCarParkDeviceLinkUserExample;
    }
}

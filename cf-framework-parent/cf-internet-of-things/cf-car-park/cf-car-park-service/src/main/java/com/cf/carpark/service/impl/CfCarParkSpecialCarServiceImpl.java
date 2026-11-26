package com.cf.carpark.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.carpark.dao.mapper.CfCarParkSpecialCarMapper;
import com.cf.carpark.domain.CfCarParkSpecialCar;
import com.cf.carpark.domain.request.CfCarParkSpecialCarQuery;
import com.cf.carpark.service.CfCarParkSpecialCarService;
import com.cf.framework.domain.response.CommonCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.framework.utils.DateUtil;
import com.cf.framework.utils.DbUtils;
import com.cf.framework.utils.IdWorker;
import com.cf.pay.domain.CfCouponActivity;
import com.cf.pay.domain.request.CfCouponActivityQuery;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfCarParkSpecialCarServiceImpl implements CfCarParkSpecialCarService {

    @Autowired
    private IdWorker idWorker;
    @Autowired
    private CfCarParkSpecialCarMapper cfCarParkSpecialCarMapper;


    @Override
    public CfCarParkSpecialCar add(CfCarParkSpecialCar cfCarParkSpecialCar) {
        cfCarParkSpecialCar.setId(idWorker.nextId());
        cfCarParkSpecialCar.setCreateTime(System.currentTimeMillis());
        cfCarParkSpecialCarMapper.insert(cfCarParkSpecialCar);
        return cfCarParkSpecialCar;
    }

    @Override
    public Integer batchAdd(List<CfCarParkSpecialCar> cfCarParkSpecialCarList) {
        return cfCarParkSpecialCarMapper.batchAdd(cfCarParkSpecialCarList);
    }

    @Override
    public CfCarParkSpecialCar update(CfCarParkSpecialCar cfCarParkSpecialCar) {
        cfCarParkSpecialCarMapper.updateById(cfCarParkSpecialCar);
        return cfCarParkSpecialCar;
    }

    @Override
    public Integer delete(String id) {
        return cfCarParkSpecialCarMapper.deleteById(id);
    }

    @Override
    public Integer deleteByQuery(CfCarParkSpecialCarQuery cfCarParkSpecialCarQuery) {
        return cfCarParkSpecialCarMapper.delete(getExampleByQuery(cfCarParkSpecialCarQuery));
    }

    @Override
    public CfCarParkSpecialCar findById(String id) {
        return cfCarParkSpecialCarMapper.selectById(id);
    }

    @Override
    public CfCarParkSpecialCar findById(String id, boolean expectEmpty) {
        CfCarParkSpecialCar carParkSpecialCar = findById(id);
        if(expectEmpty && carParkSpecialCar!=null){
            ExceptionCast.cast(CommonCode.DUPLICATE_DATA);
        }
        if(!expectEmpty && carParkSpecialCar==null){
            ExceptionCast.cast(CommonCode.NO_MORE_DATAS);
        }
        return carParkSpecialCar;
    }

    @Override
    public QueryWrapper<CfCarParkSpecialCar> getExampleByQuery(CfCarParkSpecialCarQuery cfCarParkSpecialCarQuery) {
        QueryWrapper<CfCarParkSpecialCar> cfCarParkSpecialCarExample = Wrappers.query();
        QueryWrapper<CfCarParkSpecialCar> criteria = cfCarParkSpecialCarExample;
        if(cfCarParkSpecialCarQuery.getId()!=null){
            criteria.eq("id", cfCarParkSpecialCarQuery.getId());
        }
        if(cfCarParkSpecialCarQuery.getCarParkId()!=null){
            criteria.eq("car_park_id", cfCarParkSpecialCarQuery.getCarParkId());
        }
        if(cfCarParkSpecialCarQuery.getCarParkIds()!=null){
            criteria.in("car_park_id", cfCarParkSpecialCarQuery.getCarParkIds());
        }
        if(cfCarParkSpecialCarQuery.getPhone()!=null){
            criteria.eq("phone", cfCarParkSpecialCarQuery.getPhone());
        }
        if(cfCarParkSpecialCarQuery.getNumberPlate()!=null){
            criteria.eq("number_plate", cfCarParkSpecialCarQuery.getNumberPlate());
        }
        if(cfCarParkSpecialCarQuery.getUid()!=null){
            criteria.eq("uid", cfCarParkSpecialCarQuery.getUid());
        }
        if(cfCarParkSpecialCarQuery.getTypeKey()!=null){
            criteria.eq("type_key", cfCarParkSpecialCarQuery.getTypeKey());
        }
        if(cfCarParkSpecialCarQuery.getStatus()!=null){
            criteria.eq("status", cfCarParkSpecialCarQuery.getStatus());
        }
        if(cfCarParkSpecialCarQuery.getMinStartTime()!=null){
            criteria.ge("start_time", cfCarParkSpecialCarQuery.getMinStartTime());
        }
        if(cfCarParkSpecialCarQuery.getMaxStartTime()!=null){
            criteria.le("start_time", cfCarParkSpecialCarQuery.getMaxStartTime());
        }
        if(cfCarParkSpecialCarQuery.getMinEndTime()!=null){
            criteria.ge("end_time", cfCarParkSpecialCarQuery.getMinEndTime());
        }
        if(cfCarParkSpecialCarQuery.getMaxEndTime()!=null){
            criteria.le("end_time", cfCarParkSpecialCarQuery.getMaxEndTime());
        }
        if(cfCarParkSpecialCarQuery.getMinCreateTime()!=null){
            criteria.ge("create_time", cfCarParkSpecialCarQuery.getMinCreateTime());
        }
        if(cfCarParkSpecialCarQuery.getMaxCreateTime()!=null){
            criteria.le("create_time", cfCarParkSpecialCarQuery.getMaxCreateTime());
        }
        if(cfCarParkSpecialCarQuery.getMaxAutoGiveAwayTime()!=null){
            criteria.le("auto_give_away_time", cfCarParkSpecialCarQuery.getMaxAutoGiveAwayTime());
        }
        if(cfCarParkSpecialCarQuery.getAutoGiveAway()!=null){
            criteria.eq("auto_give_away", cfCarParkSpecialCarQuery.getAutoGiveAway());
        }
        if(cfCarParkSpecialCarQuery.getAutoGiveAwayDate()!=null){
            criteria.eq("auto_give_away_date", cfCarParkSpecialCarQuery.getAutoGiveAwayDate());
        }

        if(StringUtils.isNotEmpty(cfCarParkSpecialCarQuery.getOrderBy())){
            cfCarParkSpecialCarExample.last("order by " + cfCarParkSpecialCarQuery.getOrderBy());
        }
        if(cfCarParkSpecialCarQuery.getPage()!=null && cfCarParkSpecialCarQuery.getSize()!=null){
            PageHelper.startPage(cfCarParkSpecialCarQuery.getPage(), cfCarParkSpecialCarQuery.getSize());
        }
        return cfCarParkSpecialCarExample;
    }

    @Override
    public List<CfCarParkSpecialCar> getListByQuery(CfCarParkSpecialCarQuery cfCarParkSpecialCarQuery) {
        return cfCarParkSpecialCarMapper.selectList(getExampleByQuery(cfCarParkSpecialCarQuery));
    }

    @Override
    public List<CfCarParkSpecialCar> selectContinCarParkByQuery(CfCarParkSpecialCarQuery cfCarParkSpecialCarQuery) {
        return cfCarParkSpecialCarMapper.selectContinCarParkByQuery(cfCarParkSpecialCarQuery);
    }

    @Override
    public Integer countByQuery(CfCarParkSpecialCarQuery cfCarParkSpecialCarQuery) {
        cfCarParkSpecialCarQuery.setPage(null);
        return cfCarParkSpecialCarMapper.selectCount(getExampleByQuery(cfCarParkSpecialCarQuery)).intValue();
    }

    @Override
    public void handleAutoGiveAway() throws Exception {
        //获取今天日期
        String todayStr = DateUtil.stampToDate(System.currentTimeMillis(), "dd");
        //获取今天要自动赠送的停车时长
        CfCarParkSpecialCarQuery cfCarParkSpecialCarQuery = new CfCarParkSpecialCarQuery();
        cfCarParkSpecialCarQuery.setAutoGiveAwayDate(todayStr);
        cfCarParkSpecialCarQuery.setAutoGiveAway((byte)1);
        cfCarParkSpecialCarQuery.setMaxAutoGiveAwayTime(DateUtil.getSameDayMinOrMaxTimestamp("min"));
        cfCarParkSpecialCarQuery.setPage(1);
        cfCarParkSpecialCarQuery.setSize(300);
        CfCarParkSpecialCar cfCarParkSpecialCar = new CfCarParkSpecialCar();
        List<CfCarParkSpecialCar> cfCarParkSpecialCarList = getListByQuery(cfCarParkSpecialCarQuery);
        if(cfCarParkSpecialCarList!=null && cfCarParkSpecialCarList.size()>0){
            for(CfCarParkSpecialCar carParkSpecialCar: cfCarParkSpecialCarList){
                //设置自动赠送时间
                cfCarParkSpecialCar.setId(carParkSpecialCar.getId());
                cfCarParkSpecialCar.setAutoGiveAwayTime(System.currentTimeMillis());
                if(carParkSpecialCar.getAutoGiveAwayAmount().doubleValue()<=0){
                    update(cfCarParkSpecialCar);
                    continue;
                }
                if(carParkSpecialCar.getAutoCleared()==(byte)1){
                    cfCarParkSpecialCar.setRemainingParkTime(carParkSpecialCar.getAutoGiveAwayAmount().longValue());
                }else{
                    Long remainingParkTime = carParkSpecialCar.getRemainingParkTime();
                    cfCarParkSpecialCar.setRemainingParkTime(remainingParkTime+carParkSpecialCar.getAutoGiveAwayAmount().longValue());
                }
                update(cfCarParkSpecialCar);
            }
        }
    }
}

package com.cf.carpark.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.carpark.dao.mapper.CfCarParkVisitMapper;
import com.cf.carpark.domain.CfCarParkVisit;
import com.cf.carpark.domain.request.CfCarParkVisitQuery;
import com.cf.carpark.service.CfCarParkVisitService;
import com.cf.framework.domain.carpark.response.CarParkCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.framework.utils.DbUtils;
import com.cf.framework.utils.IdWorker;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfCarParkVisitServiceImpl implements CfCarParkVisitService {

    @Autowired
    private IdWorker idWorker;
    @Autowired
    private CfCarParkVisitMapper cfCarParkVisitMapper;

    @Override
    public CfCarParkVisit add(CfCarParkVisit cfCarParkVisit) {
        cfCarParkVisit.setId(idWorker.nextLongId());
        cfCarParkVisit.setCreateTime(System.currentTimeMillis());
        cfCarParkVisitMapper.insert(cfCarParkVisit);
        return cfCarParkVisit;
    }

    @Override
    public CfCarParkVisit update(CfCarParkVisit cfCarParkVisit) {
        cfCarParkVisitMapper.updateById(cfCarParkVisit);
        return cfCarParkVisit;
    }

    @Override
    public Integer updateByQuery(CfCarParkVisit cfCarParkVisit, CfCarParkVisitQuery cfCarParkVisitQuery) {
        return cfCarParkVisitMapper.update(cfCarParkVisit, getExampleByQuery(cfCarParkVisitQuery));
    }

    @Override
    public Integer delete(Long id) {
        return cfCarParkVisitMapper.deleteById(id);
    }

    @Override
    public Integer deleteByQuery(CfCarParkVisitQuery cfCarParkVisitQuery) {
        return cfCarParkVisitMapper.delete(getExampleByQuery(cfCarParkVisitQuery));
    }

    @Override
    public CfCarParkVisit findById(Long id) {
        return cfCarParkVisitMapper.selectById(id);
    }

    @Override
    public CfCarParkVisit findById(Long id, boolean expectEmpty) {
        CfCarParkVisit cfCarParkVisit = findById(id);
        if(cfCarParkVisit==null && !expectEmpty){
            ExceptionCast.cast(CarParkCode.VISIT_RECORD_NOT_FOUND);
        }
        if(cfCarParkVisit!=null && expectEmpty){
            ExceptionCast.cast(CarParkCode.VISIT_RECORD_ALREADY_EXISTS);
        }
        return cfCarParkVisit;
    }

    @Override
    public QueryWrapper<CfCarParkVisit> getExampleByQuery(CfCarParkVisitQuery cfCarParkVisitQuery) {
        QueryWrapper<CfCarParkVisit> cfCarParkVisitExample = Wrappers.query();
        QueryWrapper<CfCarParkVisit> criteria = cfCarParkVisitExample;
        if(cfCarParkVisitQuery.getCarParkId()!=null){
            criteria.eq("car_park_id", cfCarParkVisitQuery.getCarParkId());
        }
        if(cfCarParkVisitQuery.getCarParkIds()!=null && cfCarParkVisitQuery.getCarParkIds().size()>0){
            criteria.in("car_park_id", cfCarParkVisitQuery.getCarParkIds());
        }
        if(cfCarParkVisitQuery.getFromUid()!=null){
            criteria.eq("from_uid", cfCarParkVisitQuery.getFromUid());
        }
        if(cfCarParkVisitQuery.getToUid()!=null){
            criteria.eq("to_uid", cfCarParkVisitQuery.getToUid());
        }
        if(cfCarParkVisitQuery.getPlateNumber()!=null){
            criteria.eq("plate_number", cfCarParkVisitQuery.getPlateNumber());
        }
        if(cfCarParkVisitQuery.getMinCreateTime()!=null){
            criteria.ge("create_time", cfCarParkVisitQuery.getMinCreateTime());
        }
        if(cfCarParkVisitQuery.getMaxCreateTime()!=null){
            criteria.le("create_time", cfCarParkVisitQuery.getMaxCreateTime());
        }

        if(cfCarParkVisitQuery.getProcessTime()!=null){
            criteria.eq("process_time", cfCarParkVisitQuery.getProcessTime());
        }
        if(cfCarParkVisitQuery.getMinProcessTime()!=null){
            criteria.ge("process_time", cfCarParkVisitQuery.getMinProcessTime());
        }
        if(cfCarParkVisitQuery.getMaxProcessTime()!=null){
            criteria.le("process_time", cfCarParkVisitQuery.getMaxProcessTime());
        }

        if(cfCarParkVisitQuery.getVisitTime()!=null){
            criteria.eq("visit_time", cfCarParkVisitQuery.getVisitTime());
        }
        if(cfCarParkVisitQuery.getMinVisitTime()!=null){
            criteria.ge("visit_time", cfCarParkVisitQuery.getMinVisitTime());
        }
        if(cfCarParkVisitQuery.getMaxVisitTime()!=null){
            criteria.le("visit_time", cfCarParkVisitQuery.getMaxVisitTime());
        }



        if(StringUtils.isNotEmpty(cfCarParkVisitQuery.getOrderBy())){
            cfCarParkVisitExample.last("order by " + cfCarParkVisitQuery.getOrderBy());
        }
        if(cfCarParkVisitQuery.getPage()!=null && cfCarParkVisitQuery.getSize()!=null){
            PageHelper.startPage(cfCarParkVisitQuery.getPage(), cfCarParkVisitQuery.getSize());
        }
        return cfCarParkVisitExample;
    }

    @Override
    public List<CfCarParkVisit> getListByQuery(CfCarParkVisitQuery cfCarParkVisitQuery) {
        return cfCarParkVisitMapper.selectList(getExampleByQuery(cfCarParkVisitQuery));
    }

    @Override
    public Integer countByQuery(CfCarParkVisitQuery cfCarParkVisitQuery) {
        cfCarParkVisitQuery.setPage(null);
        cfCarParkVisitQuery.setSize(null);
        return cfCarParkVisitMapper.selectCount(getExampleByQuery(cfCarParkVisitQuery)).intValue();
    }

    @Override
    public List<CfCarParkVisit> selectContinByQuery(CfCarParkVisitQuery cfCarParkVisitQuery) {
        ArrayList<String> allowOrderBy = new ArrayList<>();
        allowOrderBy.add("cpvt.create_time asc");
        allowOrderBy.add("cpvt.create_time desc");
        allowOrderBy.add("cpvt.process_time asc");
        allowOrderBy.add("cpvt.process_time desc");
        allowOrderBy.add("cpvt.visit_time asc");
        allowOrderBy.add("cpvt.visit_time desc");
        allowOrderBy.add("cpvt.expiration_time asc");
        allowOrderBy.add("cpvt.expiration_time desc");
        cfCarParkVisitQuery.setOrderBy(DbUtils.makeAllowOrderBy(allowOrderBy,cfCarParkVisitQuery.getOrderBy()));
        return cfCarParkVisitMapper.selectContinByQuery(cfCarParkVisitQuery);
    }
}

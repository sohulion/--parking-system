package com.cf.charging.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.charging.dao.mapper.CfChargingStationMapper;
import com.cf.charging.domain.CfChargingStation;
import com.cf.charging.domain.CfChargingUseLog;
import com.cf.charging.domain.request.CfChargingStationQuery;
import com.cf.charging.service.CfChargingStationService;
import com.cf.framework.domain.response.CommonCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.framework.utils.DateUtil;
import com.cf.framework.utils.DbUtils;
import com.cf.framework.utils.IdWorker;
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
public class CfChargingStationServiceImpl implements CfChargingStationService {

    @Autowired
    private CfChargingStationMapper cfChargingStationMapper;
    @Autowired
    private IdWorker idWorker;

    @Override
    public CfChargingStation add(CfChargingStation cfChargingStation) {
        cfChargingStation.setId(idWorker.nextId());
        cfChargingStationMapper.insert(cfChargingStation);
        return cfChargingStation;
    }

    @Override
    public CfChargingStation update(CfChargingStation cfChargingStation) {
        cfChargingStationMapper.updateById(cfChargingStation);
        return cfChargingStation;
    }

    @Override
    public Integer updateByQuery(CfChargingStation cfChargingStation, CfChargingStationQuery cfChargingStationQuery) {
        return cfChargingStationMapper.update(cfChargingStation, getExampleByQuery(cfChargingStationQuery));
    }

    @Override
    public Integer delete(String id) {
        return cfChargingStationMapper.deleteById(id);
    }

    @Override
    public CfChargingStation findById(String id) {
        return cfChargingStationMapper.selectById(id);
    }

    @Override
    public CfChargingStation findById(String id, boolean expectEmty) {
        CfChargingStation cfChargingStation = findById(id);
        if(expectEmty && cfChargingStation!=null){
            ExceptionCast.cast(CommonCode.DUPLICATE_DATA);
        }else if(!expectEmty && cfChargingStation==null){
            ExceptionCast.cast(CommonCode.NO_MORE_DATAS);
        }
        return cfChargingStation;
    }

    @Override
    public QueryWrapper<CfChargingStation> getExampleByQuery(CfChargingStationQuery cfChargingStationQuery) {
        QueryWrapper<CfChargingStation> cfChargingStationExample = Wrappers.query();
        QueryWrapper<CfChargingStation> criteria = cfChargingStationExample;
        if(StringUtils.isNotEmpty(cfChargingStationQuery.getId())){
            criteria.eq("id", cfChargingStationQuery.getId());
        }
        if(cfChargingStationQuery.getIds()!=null && cfChargingStationQuery.getIds().size()>0){
            criteria.in("id", cfChargingStationQuery.getIds());
        }
        if(StringUtils.isNotEmpty(cfChargingStationQuery.getStationName())){
            criteria.like("station_name", "%"+cfChargingStationQuery.getStationName()+"%");
        }
        if(cfChargingStationQuery.getMinPositionX()!=null){
            criteria.ge("position_x", cfChargingStationQuery.getMinPositionX());
        }
        if(cfChargingStationQuery.getMaxPositionX()!=null){
            criteria.le("position_x", cfChargingStationQuery.getMaxPositionX());
        }
        if(cfChargingStationQuery.getMinPositionY()!=null){
            criteria.ge("position_y", cfChargingStationQuery.getMinPositionY());
        }
        if(cfChargingStationQuery.getMaxPositionY()!=null){
            criteria.le("position_y", cfChargingStationQuery.getMaxPositionY());
        }
        if(cfChargingStationQuery.getMinStartBusinessTime()!=null){
            criteria.ge("start_business_time", cfChargingStationQuery.getMinStartBusinessTime());
        }
        if(cfChargingStationQuery.getMaxStartBusinessTime()!=null){
            criteria.le("start_business_time", cfChargingStationQuery.getMaxStartBusinessTime());
        }
        if(cfChargingStationQuery.getMinEndBusinessTime()!=null){
            criteria.ge("end_business_time", cfChargingStationQuery.getMinEndBusinessTime());
        }
        if(cfChargingStationQuery.getMaxEndBusinessTime()!=null){
            criteria.le("end_business_time", cfChargingStationQuery.getMaxEndBusinessTime());
        }

        if(StringUtils.isNotEmpty(cfChargingStationQuery.getOrderBy())){
            cfChargingStationExample.last("order by " + cfChargingStationQuery.getOrderBy());
        }
        if(cfChargingStationQuery.getPage()!=null && cfChargingStationQuery.getSize()!=null){
            PageHelper.startPage(cfChargingStationQuery.getPage(), cfChargingStationQuery.getSize());
        }
        return cfChargingStationExample;
    }

    @Override
    public List<CfChargingStation> getListByQuery(CfChargingStationQuery cfChargingStationQuery) {
        return cfChargingStationMapper.selectList(getExampleByQuery(cfChargingStationQuery));
    }

    @Override
    public Integer countByQuery(CfChargingStationQuery cfChargingStationQuery) {
        cfChargingStationQuery.setPage(null);
        return cfChargingStationMapper.selectCount(getExampleByQuery(cfChargingStationQuery)).intValue();
    }

    @Override
    public List<CfChargingStation> selectListByCondition(Map<String, Map<String, Object>> conditions, Map<String, String> allowFiledsMap, List<String> allowFileds) {
        String sql = "SELECT cst.* FROM cf_charging_station cst";
        sql = DbUtils.makeQuery(conditions, allowFiledsMap, allowFileds, sql, false);
        return cfChargingStationMapper.selectListByCondition(sql);
    }

    @Override
    public Integer selectListByConditionCounts(Map<String, Map<String, Object>> conditions, Map<String, String> allowFiledsMap, List<String> allowFileds) {
        String sql = "SELECT count(*) FROM cf_charging_station cst";
        conditions.remove("group");
        sql = DbUtils.makeQuery(conditions, allowFiledsMap, allowFileds, sql, false);
        return cfChargingStationMapper.selectListByConditionCounts(sql);
    }

    @Override
    public List<CfChargingStation> selectContalDistanceListByQuery(CfChargingStationQuery cfChargingStationQuery) throws Exception{
        int page = (cfChargingStationQuery.getPage() - 1)*cfChargingStationQuery.getSize();
        cfChargingStationQuery.setPage(page);
        return cfChargingStationMapper.selectContalDistanceListByQuery(cfChargingStationQuery);
    }

    @Override
    public Integer increaseOrreduceFieldValue(CfChargingStation cfChargingStation) {
        return cfChargingStationMapper.increaseOrreduceFieldValue(cfChargingStation);
    }
}

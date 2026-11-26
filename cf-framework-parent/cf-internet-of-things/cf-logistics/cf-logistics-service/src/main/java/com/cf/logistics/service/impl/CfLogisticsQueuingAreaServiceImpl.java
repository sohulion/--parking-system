package com.cf.logistics.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.framework.domain.response.CommonCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.framework.utils.DbUtils;
import com.cf.framework.utils.IdWorker;
import com.cf.logistics.dao.mapper.CfLogisticsQueuingAreaMapper;
import com.cf.logistics.domain.CfLogisticsQueuingArea;
import com.cf.logistics.domain.request.CfLogisticsQueuingAreaQuery;
import com.cf.logistics.service.CfLogisticsQueuingAreaService;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfLogisticsQueuingAreaServiceImpl implements CfLogisticsQueuingAreaService {

    @Autowired
    private CfLogisticsQueuingAreaMapper cfLogisticsQueuingAreaMapper;
    @Autowired
    private IdWorker idWorker;

    @Override
    public CfLogisticsQueuingArea add(CfLogisticsQueuingArea cfLogisticsQueuingArea) {
        cfLogisticsQueuingArea.setId(idWorker.nextLongId());
        cfLogisticsQueuingAreaMapper.insert(cfLogisticsQueuingArea);
        return cfLogisticsQueuingArea;
    }

    @Override
    public CfLogisticsQueuingArea update(CfLogisticsQueuingArea cfLogisticsQueuingArea) {
        cfLogisticsQueuingAreaMapper.updateById(cfLogisticsQueuingArea);
        return cfLogisticsQueuingArea;
    }

    @Override
    public Integer delete(Long id) {
        return cfLogisticsQueuingAreaMapper.deleteById(id);
    }

    @Override
    public CfLogisticsQueuingArea findById(Long id) {
        return cfLogisticsQueuingAreaMapper.selectById(id);
    }

    @Override
    public CfLogisticsQueuingArea findById(Long id, boolean expectEmpty) {
        CfLogisticsQueuingArea cfLogisticsQueuingArea = findById(id);
        if(expectEmpty && cfLogisticsQueuingArea!=null){
            ExceptionCast.cast(CommonCode.DUPLICATE_DATA);
        }
        if(!expectEmpty && cfLogisticsQueuingArea==null){
            ExceptionCast.cast(CommonCode.NO_MORE_DATAS);
        }
        return cfLogisticsQueuingArea;
    }

    @Override
    public QueryWrapper<CfLogisticsQueuingArea> getExampleByQuery(CfLogisticsQueuingAreaQuery cfLogisticsQueuingAreaQuery) {
        QueryWrapper<CfLogisticsQueuingArea> cfLogisticsQueuingAreaExample = Wrappers.query();
        QueryWrapper<CfLogisticsQueuingArea> criteria = cfLogisticsQueuingAreaExample;
        if(cfLogisticsQueuingAreaQuery.getIds()!=null && cfLogisticsQueuingAreaQuery.getIds().size()>0){
            criteria.in("id", cfLogisticsQueuingAreaQuery.getIds());
        }
        if(StringUtils.isNotEmpty(cfLogisticsQueuingAreaQuery.getAreaName())){
            criteria.like("area_name", "%"+cfLogisticsQueuingAreaQuery.getAreaName()+"%");
        }
        if(cfLogisticsQueuingAreaQuery.getGroupFlag()!=null){
            criteria.eq("group_flag", cfLogisticsQueuingAreaQuery.getGroupFlag());
        }

        if(StringUtils.isNotEmpty(cfLogisticsQueuingAreaQuery.getOrderBy())){
            cfLogisticsQueuingAreaExample.last("order by " + cfLogisticsQueuingAreaQuery.getOrderBy());
        }
        if(cfLogisticsQueuingAreaQuery.getPage()!=null && cfLogisticsQueuingAreaQuery.getSize()!=null){
            PageHelper.startPage(cfLogisticsQueuingAreaQuery.getPage(), cfLogisticsQueuingAreaQuery.getSize());
        }
        return cfLogisticsQueuingAreaExample;
    }

    @Override
    public List<CfLogisticsQueuingArea> getListByQuery(CfLogisticsQueuingAreaQuery cfLogisticsQueuingAreaQuery) {
        return cfLogisticsQueuingAreaMapper.selectList(getExampleByQuery(cfLogisticsQueuingAreaQuery));
    }

    @Override
    public List<CfLogisticsQueuingArea> selectListByQuery(CfLogisticsQueuingAreaQuery cfLogisticsQueuingAreaQuery) {
        ArrayList<String> allowOrderBy = new ArrayList<>();
        allowOrderBy.add("lgqa.used_queue_capacity asc");
        allowOrderBy.add("lgqa.used_queue_capacity desc");
        cfLogisticsQueuingAreaQuery.setOrderBy(DbUtils.makeAllowOrderBy(allowOrderBy,cfLogisticsQueuingAreaQuery.getOrderBy()));
        return cfLogisticsQueuingAreaMapper.selectListByQuery(cfLogisticsQueuingAreaQuery);
    }

    @Override
    public Integer countByQuery(CfLogisticsQueuingAreaQuery cfLogisticsQueuingAreaQuery) {
        cfLogisticsQueuingAreaQuery.setPage(null);
        cfLogisticsQueuingAreaQuery.setOrderBy(null);
        return cfLogisticsQueuingAreaMapper.selectCount(getExampleByQuery(cfLogisticsQueuingAreaQuery)).intValue();
    }
}

package com.cf.ad.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.ad.dao.mapper.CfAdLinksMapper;
import com.cf.ad.dao.mapper.CfAdMapper;
import com.cf.ad.domain.CfAd;
import com.cf.ad.domain.request.AdCounts;
import com.cf.ad.domain.request.CfAdQuery;
import com.cf.ad.service.CfAdService;
import com.cf.framework.utils.IdWorker;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfAdServiceImpl implements CfAdService {

    @Autowired
    private IdWorker idWorker;
    @Autowired
    private CfAdMapper cfAdMapper;
    @Autowired
    private CfAdLinksMapper cfAdLinksMapper;

    @Override
    public CfAd add(CfAd cfAd) {
        cfAd.setId(idWorker.nextId());
        cfAd.setCreateTime(System.currentTimeMillis());
        cfAdMapper.insert(cfAd);
        return cfAd;
    }

    @Override
    public CfAd update(CfAd cfAd) {
        cfAdMapper.updateById(cfAd);
        return cfAd;
    }

    @Override
    public Integer updateByQuery(CfAd cfAd, CfAdQuery cfAdQuery) {
        return cfAdMapper.update(cfAd, getExampleByQuery(cfAdQuery));
    }

    @Override
    public Integer delete(String id) {
        return null;
    }

    @Override
    public QueryWrapper<CfAd> getExampleByQuery(CfAdQuery cfAdQuery) {
        QueryWrapper<CfAd> cfAdExample = Wrappers.query();
        QueryWrapper<CfAd> criteria = cfAdExample;
        if(cfAdQuery.getId()!=null){
            criteria.eq("id", cfAdQuery.getId());
        }
        if(cfAdQuery.getMaterialType()!=null){
            criteria.eq("material_type", cfAdQuery.getMaterialType());
        }
        if(cfAdQuery.getMinStartTime()!=null){
            criteria.ge("start_time", cfAdQuery.getMinStartTime());
        }
        if(cfAdQuery.getMaxStartTime()!=null){
            criteria.le("start_time", cfAdQuery.getMaxStartTime());
        }
        if(cfAdQuery.getMinEndTime()!=null){
            criteria.ge("end_time", cfAdQuery.getMinEndTime());
        }
        if(cfAdQuery.getMaxEndTime()!=null){
            criteria.le("end_time", cfAdQuery.getMaxEndTime());
        }
        if(StringUtils.isNotEmpty(cfAdQuery.getOrderBy())){
            cfAdExample.last("order by " + cfAdQuery.getOrderBy());
        }
        if(cfAdQuery.getPage()!=null && cfAdQuery.getSize()!=null){
            PageHelper.startPage(cfAdQuery.getPage(), cfAdQuery.getSize());
        }
        return cfAdExample;
    }

    @Override
    public List<CfAd> getListByQuery(CfAdQuery cfAdQuery) {
        return cfAdMapper.selectList(getExampleByQuery(cfAdQuery));
    }

    @Override
    public Integer countByQuery(CfAdQuery cfAdQuery) {
        cfAdQuery.setPage(null);
        return cfAdMapper.selectCount(getExampleByQuery(cfAdQuery)).intValue();
    }

    @Override
    public Integer adCounts(AdCounts adCounts) {
        return cfAdLinksMapper.adCounts(adCounts);
    }
}

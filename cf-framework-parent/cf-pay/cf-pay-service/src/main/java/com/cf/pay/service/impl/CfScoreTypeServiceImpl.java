package com.cf.pay.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.framework.utils.IdWorker;
import com.cf.pay.dao.mapper.CfScoreTypeMapper;
import com.cf.pay.domain.CfScoreType;
import com.cf.pay.domain.request.CfScoreTypeQuery;
import com.cf.pay.service.CfScoreTypeService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfScoreTypeServiceImpl implements CfScoreTypeService {

    @Autowired
    private CfScoreTypeMapper cfScoreTypeMapper;
    @Autowired
    private IdWorker idWorker;

    @Override
    public CfScoreType add(CfScoreType scoreType) {
        scoreType.setId(idWorker.nextId());
        cfScoreTypeMapper.insert(scoreType);
        return scoreType;
    }

    @Override
    public CfScoreType update(CfScoreType scoreType) {
        cfScoreTypeMapper.updateById(scoreType);
        return scoreType;
    }

    @Override
    public Integer delete(String id) {
        return cfScoreTypeMapper.deleteById(id);
    }

    @Override
    public QueryWrapper<CfScoreType> getExampleByQuery(CfScoreTypeQuery cfScoreTypeQuery) {
        QueryWrapper<CfScoreType> cfScoreTypeExample = Wrappers.query();
        QueryWrapper<CfScoreType> criteria = cfScoreTypeExample;
        if(cfScoreTypeQuery.getId()!=null){
            criteria.eq("id", cfScoreTypeQuery.getId());
        }
        if(cfScoreTypeQuery.getKeyFlag()!=null){
            criteria.eq("key_flag", cfScoreTypeQuery.getKeyFlag());
        }
        return cfScoreTypeExample;
    }

    @Override
    public List<CfScoreType> getListByQuery(CfScoreTypeQuery cfScoreTypeQuery) {
        return cfScoreTypeMapper.selectList(getExampleByQuery(cfScoreTypeQuery));
    }
}

package com.cf.carpark.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.carpark.dao.mapper.CfCarParkPackageLogMapper;
import com.cf.carpark.domain.CfCarParkPackageLog;
import com.cf.carpark.domain.request.CfCarParkPackageLogQuery;
import com.cf.carpark.service.CfCarParkPackageLogService;
import com.cf.framework.utils.IdWorker;
import com.github.pagehelper.PageHelper;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfCarParkPackageLogServiceImpl implements CfCarParkPackageLogService {

    @Autowired
    private CfCarParkPackageLogMapper cfCarParkPackageLogMapper;
    @Autowired
    private IdWorker idWorker;

    @Override
    public CfCarParkPackageLog add(CfCarParkPackageLog cfCarParkPackageLog) {
        cfCarParkPackageLog.setId(idWorker.nextId());
        cfCarParkPackageLog.setActionTime(System.currentTimeMillis());
        cfCarParkPackageLogMapper.insert(cfCarParkPackageLog);
        return cfCarParkPackageLog;
    }

    @Override
    public CfCarParkPackageLog update(CfCarParkPackageLog cfCarParkPackageLog) {
        cfCarParkPackageLogMapper.updateById(cfCarParkPackageLog);
        return cfCarParkPackageLog;
    }

    @Override
    public Integer delete(String id) {
        return cfCarParkPackageLogMapper.deleteById(id);
    }

    @Override
    public Integer deleteByQuery(CfCarParkPackageLogQuery cfCarParkPackageLogQuery) {
        return cfCarParkPackageLogMapper.delete(getExampleByQuery(cfCarParkPackageLogQuery));
    }

    @Override
    public QueryWrapper<CfCarParkPackageLog> getExampleByQuery(CfCarParkPackageLogQuery cfCarParkPackageLogQuery) {
        QueryWrapper<CfCarParkPackageLog> cfCarParkPackageLogExample = Wrappers.query();
        QueryWrapper<CfCarParkPackageLog> criteria = cfCarParkPackageLogExample;
        if(cfCarParkPackageLogQuery.getPackageId()!=null){
            criteria.eq("package_id", cfCarParkPackageLogQuery.getPackageId());
        }
        if(cfCarParkPackageLogQuery.getPage()!=null && cfCarParkPackageLogQuery.getSize()!=null){
            PageHelper.startPage(cfCarParkPackageLogQuery.getPage(), cfCarParkPackageLogQuery.getSize());
        }
        return cfCarParkPackageLogExample;
    }

    @Override
    public Integer countByQuery(CfCarParkPackageLogQuery cfCarParkPackageLogQuery) {
        cfCarParkPackageLogQuery.setPage(null);
        return cfCarParkPackageLogMapper.selectCount(getExampleByQuery(cfCarParkPackageLogQuery)).intValue();
    }

    @Override
    public List<CfCarParkPackageLog> getListByQuery(CfCarParkPackageLogQuery cfCarParkPackageLogQuery) {
        return cfCarParkPackageLogMapper.selectList(getExampleByQuery(cfCarParkPackageLogQuery));
    }

    @Override
    public List<CfCarParkPackageLog> selectByQuery(CfCarParkPackageLogQuery cfCarParkPackageLogQuery) {
        return cfCarParkPackageLogMapper.selectByQuery(cfCarParkPackageLogQuery);
    }
}

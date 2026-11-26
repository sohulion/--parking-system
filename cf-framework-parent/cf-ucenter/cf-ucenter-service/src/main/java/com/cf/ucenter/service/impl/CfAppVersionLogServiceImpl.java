package com.cf.ucenter.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.framework.utils.IdWorker;
import com.cf.ucenter.dao.mapper.CfAppVersionLogMapper;
import com.cf.ucenter.domain.CfAppVersionLog;
import com.cf.ucenter.request.CfAppVersionLogQuery;
import com.cf.ucenter.service.CfAppVersionLogService;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * app版本发行记录服务
 *
 * @ClassName CfAppVersionLogServiceImpl
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfAppVersionLogServiceImpl implements CfAppVersionLogService {

    @Autowired
    private IdWorker idWorker;
    @Autowired
    private CfAppVersionLogMapper cfAppVersionLogMapper;

    @Override
    public CfAppVersionLog checkVersion(String platform, String versionNumber) {
        CfAppVersionLogQuery cfAppVersionLogQuery = new CfAppVersionLogQuery();
        cfAppVersionLogQuery.setPlatform(platform);
        cfAppVersionLogQuery.setVersionNumber(versionNumber);
        List<CfAppVersionLog> cfAppVersionLogs = getListByQuery(cfAppVersionLogQuery);
        if(cfAppVersionLogs!=null && cfAppVersionLogs.size()>0){
            cfAppVersionLogQuery.setVersionNumber(null);
            cfAppVersionLogQuery.setMinPublishTime(cfAppVersionLogs.get(0).getPublishTime()+1);
            cfAppVersionLogQuery.setOrderBy("publish_time DESC");
            cfAppVersionLogQuery.setPage(1);
            cfAppVersionLogQuery.setSize(1);
            List<CfAppVersionLog> lastAppVersionLogs = getListByQuery(cfAppVersionLogQuery);
            CfAppVersionLog lastCfAppVersionLog = null;
            if(lastAppVersionLogs!=null && lastAppVersionLogs.size()>0){
                lastCfAppVersionLog = lastAppVersionLogs.get(0);
            }
            cfAppVersionLogQuery.setLevel((byte)2);
            Integer forceAppVersionLogCount = countByQuery(cfAppVersionLogQuery);
            if(forceAppVersionLogCount>0){
                //强制更新
                lastCfAppVersionLog.setLevel((byte)2);
                return lastCfAppVersionLog;
            }
            cfAppVersionLogQuery.setLevel((byte)1);
            Integer recommendAppVersionLogCount = countByQuery(cfAppVersionLogQuery);
            if(recommendAppVersionLogCount>0){
                //推荐更新
                lastCfAppVersionLog.setLevel((byte)1);
                return lastCfAppVersionLog;
            }
        }
        return null;
    }

    @Override
    public CfAppVersionLog add(CfAppVersionLog cfAppVersionLog) {
        cfAppVersionLog.setId(idWorker.nextId());
        cfAppVersionLog.setPublishTime(System.currentTimeMillis());
        cfAppVersionLogMapper.insert(cfAppVersionLog);
        return cfAppVersionLog;
    }

    @Override
    public CfAppVersionLog update(CfAppVersionLog cfAppVersionLog) {
        cfAppVersionLogMapper.updateById(cfAppVersionLog);
        return cfAppVersionLog;
    }

    @Override
    public Integer delete(String id) {
        return cfAppVersionLogMapper.deleteById(id);
    }

    @Override
    public List<CfAppVersionLog> getListByQuery(CfAppVersionLogQuery cfAppVersionLogQuery) {
        return cfAppVersionLogMapper.selectList(getExampleByQuery(cfAppVersionLogQuery));
    }

    @Override
    public Integer countByQuery(CfAppVersionLogQuery cfAppVersionLogQuery) {
        cfAppVersionLogQuery.setPage(null);
        return cfAppVersionLogMapper.selectCount(getExampleByQuery(cfAppVersionLogQuery)).intValue();
    }

    @Override
    public QueryWrapper<CfAppVersionLog> getExampleByQuery(CfAppVersionLogQuery cfAppVersionLogQuery) {
        QueryWrapper<CfAppVersionLog> cfAppVersionLogExample = Wrappers.query();
        QueryWrapper<CfAppVersionLog> criteria = cfAppVersionLogExample;
        if(StringUtils.isNoneEmpty(cfAppVersionLogQuery.getPlatform())){
            criteria.eq("platform", cfAppVersionLogQuery.getPlatform());
        }
        if(StringUtils.isNoneEmpty(cfAppVersionLogQuery.getVersionNumber())){
            criteria.eq("version_number", cfAppVersionLogQuery.getVersionNumber());
        }
        if(cfAppVersionLogQuery.getLevel()!=null){
            criteria.eq("level", cfAppVersionLogQuery.getLevel());
        }
        if(cfAppVersionLogQuery.getMinLevel()!=null){
            criteria.ge("level", cfAppVersionLogQuery.getMinLevel());
        }
        if(cfAppVersionLogQuery.getMaxLevel()!=null){
            criteria.le("level", cfAppVersionLogQuery.getMaxLevel());
        }
        if(cfAppVersionLogQuery.getMinPublishTime()!=null){
            criteria.ge("publish_time", cfAppVersionLogQuery.getMinPublishTime());
        }
        if(cfAppVersionLogQuery.getMaxPublishTime()!=null){
            criteria.le("publish_time", cfAppVersionLogQuery.getMaxPublishTime());
        }
        if(StringUtils.isNoneEmpty(cfAppVersionLogQuery.getOrderBy())){
            cfAppVersionLogExample.last("order by " + cfAppVersionLogQuery.getOrderBy());
        }
        if(cfAppVersionLogQuery.getPage()!=null && cfAppVersionLogQuery.getSize()!=null){
            PageHelper.startPage(cfAppVersionLogQuery.getPage(), cfAppVersionLogQuery.getSize());
        }
        return cfAppVersionLogExample;
    }
}

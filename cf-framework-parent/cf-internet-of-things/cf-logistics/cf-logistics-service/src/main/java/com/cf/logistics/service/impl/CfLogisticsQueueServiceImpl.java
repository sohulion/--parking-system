package com.cf.logistics.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.framework.domain.response.CommonCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.framework.utils.IdWorker;
import com.cf.logistics.domain.CfLogisticsQueue;
import com.cf.logistics.domain.request.CfLogisticsQueueQuery;
import com.cf.logistics.service.CfLogisticsQueueService;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfLogisticsQueueServiceImpl implements CfLogisticsQueueService {

    @Autowired
    private com.cf.logistics.dao.mapper.CfLogisticsQueueMapper CfLogisticsQueueMapper;
    @Autowired
    private IdWorker idWorker;

    @Override
    public CfLogisticsQueue add(CfLogisticsQueue cfLogisticsQueue) {
        if(cfLogisticsQueue.getId()==null){
            cfLogisticsQueue.setId(idWorker.nextLongId());
        }
        CfLogisticsQueueMapper.insert(cfLogisticsQueue);
        return cfLogisticsQueue;
    }

    @Override
    public CfLogisticsQueue update(CfLogisticsQueue cfLogisticsQueue) {
        CfLogisticsQueueMapper.updateById(cfLogisticsQueue);
        return cfLogisticsQueue;
    }

    @Override
    public int updateByQuery(CfLogisticsQueue CfLogisticsQueue, CfLogisticsQueueQuery cfLogisticsQueueQuery) {
        return CfLogisticsQueueMapper.update(CfLogisticsQueue,getExampleByQuery(cfLogisticsQueueQuery));
    }

    @Override
    public int delete(Long id) {
        return CfLogisticsQueueMapper.deleteById(id);
    }

    @Override
    public CfLogisticsQueue findById(Long id) {
        return CfLogisticsQueueMapper.selectById(id);
    }

    @Override
    public CfLogisticsQueue findById(Long id, boolean expectEmpty) {
        CfLogisticsQueue cfLogisticsQueue = findById(id);
        if(expectEmpty && cfLogisticsQueue!=null){
            ExceptionCast.cast(CommonCode.DUPLICATE_DATA);
        }
        if(!expectEmpty && cfLogisticsQueue==null){
            ExceptionCast.cast(CommonCode.NO_MORE_DATAS);
        }
        return cfLogisticsQueue;
    }

    @Override
    public List<CfLogisticsQueue> getListByQuery(CfLogisticsQueueQuery cfLogisticsQueueQuery) {
        return CfLogisticsQueueMapper.selectList(getExampleByQuery(cfLogisticsQueueQuery));
    }

    @Override
    public Integer countByQuery(CfLogisticsQueueQuery cfLogisticsQueueQuery) {
        cfLogisticsQueueQuery.setPage(null);
        cfLogisticsQueueQuery.setOrderBy(null);
        return CfLogisticsQueueMapper.selectCount(getExampleByQuery(cfLogisticsQueueQuery)).intValue();
    }

    @Override
    public QueryWrapper<CfLogisticsQueue> getExampleByQuery(CfLogisticsQueueQuery cfLogisticsQueueQuery) {
        QueryWrapper<CfLogisticsQueue> cfLogisticsQueueExample = Wrappers.query();
        QueryWrapper<CfLogisticsQueue> criteria = cfLogisticsQueueExample;

        if(cfLogisticsQueueQuery.getLogisticsStorehouseId()!=null){
            criteria.eq("logistics_storehouse_id", cfLogisticsQueueQuery.getLogisticsStorehouseId());
        }
        if(cfLogisticsQueueQuery.getLogisticsStorehouseIds()!=null && cfLogisticsQueueQuery.getLogisticsStorehouseIds().size()>0){
            criteria.in("logistics_storehouse_id", cfLogisticsQueueQuery.getLogisticsStorehouseIds());
        }
        if(cfLogisticsQueueQuery.getLogisticsPlatformId()!=null){
            criteria.eq("logistics_platform_id", cfLogisticsQueueQuery.getLogisticsPlatformId());
        }

        if(StringUtils.isNotEmpty(cfLogisticsQueueQuery.getOrderBy())){
            cfLogisticsQueueExample.last("order by " + cfLogisticsQueueQuery.getOrderBy());
        }
        if(cfLogisticsQueueQuery.getPage()!=null && cfLogisticsQueueQuery.getSize()!=null){
            PageHelper.startPage(cfLogisticsQueueQuery.getPage(), cfLogisticsQueueQuery.getSize());
        }
        return cfLogisticsQueueExample;
    }
}

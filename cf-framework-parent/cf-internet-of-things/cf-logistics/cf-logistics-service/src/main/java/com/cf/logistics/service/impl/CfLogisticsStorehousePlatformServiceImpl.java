package com.cf.logistics.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.framework.domain.response.CommonCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.framework.utils.IdWorker;
import com.cf.logistics.domain.CfLogisticsStorehousePlatform;
import com.cf.logistics.domain.request.CfLogisticsStorehousePlatformQuery;
import com.cf.logistics.service.CfLogisticsStorehousePlatformService;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import com.cf.logistics.dao.mapper.CfLogisticsStorehousePlatformMapper;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfLogisticsStorehousePlatformServiceImpl implements CfLogisticsStorehousePlatformService {

    @Autowired
    private CfLogisticsStorehousePlatformMapper cfLogisticsStorehousePlatformMapper;
    @Autowired
    private IdWorker idWorker;

    @Override
    public CfLogisticsStorehousePlatform add(CfLogisticsStorehousePlatform cfLogisticsStorehousePlatform) {
        if(cfLogisticsStorehousePlatform.getId()==null){
            cfLogisticsStorehousePlatform.setId(idWorker.nextLongId());
        }
        cfLogisticsStorehousePlatformMapper.insert(cfLogisticsStorehousePlatform);
        return cfLogisticsStorehousePlatform;
    }

    @Override
    public CfLogisticsStorehousePlatform update(CfLogisticsStorehousePlatform cfLogisticsStorehousePlatform) {
        if(cfLogisticsStorehousePlatform.getUsedQueueCapacity()!=null && cfLogisticsStorehousePlatform.getQueueCapacity()!=null && cfLogisticsStorehousePlatform.getUsedQueueCapacity()>=cfLogisticsStorehousePlatform.getQueueCapacity()){
            //如果已经使用容量超额了，设置状态为爆满
            cfLogisticsStorehousePlatform.setPlatformStatus((byte)2);
        }
        cfLogisticsStorehousePlatformMapper.updateById(cfLogisticsStorehousePlatform);
        return cfLogisticsStorehousePlatform;
    }

    @Override
    public int updateByQuery(CfLogisticsStorehousePlatform CfLogisticsStorehousePlatform, CfLogisticsStorehousePlatformQuery cfLogisticsStorehousePlatformQuery) {
        return cfLogisticsStorehousePlatformMapper.update(CfLogisticsStorehousePlatform,getExampleByQuery(cfLogisticsStorehousePlatformQuery));
    }

    @Override
    public int delete(Long id) {
        return cfLogisticsStorehousePlatformMapper.deleteById(id);
    }

    @Override
    public CfLogisticsStorehousePlatform findById(Long id) {
        return cfLogisticsStorehousePlatformMapper.selectById(id);
    }

    @Override
    public CfLogisticsStorehousePlatform findById(Long id, boolean expectEmpty) {
        CfLogisticsStorehousePlatform cfLogisticsStorehousePlatform = findById(id);
        if(expectEmpty && cfLogisticsStorehousePlatform!=null){
            ExceptionCast.cast(CommonCode.DUPLICATE_DATA);
        }
        if(!expectEmpty && cfLogisticsStorehousePlatform==null){
            ExceptionCast.cast(CommonCode.NO_MORE_DATAS);
        }
        return cfLogisticsStorehousePlatform;
    }

    @Override
    public List<CfLogisticsStorehousePlatform> getListByQuery(CfLogisticsStorehousePlatformQuery cfLogisticsStorehousePlatformQuery) {
        return cfLogisticsStorehousePlatformMapper.selectList(getExampleByQuery(cfLogisticsStorehousePlatformQuery));
    }

    @Override
    public Integer countByQuery(CfLogisticsStorehousePlatformQuery cfLogisticsStorehousePlatformQuery) {
        cfLogisticsStorehousePlatformQuery.setPage(null);
        cfLogisticsStorehousePlatformQuery.setOrderBy(null);
        return cfLogisticsStorehousePlatformMapper.selectCount(getExampleByQuery(cfLogisticsStorehousePlatformQuery)).intValue();
    }

    @Override
    public QueryWrapper<CfLogisticsStorehousePlatform> getExampleByQuery(CfLogisticsStorehousePlatformQuery cfLogisticsStorehousePlatformQuery) {
        QueryWrapper<CfLogisticsStorehousePlatform> cfLogisticsStorehousePlatformExample = Wrappers.query();
        QueryWrapper<CfLogisticsStorehousePlatform> criteria = cfLogisticsStorehousePlatformExample;

        if(cfLogisticsStorehousePlatformQuery.getIds()!=null && cfLogisticsStorehousePlatformQuery.getIds().size()>0){
            criteria.in("id", cfLogisticsStorehousePlatformQuery.getIds());
        }
        if(cfLogisticsStorehousePlatformQuery.getStorehouseId()!=null){
            criteria.eq("storehouse_id", cfLogisticsStorehousePlatformQuery.getStorehouseId());
        }
        if(cfLogisticsStorehousePlatformQuery.getHandleUid()!=null){
            criteria.eq("handle_uid", cfLogisticsStorehousePlatformQuery.getHandleUid());
        }

        if(StringUtils.isNotEmpty(cfLogisticsStorehousePlatformQuery.getOrderBy())){
            cfLogisticsStorehousePlatformExample.last("order by " + cfLogisticsStorehousePlatformQuery.getOrderBy());
        }
        if(cfLogisticsStorehousePlatformQuery.getPage()!=null && cfLogisticsStorehousePlatformQuery.getSize()!=null){
            PageHelper.startPage(cfLogisticsStorehousePlatformQuery.getPage(), cfLogisticsStorehousePlatformQuery.getSize());
        }
        return cfLogisticsStorehousePlatformExample;
    }
    
}

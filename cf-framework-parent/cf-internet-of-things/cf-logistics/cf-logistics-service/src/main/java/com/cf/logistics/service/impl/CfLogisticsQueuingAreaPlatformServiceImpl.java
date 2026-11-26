package com.cf.logistics.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.framework.domain.response.CommonCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.framework.utils.IdWorker;
import com.cf.logistics.dao.mapper.CfLogisticsQueuingAreaPlatformMapper;
import com.cf.logistics.domain.CfLogisticsQueuingAreaPlatform;
import com.cf.logistics.domain.request.CfLogisticsQueuingAreaPlatformQuery;
import com.cf.logistics.service.CfLogisticsQueuingAreaPlatformService;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfLogisticsQueuingAreaPlatformServiceImpl implements CfLogisticsQueuingAreaPlatformService {

    @Autowired
    private CfLogisticsQueuingAreaPlatformMapper cfLogisticsQueuingAreaPlatformMapper;
    @Autowired
    private IdWorker idWorker;

    @Override
    public CfLogisticsQueuingAreaPlatform add(CfLogisticsQueuingAreaPlatform cfLogisticsQueuingAreaPlatform) {
        cfLogisticsQueuingAreaPlatform.setId(idWorker.nextLongId());
        cfLogisticsQueuingAreaPlatformMapper.insert(cfLogisticsQueuingAreaPlatform);
        return cfLogisticsQueuingAreaPlatform;
    }

    @Override
    public CfLogisticsQueuingAreaPlatform update(CfLogisticsQueuingAreaPlatform cfLogisticsQueuingAreaPlatform) {
        cfLogisticsQueuingAreaPlatformMapper.updateById(cfLogisticsQueuingAreaPlatform);
        return cfLogisticsQueuingAreaPlatform;
    }

    @Override
    public Integer delete(Long id) {
        return cfLogisticsQueuingAreaPlatformMapper.deleteById(id);
    }

    @Override
    public CfLogisticsQueuingAreaPlatform findById(Long id) {
        return cfLogisticsQueuingAreaPlatformMapper.selectById(id);
    }

    @Override
    public CfLogisticsQueuingAreaPlatform findById(Long id, boolean expectEmpty) {
        CfLogisticsQueuingAreaPlatform cfLogisticsQueuingAreaPlatform = findById(id);
        if(expectEmpty && cfLogisticsQueuingAreaPlatform!=null){
            ExceptionCast.cast(CommonCode.DUPLICATE_DATA);
        }
        if(!expectEmpty && cfLogisticsQueuingAreaPlatform==null){
            ExceptionCast.cast(CommonCode.NO_MORE_DATAS);
        }
        return cfLogisticsQueuingAreaPlatform;
    }

    @Override
    public QueryWrapper<CfLogisticsQueuingAreaPlatform> getExampleByQuery(CfLogisticsQueuingAreaPlatformQuery cfLogisticsQueuingAreaPlatformQuery) {
        QueryWrapper<CfLogisticsQueuingAreaPlatform> cfLogisticsQueuingAreaPlatformExample = Wrappers.query();
        QueryWrapper<CfLogisticsQueuingAreaPlatform> criteria = cfLogisticsQueuingAreaPlatformExample;

        if(cfLogisticsQueuingAreaPlatformQuery.getLogisticsStorehousePlatformIds()!=null && cfLogisticsQueuingAreaPlatformQuery.getLogisticsStorehousePlatformIds().size()>0){
            criteria.in("logistics_storehouse_platform_id", cfLogisticsQueuingAreaPlatformQuery.getLogisticsStorehousePlatformIds());
        }
        if(StringUtils.isNotEmpty(cfLogisticsQueuingAreaPlatformQuery.getOrderBy())){
            cfLogisticsQueuingAreaPlatformExample.last("order by " + cfLogisticsQueuingAreaPlatformQuery.getOrderBy());
        }
        if(cfLogisticsQueuingAreaPlatformQuery.getPage()!=null && cfLogisticsQueuingAreaPlatformQuery.getSize()!=null){
            PageHelper.startPage(cfLogisticsQueuingAreaPlatformQuery.getPage(), cfLogisticsQueuingAreaPlatformQuery.getSize());
        }
        return cfLogisticsQueuingAreaPlatformExample;
    }

    @Override
    public List<CfLogisticsQueuingAreaPlatform> getListByQuery(CfLogisticsQueuingAreaPlatformQuery cfLogisticsQueuingAreaPlatformQuery) {
        return cfLogisticsQueuingAreaPlatformMapper.selectList(getExampleByQuery(cfLogisticsQueuingAreaPlatformQuery));
    }

    @Override
    public Integer countByQuery(CfLogisticsQueuingAreaPlatformQuery cfLogisticsQueuingAreaPlatformQuery) {
        cfLogisticsQueuingAreaPlatformQuery.setPage(null);
        cfLogisticsQueuingAreaPlatformQuery.setOrderBy(null);
        return cfLogisticsQueuingAreaPlatformMapper.selectCount(getExampleByQuery(cfLogisticsQueuingAreaPlatformQuery)).intValue();
    }

    @Override
    public List<CfLogisticsQueuingAreaPlatform> selectByQuery(CfLogisticsQueuingAreaPlatformQuery cfLogisticsQueuingAreaPlatformQuery) {
        return cfLogisticsQueuingAreaPlatformMapper.selectByQuery(cfLogisticsQueuingAreaPlatformQuery);
    }
}

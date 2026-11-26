package com.cf.pay.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.framework.utils.IdWorker;
import com.cf.pay.dao.mapper.CfHistoryOrderMapper;
import com.cf.pay.domain.CfHistoryOrder;
import com.cf.pay.domain.request.CfHistoryOrderQuery;
import com.cf.pay.service.CfHistoryOrderService;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfHistoryOrderServiceImpl implements CfHistoryOrderService {

    @Autowired
    private CfHistoryOrderMapper cfHistoryOrderMapper;
    @Autowired
    private IdWorker idWorker;

    @Override
    public CfHistoryOrder add(CfHistoryOrder cfHistoryOrder) {
        cfHistoryOrder.setId(idWorker.nextId());
        cfHistoryOrderMapper.insert(cfHistoryOrder);
        return cfHistoryOrder;
    }

    @Override
    public QueryWrapper<CfHistoryOrder> getExampleByQuery(CfHistoryOrderQuery cfHistoryOrderQuery) {
        QueryWrapper<CfHistoryOrder> cfHistoryOrderExample = Wrappers.query();
        QueryWrapper<CfHistoryOrder> criteria = cfHistoryOrderExample;
        if(cfHistoryOrderQuery.getShopId()!=null){
            criteria.eq("shop_id", cfHistoryOrderQuery.getShopId());
        }
        if(cfHistoryOrderQuery.getOrderTime()!=null){
            criteria.eq("order_time", cfHistoryOrderQuery.getOrderTime());
        }
        if(StringUtils.isNotEmpty(cfHistoryOrderQuery.getOrderBy())){
            cfHistoryOrderExample.last("order by " + cfHistoryOrderQuery.getOrderBy());
        }

        if(cfHistoryOrderQuery.getPage()!=null && cfHistoryOrderQuery.getSize()!=null){
            PageHelper.startPage(cfHistoryOrderQuery.getPage(), cfHistoryOrderQuery.getSize());
        }

        return cfHistoryOrderExample;
    }

    @Override
    public List<CfHistoryOrder> getListByQuery(CfHistoryOrderQuery cfHistoryOrderQuery) {
        return cfHistoryOrderMapper.selectList(getExampleByQuery(cfHistoryOrderQuery));
    }

    @Override
    public Integer countByQuery(CfHistoryOrderQuery cfHistoryOrderQuery) {
        cfHistoryOrderQuery.setPage(null);
        return cfHistoryOrderMapper.selectCount(getExampleByQuery(cfHistoryOrderQuery)).intValue();
    }
}

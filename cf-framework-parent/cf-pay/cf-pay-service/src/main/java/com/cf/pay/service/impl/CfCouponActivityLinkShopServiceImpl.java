package com.cf.pay.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.framework.utils.IdWorker;
import com.cf.pay.dao.mapper.CfCouponActivityLinkShopMapper;
import com.cf.pay.domain.CfCouponActivityLinkShop;
import com.cf.pay.domain.request.CfCouponActivityLinkShopQuery;
import com.cf.pay.service.CfCouponActivityLinkShopService;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfCouponActivityLinkShopServiceImpl implements CfCouponActivityLinkShopService {

    @Autowired
    private CfCouponActivityLinkShopMapper cfCouponActivityLinkShopMapper;
    @Autowired
    private IdWorker idWorker;

    @Override
    public CfCouponActivityLinkShop add(CfCouponActivityLinkShop cfCouponActivityLinkShop) {
        cfCouponActivityLinkShop.setId(idWorker.nextId());
        cfCouponActivityLinkShopMapper.insert(cfCouponActivityLinkShop);
        return cfCouponActivityLinkShop;
    }

    @Override
    public CfCouponActivityLinkShop update(CfCouponActivityLinkShop cfCouponActivityLinkShop) {
        cfCouponActivityLinkShopMapper.updateById(cfCouponActivityLinkShop);
        return cfCouponActivityLinkShop;
    }

    @Override
    public Integer delete(String id) {
        return cfCouponActivityLinkShopMapper.deleteById(id);
    }

    @Override
    public QueryWrapper<CfCouponActivityLinkShop> getExampleByQuery(CfCouponActivityLinkShopQuery cfCouponActivityLinkShopQuery) {
        QueryWrapper<CfCouponActivityLinkShop> cfCouponActivityLinkShopExample = Wrappers.query();
        QueryWrapper<CfCouponActivityLinkShop> criteria = cfCouponActivityLinkShopExample;
        if(StringUtils.isNotEmpty(cfCouponActivityLinkShopQuery.getCouponActivityId())){
            criteria.eq("coupon_activity_id", cfCouponActivityLinkShopQuery.getCouponActivityId());
        }
        if(StringUtils.isNotEmpty(cfCouponActivityLinkShopQuery.getShopId())){
            criteria.eq("shop_id", cfCouponActivityLinkShopQuery.getShopId());
        }
        if(StringUtils.isNotEmpty(cfCouponActivityLinkShopQuery.getScene())){
            criteria.eq("scene", cfCouponActivityLinkShopQuery.getScene());
        }
        if(cfCouponActivityLinkShopQuery.getRequireUsing()!=null){
            criteria.eq("require_using", cfCouponActivityLinkShopQuery.getRequireUsing());
        }
        if(cfCouponActivityLinkShopQuery.getPage()!=null && cfCouponActivityLinkShopQuery.getSize()!=null){
            PageHelper.startPage(cfCouponActivityLinkShopQuery.getPage(), cfCouponActivityLinkShopQuery.getSize());
        }
        return cfCouponActivityLinkShopExample;
    }

    @Override
    public List<CfCouponActivityLinkShop> getListByQuery(CfCouponActivityLinkShopQuery cfCouponActivityLinkShopQuery) {
        return cfCouponActivityLinkShopMapper.selectList(getExampleByQuery(cfCouponActivityLinkShopQuery));
    }

    @Override
    public Integer countByQuery(CfCouponActivityLinkShopQuery cfCouponActivityLinkShopQuery) {
        cfCouponActivityLinkShopQuery.setPage(null);
        return cfCouponActivityLinkShopMapper.selectCount(getExampleByQuery(cfCouponActivityLinkShopQuery)).intValue();
    }

    @Override
    public List<CfCouponActivityLinkShop> selectByQuery(CfCouponActivityLinkShopQuery cfCouponActivityLinkShopQuery) {
        return cfCouponActivityLinkShopMapper.selectByQuery(cfCouponActivityLinkShopQuery);
    }
}

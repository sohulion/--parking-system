package com.cf.pay.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.framework.domain.pay.CouponCode;
import com.cf.framework.domain.response.CommonCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.framework.utils.IdWorker;
import com.cf.pay.dao.mapper.CfCouponActivityCouponTypeMapper;
import com.cf.pay.domain.CfCouponActivityCouponType;
import com.cf.pay.domain.request.CfCouponActivityCouponTypeQuery;
import com.cf.pay.service.CfCouponActivityCouponTypeService;
import com.cf.pay.service.CfCouponActivityService;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfCouponActivityCouponTypeServiceImpl implements CfCouponActivityCouponTypeService {

    @Autowired
    private CfCouponActivityCouponTypeMapper cfCouponActivityCouponTypeMapper;
    @Autowired
    private CfCouponActivityService cfCouponActivityService;
    @Autowired
    private IdWorker idWorker;

    @Override
    public CfCouponActivityCouponType add(CfCouponActivityCouponType cfCouponActivityCouponType) {
        cfCouponActivityCouponType.setId(idWorker.nextId());
        cfCouponActivityCouponTypeMapper.insert(cfCouponActivityCouponType);
        return cfCouponActivityCouponType;
    }

    @Override
    public CfCouponActivityCouponType shopkeeperAddCouponType(String shopkeeperId, CfCouponActivityCouponType cfCouponActivityCouponType) {
        if(cfCouponActivityCouponType.getCouponType()!=(byte)2){
            ExceptionCast.cast(CommonCode.UNAUTHORISE,"该功能您只能操作金额券");
        }
        cfCouponActivityService.checkActivityAscription(shopkeeperId, cfCouponActivityCouponType.getCouponActivityId());
        return add(cfCouponActivityCouponType);
    }

    @Override
    public CfCouponActivityCouponType update(CfCouponActivityCouponType cfCouponActivityCouponType) {
        cfCouponActivityCouponTypeMapper.updateById(cfCouponActivityCouponType);
        return cfCouponActivityCouponType;
    }

    @Override
    public CfCouponActivityCouponType findById(String id) {
        return cfCouponActivityCouponTypeMapper.selectById(id);
    }

    @Override
    public CfCouponActivityCouponType findById(String id, boolean expectEmpty) {
        CfCouponActivityCouponType couponActivityCouponType = findById(id);
        if(expectEmpty && couponActivityCouponType!=null){
            ExceptionCast.cast(CouponCode.COUPON_TYPE_EXIST_EXISTED);
        }
        if(!expectEmpty && couponActivityCouponType==null){
            ExceptionCast.cast(CouponCode.COUPON_TYPE_NOT_EXIST);
        }
        return couponActivityCouponType;
    }

    @Override
    public CfCouponActivityCouponType shopkeeperUpdateCouponType(String shopkeeperId, CfCouponActivityCouponType cfCouponActivityCouponType) {
        if(cfCouponActivityCouponType.getCouponType()!=(byte)2){
            ExceptionCast.cast(CommonCode.UNAUTHORISE,"该功能您只能操作金额券");
        }
        cfCouponActivityService.checkActivityAscription(shopkeeperId, cfCouponActivityCouponType.getCouponActivityId());
        return update(cfCouponActivityCouponType);
    }

    @Override
    public Integer delete(String id) {
        return cfCouponActivityCouponTypeMapper.deleteById(id);
    }

    @Override
    public Integer shopkeeperDelete(String shopkeeperId, String id) {
        CfCouponActivityCouponType cfCouponActivityCouponType = cfCouponActivityCouponTypeMapper.selectById(id);
        if(cfCouponActivityCouponType==null || cfCouponActivityCouponType.getId()==null){
            ExceptionCast.cast(CommonCode.NO_MORE_DATAS);
        }
        cfCouponActivityService.checkActivityAscription(shopkeeperId, cfCouponActivityCouponType.getCouponActivityId());
        return delete(id);
    }

    @Override
    public QueryWrapper<CfCouponActivityCouponType> getExampleByQuery(CfCouponActivityCouponTypeQuery cfCouponActivityCouponTypeQuery) {
        QueryWrapper<CfCouponActivityCouponType> cfCouponActivityCouponTypeExample = Wrappers.query();
        QueryWrapper<CfCouponActivityCouponType> criteria = cfCouponActivityCouponTypeExample;
        if(StringUtils.isNotEmpty(cfCouponActivityCouponTypeQuery.getCouponActivityId())){
            criteria.eq("coupon_activity_id", cfCouponActivityCouponTypeQuery.getCouponActivityId());
        }
        if(cfCouponActivityCouponTypeQuery.getCouponType()!=null){
            criteria.eq("coupon_type", cfCouponActivityCouponTypeQuery.getCouponType());
        }
        if(StringUtils.isNotEmpty(cfCouponActivityCouponTypeQuery.getOrderBy())){
            cfCouponActivityCouponTypeExample.last("order by " + cfCouponActivityCouponTypeQuery.getOrderBy());
        }
        return cfCouponActivityCouponTypeExample;
    }

    @Override
    public List<CfCouponActivityCouponType> getListByQuery(CfCouponActivityCouponTypeQuery cfCouponActivityCouponTypeQuery) {
        return cfCouponActivityCouponTypeMapper.selectList(getExampleByQuery(cfCouponActivityCouponTypeQuery));
    }

    @Override
    public Integer countByQuery(CfCouponActivityCouponTypeQuery cfCouponActivityCouponTypeQuery) {
        return cfCouponActivityCouponTypeMapper.selectCount(getExampleByQuery(cfCouponActivityCouponTypeQuery)).intValue();
    }
}

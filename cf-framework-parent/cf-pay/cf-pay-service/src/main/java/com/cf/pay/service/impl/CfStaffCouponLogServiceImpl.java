package com.cf.pay.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.framework.utils.IdWorker;
import com.cf.pay.dao.mapper.CfStaffCouponLogMapper;
import com.cf.pay.domain.CfStaffCouponLog;
import com.cf.pay.domain.request.CfStaffCouponLogQuery;
import com.cf.pay.service.CfStaffCouponLogService;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfStaffCouponLogServiceImpl implements CfStaffCouponLogService {

    @Autowired
    private CfStaffCouponLogMapper cfStaffCouponLogMapper;
    @Autowired
    private IdWorker idWorker;


    @Override
    public CfStaffCouponLog add(CfStaffCouponLog cfStaffCouponLog) {
        cfStaffCouponLog.setId(idWorker.nextId());
        cfStaffCouponLog.setCreateTime(System.currentTimeMillis());
        cfStaffCouponLogMapper.insert(cfStaffCouponLog);
        return cfStaffCouponLog;
    }

    @Override
    public CfStaffCouponLog update(CfStaffCouponLog cfStaffCouponLog) {
        cfStaffCouponLogMapper.updateById(cfStaffCouponLog);
        return cfStaffCouponLog;
    }

    @Override
    public Integer delete(String id) {
        return cfStaffCouponLogMapper.deleteById(id);
    }

    @Override
    public QueryWrapper<CfStaffCouponLog> getExampleByQuery(CfStaffCouponLogQuery cfStaffCouponLogQuery) {
        QueryWrapper<CfStaffCouponLog> cfStaffCouponLogExample = Wrappers.query();
        QueryWrapper<CfStaffCouponLog> criteria = cfStaffCouponLogExample;
        if(StringUtils.isNotEmpty(cfStaffCouponLogQuery.getCouponId())){
            criteria.eq("coupon_id", cfStaffCouponLogQuery.getCouponId());
        }
        if(StringUtils.isNotEmpty(cfStaffCouponLogQuery.getCouponActivityId())){
            criteria.eq("coupon_activity_id", cfStaffCouponLogQuery.getCouponActivityId());
        }
        if(StringUtils.isNotEmpty(cfStaffCouponLogQuery.getStaffId())){
            criteria.eq("staff_id", cfStaffCouponLogQuery.getStaffId());
        }
        if(StringUtils.isNotEmpty(cfStaffCouponLogQuery.getToUid())){
            criteria.eq("to_uid", cfStaffCouponLogQuery.getToUid());
        }
        if(StringUtils.isNotEmpty(cfStaffCouponLogQuery.getRecipientBody())){
            criteria.eq("recipient_body", cfStaffCouponLogQuery.getRecipientBody());
        }
        if(cfStaffCouponLogQuery.getCouponType()!=null){
            criteria.eq("coupon_type", cfStaffCouponLogQuery.getCouponType());
        }
        if(cfStaffCouponLogQuery.getMinCreateTime()!=null){
            criteria.ge("create_time", cfStaffCouponLogQuery.getMinCreateTime());
        }
        if(cfStaffCouponLogQuery.getMaxCreateTime()!=null){
            criteria.le("create_time", cfStaffCouponLogQuery.getMaxCreateTime());
        }
        if(StringUtils.isNotEmpty(cfStaffCouponLogQuery.getOrderBy())){
            cfStaffCouponLogExample.last("order by " + cfStaffCouponLogQuery.getOrderBy());
        }

        if(cfStaffCouponLogQuery.getPage()!=null && cfStaffCouponLogQuery.getSize()!=null){
            PageHelper.startPage(cfStaffCouponLogQuery.getPage(), cfStaffCouponLogQuery.getSize());
        }
        return cfStaffCouponLogExample;
    }

    @Override
    public List<CfStaffCouponLog> getListByQuery(CfStaffCouponLogQuery cfStaffCouponLogQuery) {
        return cfStaffCouponLogMapper.selectList(getExampleByQuery(cfStaffCouponLogQuery));
    }

    @Override
    public Integer countByQuery(CfStaffCouponLogQuery cfStaffCouponLogQuery) {
        cfStaffCouponLogQuery.setPage(null);
        return cfStaffCouponLogMapper.selectCount(getExampleByQuery(cfStaffCouponLogQuery)).intValue();
    }

    @Override
    public List<CfStaffCouponLog> selectByQuery(CfStaffCouponLogQuery cfStaffCouponLogQuery) {
        return cfStaffCouponLogMapper.selectByQuery(cfStaffCouponLogQuery);
    }

    @Override
    public BigDecimal countDenominationByQuery(CfStaffCouponLogQuery cfStaffCouponLogQuery) {
        return cfStaffCouponLogMapper.countDenominationByQuery(cfStaffCouponLogQuery);
    }
}

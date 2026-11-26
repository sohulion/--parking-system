package com.cf.pay.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.framework.domain.pay.PayCode;
import com.cf.framework.domain.response.CommonCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.framework.utils.DbUtils;
import com.cf.framework.utils.IdWorker;
import com.cf.pay.dao.mapper.CfPaymentAgencyMapper;
import com.cf.pay.domain.CfPaymentAgency;
import com.cf.pay.domain.request.CfPaymentAgencyQuery;
import com.cf.pay.domain.request.CfUserPaymentAgencyQuery;
import com.cf.pay.service.CfPaymentAgencyService;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/**
 * 支付结构管理服务
 *
 * @ClassName CfPaymentAgencyServiceImpl
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfPaymentAgencyServiceImpl implements CfPaymentAgencyService {

    @Autowired
    private CfPaymentAgencyMapper cfPaymentAgencyMapper;
    @Autowired
    private IdWorker idWorker;

    @Override
    public List<CfPaymentAgency> findByShortName(String shortName) {
        QueryWrapper<CfPaymentAgency> cfPaymentAgencyExample = Wrappers.query();
        QueryWrapper<CfPaymentAgency> criteria = cfPaymentAgencyExample;
        criteria.eq("short_name", shortName);
        return cfPaymentAgencyMapper.selectList(cfPaymentAgencyExample);
    }

    @Override
    public CfPaymentAgency findByShortName(String shortName, Boolean expectEmpty) {
        List<CfPaymentAgency> cfPaymentAgencies = findByShortName(shortName);
        if(expectEmpty && cfPaymentAgencies!=null && cfPaymentAgencies.size()>0){
            ExceptionCast.cast(CommonCode.DUPLICATE_DATA);
        }else if(!expectEmpty && (cfPaymentAgencies==null || cfPaymentAgencies.size()==0)){
            ExceptionCast.cast(PayCode.PAYMENT_INSTITUTION_DOES_NOT_EXIST);
        }
        return cfPaymentAgencies.get(0);
    }

    @Override
    public List<CfPaymentAgency> getPaymentAgencyListByCarParkId(String carParkId, String useScenes) {
        return cfPaymentAgencyMapper.getPaymentAgencyListByCarParkId(carParkId, useScenes);
    }

    @Override
    public QueryWrapper<CfPaymentAgency> getExampleByQuery(CfPaymentAgencyQuery cfPaymentAgencyQuery) {
        QueryWrapper<CfPaymentAgency> cfPaymentAgencyExample = Wrappers.query();
        QueryWrapper<CfPaymentAgency> criteria = cfPaymentAgencyExample;
        if(StringUtils.isNotEmpty(cfPaymentAgencyQuery.getName())){
            criteria.like("name", cfPaymentAgencyQuery.getName());
        }
        if(StringUtils.isNotEmpty(cfPaymentAgencyQuery.getShortName())){
            criteria.eq("short_name", cfPaymentAgencyQuery.getShortName());
        }
        if(StringUtils.isNotEmpty(cfPaymentAgencyQuery.getScoreType())){
            criteria.eq("score_type", cfPaymentAgencyQuery.getScoreType());
        }
        if(StringUtils.isNotEmpty(cfPaymentAgencyQuery.getOrderBy())){
            cfPaymentAgencyExample.last("order by " + cfPaymentAgencyQuery.getOrderBy());
        }
        if(cfPaymentAgencyQuery.getPage()!=null && cfPaymentAgencyQuery.getSize()!=null){
            PageHelper.startPage(cfPaymentAgencyQuery.getPage(), cfPaymentAgencyQuery.getSize());
        }
        return cfPaymentAgencyExample;
    }

    @Override
    public List<CfPaymentAgency> getListByQuery(CfPaymentAgencyQuery cfPaymentAgencyQuery) {
        return cfPaymentAgencyMapper.selectList(getExampleByQuery(cfPaymentAgencyQuery));
    }

    @Override
    public CfPaymentAgency add(CfPaymentAgency cfPaymentAgency) {
        cfPaymentAgency.setId(idWorker.nextId());
        cfPaymentAgencyMapper.insert(cfPaymentAgency);
        return cfPaymentAgency;
    }

    @Override
    public CfPaymentAgency update(CfPaymentAgency cfPaymentAgency) {
        cfPaymentAgencyMapper.updateById(cfPaymentAgency);
        return cfPaymentAgency;
    }

    @Override
    public Integer delete(String id) {
        return cfPaymentAgencyMapper.deleteById(id);
    }

    @Override
    public List<CfPaymentAgency> selectListByCondition(Map<String, Map<String, Object>> conditions, Map<String, String> allowFiledsMap, List<String> allowFileds) {
        String sql = "SELECT pmt.* FROM cf_payment_agency pmt";
        sql = DbUtils.makeQuery(conditions, allowFiledsMap, allowFileds, sql, false);
        return cfPaymentAgencyMapper.selectListByCondition(sql);
    }

    @Override
    public Integer selectListByConditionCounts(Map<String, Map<String, Object>> conditions, Map<String, String> allowFiledsMap, List<String> allowFileds) {
        String sql = "SELECT count(*) FROM cf_payment_agency pmt";
        conditions.remove("group");
        sql = DbUtils.makeQuery(conditions, allowFiledsMap, allowFileds, sql, false);
        return cfPaymentAgencyMapper.selectListByConditionCounts(sql);
    }
}

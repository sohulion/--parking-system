package com.cf.carpark.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.carpark.dao.mapper.CfCarParkCarTypeMapper;
import com.cf.carpark.domain.CfCarParkCarType;
import com.cf.carpark.domain.request.CfCarParkCarTypeQuery;
import com.cf.carpark.service.CfCarParkCarTypeService;
import com.cf.framework.domain.response.CommonCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.framework.utils.IdWorker;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 停车场车牌类型(套餐类型)
 *
 * @ClassName CfCarParkCarTypeServiceImpl
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfCarParkCarTypeServiceImpl implements CfCarParkCarTypeService {

    @Autowired
    private CfCarParkCarTypeMapper cfCarParkCarTypeMapper;
    @Autowired
    private IdWorker idWorker;

    @Override
    public List<CfCarParkCarType> getAllList() {
        QueryWrapper<CfCarParkCarType> cfCarParkCarTypeExample = Wrappers.query();
        cfCarParkCarTypeExample.orderByAsc("sort_index");
        return cfCarParkCarTypeMapper.selectList(cfCarParkCarTypeExample);
    }

    @Override
    public CfCarParkCarType add(CfCarParkCarType cfCarParkCarType) {
        cfCarParkCarType.setId(idWorker.nextId());
        cfCarParkCarTypeMapper.insert(cfCarParkCarType);
        return cfCarParkCarType;
    }

    @Override
    public CfCarParkCarType update(CfCarParkCarType cfCarParkCarType) {
        cfCarParkCarTypeMapper.updateById(cfCarParkCarType);
        return cfCarParkCarType;
    }

    @Override
    public Integer delete(String id) {
        return cfCarParkCarTypeMapper.deleteById(id);
    }

    @Override
    public CfCarParkCarType findById(String id) {
        return cfCarParkCarTypeMapper.selectById(id);
    }

    @Override
    public CfCarParkCarType findById(String id, boolean expectEmpty) {
        CfCarParkCarType cfCarParkCarType = findById(id);
        if(expectEmpty && cfCarParkCarType!=null){
            ExceptionCast.cast(CommonCode.DUPLICATE_DATA);
        }else if(!expectEmpty && cfCarParkCarType==null){
            ExceptionCast.cast(CommonCode.NO_MORE_DATAS);
        }
        return cfCarParkCarType;
    }

    @Override
    public CfCarParkCarType findByKey(String key) {
        QueryWrapper<CfCarParkCarType> cfCarParkCarTypeExample = Wrappers.query();
        cfCarParkCarTypeExample.eq("flag_key", key);
        List<CfCarParkCarType> cfCarParkCarTypes = cfCarParkCarTypeMapper.selectList(cfCarParkCarTypeExample);
        if(cfCarParkCarTypes!=null && cfCarParkCarTypes.size()>0){
            return cfCarParkCarTypes.get(0);
        }
        return null;
    }

    @Override
    public CfCarParkCarType findByKey(String key, boolean expectEmpty) {
        QueryWrapper<CfCarParkCarType> cfCarParkCarTypeExample = Wrappers.query();
        cfCarParkCarTypeExample.eq("flag_key", key);
        List<CfCarParkCarType> cfCarParkCarTypes = cfCarParkCarTypeMapper.selectList(cfCarParkCarTypeExample);

        if(expectEmpty && cfCarParkCarTypes!=null && cfCarParkCarTypes.size()>0){
            ExceptionCast.cast(CommonCode.DUPLICATE_DATA);
        }else if(!expectEmpty && (cfCarParkCarTypes==null || cfCarParkCarTypes.size()==0)){
            ExceptionCast.cast(CommonCode.NO_MORE_DATAS);
        }
        return cfCarParkCarTypes.get(0);
    }

    @Override
    public QueryWrapper<CfCarParkCarType> getExampleByQuery(CfCarParkCarTypeQuery cfCarParkCarTypeQuery) {
        QueryWrapper<CfCarParkCarType> cfCarParkCarTypeExample = Wrappers.query();
        QueryWrapper<CfCarParkCarType> criteria = cfCarParkCarTypeExample;
        if(cfCarParkCarTypeQuery.getName()!=null){
            criteria.like("name", cfCarParkCarTypeQuery.getName());
        }
        if(cfCarParkCarTypeQuery.getFlagKey()!=null){
            criteria.eq("flag_key", cfCarParkCarTypeQuery.getFlagKey());
        }

        if(StringUtils.isNotEmpty(cfCarParkCarTypeQuery.getOrderBy())){
            cfCarParkCarTypeExample.last("order by " + cfCarParkCarTypeQuery.getOrderBy());
        }
        if(cfCarParkCarTypeQuery.getPage()!=null && cfCarParkCarTypeQuery.getSize()!=null){
            PageHelper.startPage(cfCarParkCarTypeQuery.getPage(), cfCarParkCarTypeQuery.getSize());
        }

        return cfCarParkCarTypeExample;
    }

    @Override
    public List<CfCarParkCarType> getListByQuery(CfCarParkCarTypeQuery cfCarParkCarTypeQuery) {
        cfCarParkCarTypeQuery.setPage(null);
        return cfCarParkCarTypeMapper.selectList(getExampleByQuery(cfCarParkCarTypeQuery));
    }

    @Override
    public Integer countByQuery(CfCarParkCarTypeQuery cfCarParkCarTypeQuery) {
        cfCarParkCarTypeQuery.setPage(null);
        return cfCarParkCarTypeMapper.selectCount(getExampleByQuery(cfCarParkCarTypeQuery)).intValue();
    }
}

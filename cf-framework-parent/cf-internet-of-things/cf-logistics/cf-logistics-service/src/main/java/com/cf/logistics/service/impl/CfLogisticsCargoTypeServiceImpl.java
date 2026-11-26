package com.cf.logistics.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.framework.domain.response.CommonCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.framework.utils.IdWorker;
import com.cf.logistics.dao.mapper.CfLogisticsCargoTypeMapper;
import com.cf.logistics.domain.CfLogisticsCargoType;
import com.cf.logistics.domain.request.CfLogisticsCargoTypeQuery;
import com.cf.logistics.service.CfLogisticsCargoTypeService;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfLogisticsCargoTypeServiceImpl implements CfLogisticsCargoTypeService {

    @Autowired
    private CfLogisticsCargoTypeMapper CfLogisticsCargoTypeMapper;
    @Autowired
    private IdWorker idWorker;

    @Override
    public CfLogisticsCargoType add(CfLogisticsCargoType cfLogisticsCargoType) {
        if(cfLogisticsCargoType.getId()==null){
            cfLogisticsCargoType.setId(idWorker.nextLongId());
        }
        CfLogisticsCargoTypeMapper.insert(cfLogisticsCargoType);
        return cfLogisticsCargoType;
    }

    @Override
    public CfLogisticsCargoType update(CfLogisticsCargoType cfLogisticsCargoType) {
        CfLogisticsCargoTypeMapper.updateById(cfLogisticsCargoType);
        return cfLogisticsCargoType;
    }

    @Override
    public int updateByQuery(CfLogisticsCargoType CfLogisticsCargoType, CfLogisticsCargoTypeQuery cfLogisticsCargoTypeQuery) {
        return CfLogisticsCargoTypeMapper.update(CfLogisticsCargoType,getExampleByQuery(cfLogisticsCargoTypeQuery));
    }

    @Override
    public int delete(Long id) {
        return CfLogisticsCargoTypeMapper.deleteById(id);
    }

    @Override
    public CfLogisticsCargoType findById(Long id) {
        return CfLogisticsCargoTypeMapper.selectById(id);
    }

    @Override
    public CfLogisticsCargoType findById(Long id, boolean expectEmpty) {
        CfLogisticsCargoType cfLogisticsCargoType = findById(id);
        if(expectEmpty && cfLogisticsCargoType!=null){
            ExceptionCast.cast(CommonCode.DUPLICATE_DATA);
        }
        if(!expectEmpty && cfLogisticsCargoType==null){
            ExceptionCast.cast(CommonCode.NO_MORE_DATAS);
        }
        return cfLogisticsCargoType;
    }

    @Override
    public List<CfLogisticsCargoType> getListByQuery(CfLogisticsCargoTypeQuery cfLogisticsCargoTypeQuery) {
        return CfLogisticsCargoTypeMapper.selectList(getExampleByQuery(cfLogisticsCargoTypeQuery));
    }

    @Override
    public Integer countByQuery(CfLogisticsCargoTypeQuery cfLogisticsCargoTypeQuery) {
        cfLogisticsCargoTypeQuery.setPage(null);
        cfLogisticsCargoTypeQuery.setOrderBy(null);
        return CfLogisticsCargoTypeMapper.selectCount(getExampleByQuery(cfLogisticsCargoTypeQuery)).intValue();
    }

    @Override
    public QueryWrapper<CfLogisticsCargoType> getExampleByQuery(CfLogisticsCargoTypeQuery cfLogisticsCargoTypeQuery) {
        QueryWrapper<CfLogisticsCargoType> cfLogisticsCargoTypeExample = Wrappers.query();
        QueryWrapper<CfLogisticsCargoType> criteria = cfLogisticsCargoTypeExample;

        if(StringUtils.isNotEmpty(cfLogisticsCargoTypeQuery.getOrderBy())){
            cfLogisticsCargoTypeExample.last("order by " + cfLogisticsCargoTypeQuery.getOrderBy());
        }
        if(cfLogisticsCargoTypeQuery.getPage()!=null && cfLogisticsCargoTypeQuery.getSize()!=null){
            PageHelper.startPage(cfLogisticsCargoTypeQuery.getPage(), cfLogisticsCargoTypeQuery.getSize());
        }
        return cfLogisticsCargoTypeExample;
    }
}

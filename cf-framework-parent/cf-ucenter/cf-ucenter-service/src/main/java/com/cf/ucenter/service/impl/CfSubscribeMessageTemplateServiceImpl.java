package com.cf.ucenter.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.framework.domain.response.CommonCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.framework.utils.IdWorker;
import com.cf.ucenter.dao.mapper.CfSubscribeMessageTemplateMapper;
import com.cf.ucenter.domain.CfSubscribeMessageTemplate;
import com.cf.ucenter.request.CfSubscribeMessageTemplateQuery;
import com.cf.ucenter.service.CfSubscribeMessageTemplateService;
import com.github.pagehelper.PageHelper;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfSubscribeMessageTemplateServiceImpl implements CfSubscribeMessageTemplateService {

    @Autowired
    private CfSubscribeMessageTemplateMapper cfSubscribeMessageTemplateMapper;
    @Autowired
    private IdWorker idWorker;


    @Override
    public CfSubscribeMessageTemplate add(CfSubscribeMessageTemplate cfSubscribeMessageTemplate) {
        cfSubscribeMessageTemplate.setId(idWorker.nextLongId());
        cfSubscribeMessageTemplateMapper.insert(cfSubscribeMessageTemplate);
        return cfSubscribeMessageTemplate;
    }

    @Override
    public CfSubscribeMessageTemplate update(CfSubscribeMessageTemplate cfSubscribeMessageTemplate) {
        cfSubscribeMessageTemplateMapper.updateById(cfSubscribeMessageTemplate);
        return cfSubscribeMessageTemplate;
    }

    @Override
    public Integer delete(Long id) {
        return cfSubscribeMessageTemplateMapper.deleteById(id);
    }

    @Override
    public CfSubscribeMessageTemplate findById(Long id) {
        return cfSubscribeMessageTemplateMapper.selectById(id);
    }

    @Override
    public CfSubscribeMessageTemplate findById(Long id, boolean expectEmpty) {
        CfSubscribeMessageTemplate cfSubscribeMessageTemplate = findById(id);
        if(expectEmpty && cfSubscribeMessageTemplate!=null){
            ExceptionCast.cast(CommonCode.DUPLICATE_DATA);
        }
        if(!expectEmpty && cfSubscribeMessageTemplate==null){
            ExceptionCast.cast(CommonCode.NO_MORE_DATAS);
        }
        return cfSubscribeMessageTemplate;
    }

    @Override
    public List<CfSubscribeMessageTemplate> getListByQuery(CfSubscribeMessageTemplateQuery cfSubscribeMessageTemplateQuery) {
        return cfSubscribeMessageTemplateMapper.selectList(getExampleByQuery(cfSubscribeMessageTemplateQuery));
    }

    @Override
    public Integer countByQuery(CfSubscribeMessageTemplateQuery cfSubscribeMessageTemplateQuery) {
        cfSubscribeMessageTemplateQuery.setPage(null);
        return cfSubscribeMessageTemplateMapper.selectCount(getExampleByQuery(cfSubscribeMessageTemplateQuery)).intValue();
    }

    @Override
    public QueryWrapper<CfSubscribeMessageTemplate> getExampleByQuery(CfSubscribeMessageTemplateQuery cfSubscribeMessageTemplateQuery) {
        QueryWrapper<CfSubscribeMessageTemplate> cfSubscribeMessageTemplateExample = Wrappers.query();
        QueryWrapper<CfSubscribeMessageTemplate> criteria = cfSubscribeMessageTemplateExample;
        if(cfSubscribeMessageTemplateQuery.getAppid()!=null){
            criteria.eq("appid", cfSubscribeMessageTemplateQuery.getAppid());
        }
        if(cfSubscribeMessageTemplateQuery.getMessageScenes()!=null){
            criteria.eq("message_scenes", cfSubscribeMessageTemplateQuery.getMessageScenes());
        }
        if(StringUtils.isNotEmpty(cfSubscribeMessageTemplateQuery.getOrderBy())){
            cfSubscribeMessageTemplateExample.last("order by " + cfSubscribeMessageTemplateQuery.getOrderBy());
        }
        if(cfSubscribeMessageTemplateQuery.getPage()!=null && cfSubscribeMessageTemplateQuery.getSize()!=null){
            PageHelper.startPage(cfSubscribeMessageTemplateQuery.getPage(), cfSubscribeMessageTemplateQuery.getSize());
        }
        return cfSubscribeMessageTemplateExample;
    }
}

package com.cf.ucenter.service;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.ucenter.domain.CfSubscribeMessageTemplate;
import com.cf.ucenter.request.CfSubscribeMessageTemplateQuery;

import java.util.List;

public interface CfSubscribeMessageTemplateService {

    CfSubscribeMessageTemplate add(CfSubscribeMessageTemplate cfSubscribeMessageTemplate);

    CfSubscribeMessageTemplate update(CfSubscribeMessageTemplate cfSubscribeMessageTemplate);

    Integer delete(Long id);

    CfSubscribeMessageTemplate findById(Long id);

    CfSubscribeMessageTemplate findById(Long id, boolean expectEmpty);

    List<CfSubscribeMessageTemplate> getListByQuery(CfSubscribeMessageTemplateQuery cfSubscribeMessageTemplateQuery);

    Integer countByQuery(CfSubscribeMessageTemplateQuery cfSubscribeMessageTemplateQuery);

    QueryWrapper<CfSubscribeMessageTemplate> getExampleByQuery(CfSubscribeMessageTemplateQuery cfSubscribeMessageTemplateQuery);

}

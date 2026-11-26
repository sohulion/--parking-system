package com.cf.ucenter.service;



import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.ucenter.domain.CfSystemConfig;
import com.cf.ucenter.request.CfSystemConfigQuery;

import java.util.List;

/**
 * 系统配置管理
 *
 * @ClassName CfSystemConfigService
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
public interface CfSystemConfigService {

    CfSystemConfig add(CfSystemConfig cfSystemConfig);

    CfSystemConfig update(CfSystemConfig cfSystemConfig);

    Integer delete(String enName);

    QueryWrapper<CfSystemConfig> getExampleByQuery(CfSystemConfigQuery cfSystemConfigQuery);

    List<CfSystemConfig> getListByQuery(CfSystemConfigQuery cfSystemConfigQuery);

    Integer countByQuery(CfSystemConfigQuery cfSystemConfigQuery);

    String getValueByKey(String configKey, String defaultValue);


}

package com.cf.ucenter.service;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.ucenter.domain.CfRoleAuth;
import com.cf.ucenter.request.CfRoleAuthQuery;

import java.util.List;

public interface CfRoleAuthService {

    CfRoleAuth add(CfRoleAuth cfRoleAuth);

    CfRoleAuth update(CfRoleAuth cfRoleAuth);

    Integer delete(String id);

    Integer deleteByQuery(CfRoleAuthQuery cfRoleAuthQuery);

    QueryWrapper<CfRoleAuth> getExampleByQuery(CfRoleAuthQuery cfRoleAuthQuery);

    List<CfRoleAuth> getListByQuery(CfRoleAuthQuery cfRoleAuthQuery);

    Integer countByQuery(CfRoleAuthQuery cfRoleAuthQuery);

}

package com.cf.pay.service;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.pay.domain.CfHistoryOrder;
import com.cf.pay.domain.request.CfHistoryOrderQuery;

import java.util.List;

public interface CfHistoryOrderService {

    CfHistoryOrder add(CfHistoryOrder cfHistoryOrder);

    QueryWrapper<CfHistoryOrder> getExampleByQuery(CfHistoryOrderQuery cfHistoryOrderQuery);

    List<CfHistoryOrder> getListByQuery(CfHistoryOrderQuery cfHistoryOrderQuery);

    Integer countByQuery(CfHistoryOrderQuery cfHistoryOrderQuery);

}

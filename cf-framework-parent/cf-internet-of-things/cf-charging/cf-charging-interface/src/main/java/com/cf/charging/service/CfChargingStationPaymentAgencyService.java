package com.cf.charging.service;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.charging.domain.CfChargingStationPaymentAgency;
import com.cf.charging.domain.request.CfChargingStationPaymentAgencyQuery;

import java.util.List;

/**
 * 充电站支付账号管理服务
 */
public interface CfChargingStationPaymentAgencyService {

    CfChargingStationPaymentAgency add(CfChargingStationPaymentAgency cfChargingStationPaymentAgency);

    CfChargingStationPaymentAgency update(CfChargingStationPaymentAgency cfChargingStationPaymentAgency);

    Integer delete(String id);

    QueryWrapper<CfChargingStationPaymentAgency> getExampleByQuery(CfChargingStationPaymentAgencyQuery cfChargingStationPaymentAgencyQuery);

    List<CfChargingStationPaymentAgency> getListByQuery(CfChargingStationPaymentAgencyQuery cfChargingStationPaymentAgencyQuery);

    Integer countByQuery(CfChargingStationPaymentAgencyQuery cfChargingStationPaymentAgencyQuery);

}

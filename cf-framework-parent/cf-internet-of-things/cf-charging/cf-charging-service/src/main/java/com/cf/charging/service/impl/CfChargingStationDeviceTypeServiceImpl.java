package com.cf.charging.service.impl;

import com.cf.charging.service.CfChargingStationDeviceTypeService;
import org.apache.dubbo.config.annotation.DubboService;
import org.springframework.transaction.annotation.Transactional;

@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfChargingStationDeviceTypeServiceImpl implements CfChargingStationDeviceTypeService {
}

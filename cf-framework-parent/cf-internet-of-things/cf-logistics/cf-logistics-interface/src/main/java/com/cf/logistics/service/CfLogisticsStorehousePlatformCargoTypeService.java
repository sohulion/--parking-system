package com.cf.logistics.service;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cf.logistics.domain.CfLogisticsStorehousePlatformCargoType;
import com.cf.logistics.domain.request.CfLogisticsStorehousePlatformCargoTypeQuery;

import java.util.List;

public interface CfLogisticsStorehousePlatformCargoTypeService {

    CfLogisticsStorehousePlatformCargoType add(CfLogisticsStorehousePlatformCargoType cfLogisticsStorehousePlatformCargoType);

    CfLogisticsStorehousePlatformCargoType update(CfLogisticsStorehousePlatformCargoType cfLogisticsStorehousePlatformCargoType);

    Integer delete(Long id);

    Integer deleteByQuery(CfLogisticsStorehousePlatformCargoTypeQuery cfLogisticsStorehousePlatformCargoTypeQuery);

    List<CfLogisticsStorehousePlatformCargoType> getListByQuery(CfLogisticsStorehousePlatformCargoTypeQuery cfLogisticsStorehousePlatformCargoTypeQuery);

    Integer countByQuery(CfLogisticsStorehousePlatformCargoTypeQuery cfLogisticsStorehousePlatformCargoTypeQuery);

    QueryWrapper<CfLogisticsStorehousePlatformCargoType> getExampleByQuery(CfLogisticsStorehousePlatformCargoTypeQuery cfLogisticsStorehousePlatformCargoTypeQuery);
}

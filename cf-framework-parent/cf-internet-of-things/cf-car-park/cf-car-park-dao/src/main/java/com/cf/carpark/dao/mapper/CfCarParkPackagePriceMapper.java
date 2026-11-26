package com.cf.carpark.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.carpark.domain.CfCarParkPackagePrice;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfCarParkPackagePriceMapper extends BaseMapper<CfCarParkPackagePrice> {

    /**
     * 根据条件查询车辆套餐数据列表
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkPackagePriceMapper.ContainCarParkAndTypekNameResultMap")
    List<CfCarParkPackagePrice> selectListByCondition(String conditions);

    /**
     * 根据条件查询车辆套餐数据列表数
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    Integer selectListByConditionCounts(String conditions);

    /**
     * 根据id获取详情(返回包含名字)
     * @param id
     * @return
     */
    @Select(value = """
    select cppp.*,cp.name carpark_name from cf_car_park_package_price cppp left join cf_car_park cp on(cppp.car_park_id=cp.id)
    where cppp.id =  #{id,jdbcType=VARCHAR}
  
    """)
    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkPackagePriceMapper.ContainCarParkAndTypekNameResultMap")
    CfCarParkPackagePrice findByIdContainName(String id);
}
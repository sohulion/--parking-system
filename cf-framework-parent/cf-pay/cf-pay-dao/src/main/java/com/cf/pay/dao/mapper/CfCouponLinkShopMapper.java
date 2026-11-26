package com.cf.pay.dao.mapper;



import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.pay.domain.CfCouponLinkShop;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfCouponLinkShopMapper extends BaseMapper<CfCouponLinkShop> {

    /**
     * 批量插入
     * @param batchAddSQL
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    Integer batchAdd(String batchAddSQL);
}
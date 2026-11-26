package com.cf.pay.dao.mapper;




import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.pay.domain.CfTaxAccount;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfTaxAccountMapper extends BaseMapper<CfTaxAccount> {

    /**
     * 根据条件查询支付机构数据列表
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    @ResultMap("com.cf.pay.dao.mapper.CfTaxAccountMapper.BaseResultMap")
    List<CfTaxAccount> selectListByCondition(String conditions);

    /**
     * 根据条件查询支付机构数据列表数
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    Integer selectListByConditionCounts(String conditions);
}
package com.cf.pay.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.pay.domain.CfOrder;
import com.cf.framework.domain.report.CountByDay;
import com.cf.pay.domain.request.CfCountFinanceQuery;
import com.cf.pay.domain.request.CfOrderQuery;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;

public interface CfOrderMapper extends BaseMapper<CfOrder> {

    /**
     * 根据条件查询订单数据列表
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    @ResultMap("com.cf.pay.dao.mapper.CfOrderMapper.BaseResultMap")
    List<CfOrder> selectListByCondition(String conditions);

    /**
     * 根据条件查询订单数据列表数
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    Integer selectListByConditionCounts(String conditions);

    /**
     * 统计前N天每天的停车记录数(支持传入地区或停车场)
     * @param cfCountFinanceQuery
     * @return
     */
    @Select(value = """
<script>

    SELECT
    (from_unixtime(
    create_time / 1000,
    '%Y-%m-%d'
    )) date_str,
    <if test='countField=="1"'>
      sum(1) counts
    </if>
    <if test='countField=="amount_actually_paid"'>
      sum(amount_actually_paid) counts
    </if>
    FROM
    cf_order
    WHERE
    create_time <![CDATA[ >= ]]> unix_timestamp(
    DATE_FORMAT(NOW(), '%Y-%m-%d 00:00:00') - INTERVAL #{day,jdbcType=INTEGER} DAY
    ) * 1000 and create_time <![CDATA[ < ]]> unix_timestamp(
    DATE_FORMAT(NOW(), '%Y-%m-%d 00:00:00')
    ) * 1000
    <if test="goodsType!=null">and goods_type=#{goodsType,jdbcType=TINYINT}</if>
    <if test="status!=null">and status=#{status,jdbcType=TINYINT}</if>
    <if test="payTime!=null">and pay_time <![CDATA[ >= ]]> #{payTime,jdbcType=BIGINT}</if>
    <if test="refundTime!=null">and refund_time <![CDATA[ >= ]]> #{refundTime,jdbcType=BIGINT}</if>
    <if test="cancelTime!=null">and cancel_time <![CDATA[ >= ]]> #{cancelTime,jdbcType=BIGINT}</if>
    <if test="paymentAgencyShortName!=null">and payment_agency_short_name=#{paymentAgencyShortName,jdbcType=VARCHAR}</if>
    <if test="!countAll">
      GROUP BY date_str
    </if>
  
</script>
    """)
    @ResultMap("com.cf.pay.dao.mapper.CfOrderMapper.CountByDayMap")
    public List<CountByDay> limitDaysCountByDay(CfCountFinanceQuery cfCountFinanceQuery);

    /**
     * 统计前N天每天已支付金额(支持传入地区或停车场)
     * @param cfCountFinanceQuery
     * @return
     */
    @Select(value = """
<script>

    SELECT
    <if test='!countAll'>
      (from_unixtime(
      pay_time / 1000,
      '%Y-%m-%d'
      )) date_str,
    </if>
    <if test='countField=="1"'>
      sum(1) counts
    </if>
    <if test='countField=="amount_actually_paid"'>
      sum(amount_actually_paid) counts
    </if>
    <if test='countField=="amounts_payable"'>
      sum(amounts_payable) counts
    </if>
    FROM
    cf_order
    WHERE
    pay_time <![CDATA[ >= ]]> unix_timestamp(#{date,jdbcType=VARCHAR})*1000 and pay_time <![CDATA[ <= ]]> unix_timestamp(#{endDate,jdbcType=VARCHAR})*1000
    <if test="goodsType!=null">and goods_type=#{goodsType,jdbcType=TINYINT}</if>
    <if test="status!=null">and status=#{status,jdbcType=TINYINT}</if>
    <if test="payTime!=null">and pay_time <![CDATA[ >= ]]> #{payTime,jdbcType=BIGINT}</if>
    <if test="refundTime!=null">and refund_time <![CDATA[ >= ]]> #{refundTime,jdbcType=BIGINT}</if>
    <if test="cancelTime!=null">and cancel_time <![CDATA[ >= ]]> #{cancelTime,jdbcType=BIGINT}</if>
    <if test="paymentAgencyShortName!=null">and payment_agency_short_name=#{paymentAgencyShortName,jdbcType=VARCHAR}</if>
    <if test="shopId!=null">and shop_id=#{shopId,jdbcType=VARCHAR}</if>
    <if test="shopIds!=null">
      and shop_id in
      <foreach item="item" collection="shopIds" separator="," open="(" close=")" index="">
        #{item,jdbcType=VARCHAR}
      </foreach>
    </if>
    <if test="paymentAgencyShortNames!=null">and payment_agency_short_name in
      <foreach item="item" collection="paymentAgencyShortNames" separator="," open="(" close=")" index="">
        #{item,jdbcType=VARCHAR}
      </foreach>
    </if>
    <if test="!countAll">
      GROUP BY date_str
    </if>
  
</script>
    """)
    @ResultMap("com.cf.pay.dao.mapper.CfOrderMapper.CountByDayMap")
    public List<CountByDay> limitDaysCountByDayFromPayTime(CfCountFinanceQuery cfCountFinanceQuery);

    /**
     * 获取某个年份某个月数的停车数(支持传入地区或停车场)
     * @param cfCountFinanceQuery
     * @return
     */
    @Select(value = """
<script>

    SELECT
    ( from_unixtime( create_time / 1000, '%Y-%m-%d' ) ) date_str,
    <if test='countField=="1"'>
      sum(1) counts
    </if>
    <if test='countField=="amount_actually_paid"'>
      sum(amount_actually_paid) counts
    </if>
    FROM
    cf_order
    WHERE
    create_time <![CDATA[ >= ]]> unix_timestamp( DATE_ADD(DATE_FORMAT(#{date,jdbcType=VARCHAR},'%Y-%m-%d %H:%i:%S'),interval -day(DATE_FORMAT(#{date,jdbcType=VARCHAR},'%Y-%m-%d %H:%i:%S'))+1 day)
    ) * 1000
    AND create_time <![CDATA[ < ]]> unix_timestamp( DATE_FORMAT(last_day(DATE_FORMAT(#{date,jdbcType=VARCHAR},'%Y-%m-%d %H:%i:%S')),'%Y-%m-%d %H:%i:%S') + INTERVAL 1 DAY ) * 1000
    <if test="goodsType!=null">and goods_type=#{goodsType,jdbcType=TINYINT}</if>
    <if test="status!=null">and status=#{status,jdbcType=TINYINT}</if>
    <if test="payTime!=null">and pay_time <![CDATA[ >= ]]> #{payTime,jdbcType=BIGINT}</if>
    <if test="refundTime!=null">and refund_time <![CDATA[ >= ]]> #{refundTime,jdbcType=BIGINT}</if>
    <if test="cancelTime!=null">and cancel_time <![CDATA[ >= ]]> #{cancelTime,jdbcType=BIGINT}</if>
    <if test="paymentAgencyShortName!=null">and payment_agency_short_name=#{paymentAgencyShortName,jdbcType=VARCHAR}</if>
    <if test="!countAll">
      GROUP BY date_str
    </if>
  
</script>
    """)
    @ResultMap("com.cf.pay.dao.mapper.CfOrderMapper.CountByDayMap")
    public List<CountByDay> yearMonthCountByDay(CfCountFinanceQuery cfCountFinanceQuery);

    /**
     * 获取某个年份每个月份的停车数
     * @param cfCountFinanceQuery
     * @return
     */
    @Select(value = """
<script>

    SELECT
    (from_unixtime(
    create_time / 1000,
    '%Y-%m'
    )) date_str,
    <if test='countField=="1"'>
      sum(1) counts
    </if>
    <if test='countField=="amount_actually_paid"'>
      sum(amount_actually_paid) counts
    </if>
    FROM
    cf_order
    WHERE
    create_time <![CDATA[ >= ]]> unix_timestamp(DATE_FORMAT(#{date,jdbcType=VARCHAR}, '%Y-%m-%d %H:%i:%S')) * 1000
    AND create_time <![CDATA[ <= ]]> unix_timestamp(DATE_FORMAT(#{endDate,jdbcType=VARCHAR}, '%Y-%m-%d %H:%i:%S')) * 1000
    <if test="goodsType!=null">and goods_type=#{goodsType,jdbcType=TINYINT}</if>
    <if test="status!=null">and status=#{status,jdbcType=TINYINT}</if>
    <if test="payTime!=null">and pay_time <![CDATA[ >= ]]> #{payTime,jdbcType=BIGINT}</if>
    <if test="refundTime!=null">and refund_time <![CDATA[ >= ]]> #{refundTime,jdbcType=BIGINT}</if>
    <if test="cancelTime!=null">and cancel_time <![CDATA[ >= ]]> #{cancelTime,jdbcType=BIGINT}</if>
    <if test="paymentAgencyShortName!=null">and payment_agency_short_name=#{paymentAgencyShortName,jdbcType=VARCHAR}</if>
    <if test="!countAll">
      GROUP BY date_str
    </if>
  
</script>
    """)
    @ResultMap("com.cf.pay.dao.mapper.CfOrderMapper.CountByDayMap")
    public List<CountByDay> yearCountByMonth(CfCountFinanceQuery cfCountFinanceQuery);

    /**
     * 刷新订单id
     * @param newOrderId
     * @param oldOrderId
     * @return
     */
    @Update(value = """
    update cf_order set id = #{newOrderId,jdbcType=VARCHAR} where id = #{oldOrderId,jdbcType=VARCHAR}
  
    """)
    Integer flushOrderId(@Param("newOrderId") String newOrderId, @Param("oldOrderId") String oldOrderId);

    @Select(value = """
<script>

    select sum(${countField}) from cf_order
    <trim prefix="where" prefixOverrides="and|or">
      <if test="goodsType != null">
        and goods_type = #{goodsType,jdbcType=TINYINT}
      </if>
      <if test="shopId != null">
        and shop_id = #{shopId,jdbcType=VARCHAR}
      </if>
      <if test="status != null">
        and status = #{status,jdbcType=TINYINT}
      </if>
      <if test="minCreateTime != null">
        and create_time <![CDATA[ >= ]]> #{minCreateTime,jdbcType=BIGINT}
      </if>
      <if test="maxCreateTime != null">
        and create_time <![CDATA[ <= ]]> #{maxCreateTime,jdbcType=BIGINT}
      </if>
      <if test="payTime != null">
        and pay_time = #{payTime,jdbcType=BIGINT}
      </if>
      <if test="minPayTime != null">
        and pay_time <![CDATA[ >= ]]> #{minPayTime,jdbcType=BIGINT}
      </if>
      <if test="maxPayTime != null">
        and pay_time <![CDATA[ <= ]]> #{maxPayTime,jdbcType=BIGINT}
      </if>
      <if test="paymentAgencyShortName != null">
        and payment_agency_short_name = #{paymentAgencyShortName,jdbcType=VARCHAR}
      </if>
    </trim>
  
</script>

    """)

    BigDecimal countByField(CfOrderQuery cfOrderQuery);
}
package com.cf.carpark.dao.mapper;




import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.carpark.domain.CfCarParkPackage;
import com.cf.carpark.domain.request.CfCarParkPackageQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfCarParkPackageMapper extends BaseMapper<CfCarParkPackage> {

    @Select(value = """
<script>

    select
    <if test="distinct" >
      distinct
    </if>
    
    cpp.id,cpp.car_park_id,cpp.type_key,cpp.start_time,cpp.end_time,cpp.create_time,cpp.uid,cpp.number_plate,cpp.special_give,cpp.package_price_id,cpp.trans_regional,cpp.parent_id,cpp.phone,cpp.main_car_park_id,cp.name carpark_name,cpct.name
  
    from cf_car_park_package cpp left join cf_car_park cp on(cpp.car_park_id=cp.id) left join cf_car_park_car_type cpct on(cpct.flag_key=cpp.type_key)
    <if test="_parameter != null" >
      
    <where >
      <foreach collection="oredCriteria" item="criteria" separator="or" >
        <if test="criteria.valid" >
          <trim prefix="(" suffix=")" prefixOverrides="and" >
            <foreach collection="criteria.criteria" item="criterion" >
              <choose >
                <when test="criterion.noValue" >
                  and ${criterion.condition}
                </when>
                <when test="criterion.singleValue" >
                  and ${criterion.condition} #{criterion.value}
                </when>
                <when test="criterion.betweenValue" >
                  and ${criterion.condition} #{criterion.value} and #{criterion.secondValue}
                </when>
                <when test="criterion.listValue" >
                  and ${criterion.condition}
                  <foreach collection="criterion.value" item="listItem" open="(" close=")" separator="," >
                    #{listItem}
                  </foreach>
                </when>
              </choose>
            </foreach>
          </trim>
        </if>
      </foreach>
    </where>
  
    </if>
    <if test="orderByClause != null" >
      order by ${orderByClause}
    </if>
  
</script>

    """)

    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkPackageMapper.ContainCarParkNameResultMap")

    List<CfCarParkPackage> selectByExampleContainCarParkName(QueryWrapper<CfCarParkPackage> example);

    /**
     * 根据条件查询车场套餐数据列表
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkPackageMapper.ContainCarParkAndUserNameResultMap")
    List<CfCarParkPackage> selectListByCondition(String conditions);

    /**
     * 根据条件查询车场套餐数据列表数
     * @param conditions
     * @return
     */
    @Select(value = """
    ${value}
  
    """)
    Integer selectListByConditionCounts(String conditions);

    @Select(value = """
    ${value}
  

    """)

    Integer batchAdd(String batchAddSQL);

    @Update(value = """
    update cf_car_park_package set uid = #{uid,jdbcType=VARCHAR} where phone = #{phone,jdbcType=VARCHAR} and uid = ''
  

    """)

    Integer batchBindUserByPhone(@Param("uid") String uid,@Param("phone") String phone);

    @Select(value = """
<script>

    select cpp.*,cp.name carpark_name,cpct.name cpct_name from cf_car_park_package cpp left join cf_car_park cp on(cpp.car_park_id=cp.id)
        left join cf_car_park_car_type cpct on(cpct.flag_key=cpp.type_key)
    <trim prefix="where" prefixOverrides="and">
      <if test="id!=null">
        and cpp.id=#{id,jdbcType=VARCHAR}
      </if>
      <if test="carParkId!=null">
        and cpp.car_park_id=#{carParkId,jdbcType=VARCHAR}
      </if>
      <if test="typeKey!=null">
        and cpp.type_key=#{typeKey,jdbcType=VARCHAR}
      </if>
      <if test="minStartTime!=null">
        and cpp.start_time <![CDATA[ >= ]]> #{minStartTime,jdbcType=BIGINT}
      </if>
      <if test="maxStartTime!=null">
        and cpp.start_time <![CDATA[ <= ]]> #{maxStartTime,jdbcType=BIGINT}
      </if>
      <if test="minEndTime!=null">
        and cpp.end_time <![CDATA[ >= ]]> #{minEndTime,jdbcType=BIGINT}
      </if>
      <if test="maxEndTime!=null">
        and cpp.end_time <![CDATA[ <= ]]> #{maxEndTime,jdbcType=BIGINT}
      </if>
      <if test="uid!=null">
        and cpp.uid=#{uid,jdbcType=VARCHAR}
      </if>
      <if test="numberPlate!=null">
        and cpp.number_plate like #{numberPlate,jdbcType=VARCHAR}
      </if>
      <if test="specialGive!=null">
        and cpp.special_give=#{specialGive,jdbcType=TINYINT}
      </if>
      <if test="packagePriceId!=null">
        and cpp.package_price_id=#{packagePriceId,jdbcType=VARCHAR}
      </if>
      <if test="transRegional!=null">
        and cpp.trans_regional=#{transRegional,jdbcType=TINYINT}
      </if>
      <if test="mainCarParkId!=null">
        and cpp.main_car_park_id=#{mainCarParkId,jdbcType=VARCHAR}
      </if>
      <if test="parentId!=null">
        and cpp.parent_id=#{parentId,jdbcType=VARCHAR}
      </if>
      <if test="groupFlag!=null">
        and cpp.group_flag=#{groupFlag,jdbcType=VARCHAR}
      </if>
      <if test="status!=null">
        and cpp.status=#{status,jdbcType=VARCHAR}
      </if>
      <if test="issuedWhitelist!=null">
        and cpp.issued_whitelist=#{issuedWhitelist,jdbcType=VARCHAR}
      </if>
      <if test="noticeExpiringSoon!=null">
        and cpp.notice_expiring_soon=#{noticeExpiringSoon,jdbcType=VARCHAR}
      </if>
      <if test="noticeExpired!=null">
        and cpp.notice_expired=#{noticeExpired,jdbcType=VARCHAR}
      </if>
      <if test="page!=null and size!=null">
        limit ${(page-1)*size},${size}
      </if>
    </trim>
  
</script>

    """)

    @ResultMap("com.cf.carpark.dao.mapper.CfCarParkPackageMapper.ContainCarParkNameResultMap")

    List<CfCarParkPackage> selectByQuery(CfCarParkPackageQuery cfCarParkPackageQuery);
}
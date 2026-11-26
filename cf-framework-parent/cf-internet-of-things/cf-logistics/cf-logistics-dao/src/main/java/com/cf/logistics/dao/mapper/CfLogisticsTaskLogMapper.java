package com.cf.logistics.dao.mapper;



import org.apache.ibatis.annotations.ResultMap;
import org.apache.ibatis.annotations.Select;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cf.logistics.domain.CfLogisticsTaskLog;
import com.cf.logistics.domain.request.CfLogisticsTaskLogQuery;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface CfLogisticsTaskLogMapper extends BaseMapper<CfLogisticsTaskLog> {

    @Select(value = """
<script>

    select lgshtslg.*,lgsh.storehouse_name lgsh_storehouse_name,lgsh.position_x lgsh_position_x,lgsh.position_y lgsh_position_y,lgsh.address lgsh_address,lgsh.phone lgsh_phone,lgsh.image lgsh_image,usr.user_name usr_user_name,usr.nick_name usr_nick_name,
    usr.true_name usr_true_name,usr.phone usr_phone,usr.avatar usr_avatar,lgtsk.id lgtsk_id,lgtsk.pid lgtsk_pid,lgtsk.editer_uid lgtsk_editer_uid,lgtsk.create_time lgtsk_create_time,lgtsk.start_time lgtsk_start_time,
    lgtsk.end_time lgtsk_end_time,lgtsk.update_time lgtsk_update_time,lgtsk.origin lgtsk_origin,lgtsk.destination lgtsk_destination,lgtsk.cargo_type lgtsk_cargo_type,lgtsk.car_type lgtsk_car_type,
    lgtsk.vehicles_required lgtsk_vehicles_required,lgtsk.reserved_vehicles lgtsk_reserved_vehicles,lgtsk.res_each lgtsk_res_each,lgtsk.weight lgtsk_weight,lgtsk.logistics_storehouse_id lgtsk_logistics_storehouse_id,lgtsk.task_status lgtsk_task_status,
    lgtsk.task_type lgtsk_task_type,lgtsk.factory_id lgtsk_factory_id,lgtsk.supplier lgtsk_supplier,lgtsk.waybill_number lgtsk_waybill_number,lgtsk.task_title lgtsk_task_title,lgtsk.emergency_level lgtsk_emergency_level,
    lqa.area_name lqa_area_name,lgft.factory_name lgft_factory_name
    from cf_logistics_task_log lgshtslg
    left join cf_logistics_storehouse lgsh on (lgshtslg.logistics_storehouse_id=lgsh.id)
    left join cf_logistics_queuing_area lqa on (lgshtslg.queuing_area_id=lqa.id)
    left join cf_logistics_task lgtsk on (lgshtslg.task_id=lgtsk.id)
    left join cf_user usr on(lgshtslg.deliver_uid=usr.id)
    left join cf_logistics_factory lgft on(lgshtslg.factory_id=lgft.id)
    <trim prefix="WHERE" prefixOverrides="and" >
      <if test="id!=null">
        and lgshtslg.id = #{id,jdbcType=BIGINT}
      </if>
      <if test="taskId!=null">
        and lgshtslg.task_id = #{taskId,jdbcType=BIGINT}
      </if>
      <if test="pid!=null">
        and lgshtslg.pid = #{pid,jdbcType=BIGINT}
      </if>
      <if test="deliverUid!=null">
        and lgshtslg.deliver_uid = #{deliverUid,jdbcType=VARCHAR}
      </if>
      <if test="checkerUid!=null">
        and lgshtslg.checker_uid = #{checkerUid,jdbcType=VARCHAR}
      </if>
      <if test="taskLogStatus!=null">
        and lgshtslg.task_log_status = #{taskLogStatus,jdbcType=TINYINT}
      </if>
      <if test="numberPlate!=null">
        and lgshtslg.number_plate = #{numberPlate,jdbcType=VARCHAR}
      </if>
      <if test="deliveryNoteCode!=null">
        and lgshtslg.delivery_note_code = #{deliveryNoteCode,jdbcType=VARCHAR}
      </if>
      <if test="itemNumber!=null">
        and lgshtslg.item_number = #{itemNumber,jdbcType=VARCHAR}
      </if>
      <if test="category!=null">
        and lgshtslg.category = #{category,jdbcType=VARCHAR}
      </if>
      <if test="logisticsStorehouseId!=null">
        and lgshtslg.logistics_storehouse_id = #{logisticsStorehouseId,jdbcType=BIGINT}
      </if>
      <if test="queuingAreaId!=null">
        and lgshtslg.queuing_area_id = #{queuingAreaId,jdbcType=BIGINT}
      </if>
      <if test="logisticsStorehouseIds!=null">
        and lgshtslg.logistics_storehouse_id in
        <foreach item="item" collection="logisticsStorehouseIds" separator="," open="(" close=")" index="">
          #{item,jdbcType=BIGINT}
        </foreach>
      </if>
      <if test="logisticsPlatformId!=null">
        and lgshtslg.logistics_platform_id = #{logisticsPlatformId,jdbcType=BIGINT}
      </if>
      <if test="notifyDriverTime!=null">
        and lgshtslg.notify_driver_time = #{notifyDriverTime,jdbcType=BIGINT}
      </if>
      <if test="minNotifyDriverTime!=null">
        and lgshtslg.notify_driver_time <![CDATA[ >= ]]> #{minNotifyDriverTime,jdbcType=BIGINT}
      </if>
      <if test="maxNotifyDriverTime!=null">
        and lgshtslg.notify_driver_time <![CDATA[ <= ]]> #{maxNotifyDriverTime,jdbcType=BIGINT}
      </if>
      <if test="minCreateTime!=null">
        and lgshtslg.create_time <![CDATA[ >= ]]> #{minCreateTime,jdbcType=BIGINT}
      </if>
      <if test="maxCreateTime!=null">
        and lgshtslg.create_time <![CDATA[ <= ]]> #{maxCreateTime,jdbcType=BIGINT}
      </if>
      <if test="minTaskLogStatus!=null">
        and lgshtslg.task_log_status <![CDATA[ >= ]]> #{minTaskLogStatus,jdbcType=TINYINT}
      </if>
      <if test="maxTaskLogStatus!=null">
        and lgshtslg.task_log_status <![CDATA[ <= ]]> #{maxTaskLogStatus,jdbcType=TINYINT}
      </if>
    </trim>
    <if test="orderBy!=null">
      order by ${orderBy}
    </if>
    <if test="page!=null and size !=null">
      limit ${(page-1)*size},${size}
    </if>
  
</script>

    """)

    @ResultMap("com.cf.logistics.dao.mapper.CfLogisticsTaskLogMapper.LogContainLogisticsStorehouseResultMap")

    List<CfLogisticsTaskLog> selectListByQuery(CfLogisticsTaskLogQuery cfLogisticsTaskLogQuery);

    @Select(value = """
<script>

    select lgshtslg.*,udl.user_name udl_user_name,udl.car_class udl_car_class,udl.certificate_number udl_certificate_number,udl.phone udl_phone
    from cf_logistics_task_log lgshtslg
    left join cf_user_driver_license udl on(lgshtslg.deliver_uid=udl.uid)
    <trim prefix="WHERE" prefixOverrides="and" >
      <if test="id!=null">
        and lgshtslg.id = #{id,jdbcType=BIGINT}
      </if>
      <if test="taskId!=null">
        and lgshtslg.task_id = #{taskId,jdbcType=BIGINT}
      </if>
      <if test="pid!=null">
        and lgshtslg.pid = #{pid,jdbcType=BIGINT}
      </if>
      <if test="deliverUid!=null">
        and lgshtslg.deliver_uid = #{deliverUid,jdbcType=VARCHAR}
      </if>
      <if test="checkerUid!=null">
        and lgshtslg.checker_uid = #{checkerUid,jdbcType=VARCHAR}
      </if>
      <if test="taskLogStatus!=null">
        and lgshtslg.task_log_status = #{taskLogStatus,jdbcType=TINYINT}
      </if>
      <if test="numberPlate!=null">
        and lgshtslg.number_plate = #{numberPlate,jdbcType=VARCHAR}
      </if>
      <if test="deliveryNoteCode!=null">
        and lgshtslg.delivery_note_code = #{deliveryNoteCode,jdbcType=VARCHAR}
      </if>
      <if test="itemNumber!=null">
        and lgshtslg.item_number = #{itemNumber,jdbcType=VARCHAR}
      </if>
      <if test="category!=null">
        and lgshtslg.category = #{category,jdbcType=VARCHAR}
      </if>
      <if test="logisticsStorehouseId!=null">
        and lgshtslg.logistics_storehouse_id = #{logisticsStorehouseId,jdbcType=BIGINT}
      </if>
      <if test="logisticsStorehouseIds!=null">
        and lgshtslg.logistics_storehouse_id in
        <foreach item="item" collection="logisticsStorehouseIds" separator="," open="(" close=")" index="">
          #{item,jdbcType=BIGINT}
        </foreach>
      </if>
      <if test="logisticsPlatformId!=null">
        and lgshtslg.logistics_platform_id = #{logisticsPlatformId,jdbcType=BIGINT}
      </if>
      <if test="notifyDriverTime!=null">
        and lgshtslg.notify_driver_time = #{notifyDriverTime,jdbcType=BIGINT}
      </if>
      <if test="minNotifyDriverTime!=null">
        and lgshtslg.notify_driver_time <![CDATA[ >= ]]> #{minNotifyDriverTime,jdbcType=BIGINT}
      </if>
      <if test="maxNotifyDriverTime!=null">
        and lgshtslg.notify_driver_time <![CDATA[ <= ]]> #{maxNotifyDriverTime,jdbcType=BIGINT}
      </if>
      <if test="minCreateTime!=null">
        and lgshtslg.create_time <![CDATA[ >= ]]> #{minCreateTime,jdbcType=BIGINT}
      </if>
      <if test="maxCreateTime!=null">
        and lgshtslg.create_time <![CDATA[ <= ]]> #{maxCreateTime,jdbcType=BIGINT}
      </if>
    </trim>
    <if test="orderBy!=null">
      order by ${orderBy}
    </if>
    <if test="page!=null and size !=null">
      limit ${(page-1)*size},${size}
    </if>
  
</script>

    """)

    @ResultMap("com.cf.logistics.dao.mapper.CfLogisticsTaskLogMapper.LogContainLogisticsStorehouseResultMap")

    List<CfLogisticsTaskLog> selectDeliverListByQuery(CfLogisticsTaskLogQuery cfLogisticsTaskLogQuery);

    @Select(value = """
<script>

    update cf_logistics_task_log set queue_index=queue_index+(${queueIndexChangeValue})
    <trim prefix="WHERE" prefixOverrides="and" >
      <if test="id!=null">
        and id = #{id,jdbcType=BIGINT}
      </if>
      <if test="taskId!=null">
        and task_id = #{taskId,jdbcType=BIGINT}
      </if>
      <if test="pid!=null">
        and pid = #{pid,jdbcType=BIGINT}
      </if>
      <if test="deliverUid!=null">
        and deliver_uid = #{deliverUid,jdbcType=VARCHAR}
      </if>
      <if test="checkerUid!=null">
        and checker_uid = #{checkerUid,jdbcType=VARCHAR}
      </if>
      <if test="taskLogStatus!=null">
        and task_log_status = #{taskLogStatus,jdbcType=TINYINT}
      </if>
      <if test="numberPlate!=null">
        and number_plate = #{numberPlate,jdbcType=VARCHAR}
      </if>
      <if test="deliveryNoteCode!=null">
        and delivery_note_code = #{deliveryNoteCode,jdbcType=VARCHAR}
      </if>
      <if test="itemNumber!=null">
        and item_number = #{itemNumber,jdbcType=VARCHAR}
      </if>
      <if test="category!=null">
        and category = #{category,jdbcType=VARCHAR}
      </if>
      <if test="logisticsStorehouseId!=null">
        and logistics_storehouse_id = #{logisticsStorehouseId,jdbcType=BIGINT}
      </if>
      <if test="emergencyLevel!=null">
        and emergency_level = #{emergencyLevel,jdbcType=TINYINT}
      </if>
      <if test="queuingAreaId!=null">
        and queuing_area_id = #{queuingAreaId,jdbcType=BIGINT}
      </if>
      <if test="logisticsStorehouseIds!=null">
        and logistics_storehouse_id in
        <foreach item="item" collection="logisticsStorehouseIds" separator="," open="(" close=")" index="">
          #{item,jdbcType=BIGINT}
        </foreach>
      </if>
      <if test="logisticsPlatformId!=null">
        and logistics_platform_id = #{logisticsPlatformId,jdbcType=BIGINT}
      </if>
      <if test="notifyDriverTime!=null">
        and notify_driver_time = #{notifyDriverTime,jdbcType=BIGINT}
      </if>
      <if test="minNotifyDriverTime!=null">
        and notify_driver_time <![CDATA[ >= ]]> #{minNotifyDriverTime,jdbcType=BIGINT}
      </if>
      <if test="maxNotifyDriverTime!=null">
        and notify_driver_time <![CDATA[ <= ]]> #{maxNotifyDriverTime,jdbcType=BIGINT}
      </if>
      <if test="minQueueIndex!=null">
        and queue_index <![CDATA[ >= ]]> #{minQueueIndex,jdbcType=SMALLINT}
      </if>
      <if test="maxQueueIndex!=null">
        and queue_index <![CDATA[ <= ]]> #{maxQueueIndex,jdbcType=SMALLINT}
      </if>
    </trim>
    <if test="orderBy!=null">
      order by #{orderBy,jdbcType=VARCHAR}
    </if>
    <if test="page!=null and size !=null">
      limit ${(page-1)*size},${size}
    </if>
  
</script>

    """)

    Integer increaseQueueIndex(CfLogisticsTaskLogQuery cfLogisticsTaskLogQuery);
}
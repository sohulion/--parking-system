package com.cf.carpark.service.impl;



import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.cf.carpark.dao.mapper.CfCarParkDeviceMapper;
import com.cf.carpark.device.camera.HuaXia.HuaXiaResponse;
import com.cf.carpark.device.camera.ZhenShi.SeriaDataUtils;
import com.cf.carpark.device.camera.ZhenShiResponse911202002050;
import com.cf.carpark.device.led.PlayRule;
import com.cf.carpark.domain.CfCarParkDevice;
import com.cf.carpark.domain.CfCarParkDeviceLinkUser;
import com.cf.carpark.domain.request.CfCarParkDeviceLinkUserQuery;
import com.cf.carpark.domain.request.CfCarParkDeviceQuery;
import com.cf.carpark.domain.type.DeviceBrand;
import com.cf.carpark.service.CfCarParkDeviceLinkUserService;
import com.cf.carpark.service.CfCarParkDeviceService;
import com.cf.carpark.service.CfCarParkUseLogService;
import com.cf.carpark.service.IMqttDataService;
import com.cf.carpark.service.core.cache.ClientCache;
import com.cf.carpark.service.core.dto.ClientDTO;
import com.cf.carpark.service.mqtt.handler.MqttHandler;
import com.cf.carpark.service.socket.CfGroundLockClient;
import com.cf.chat.domain.CfUserMessage;
import com.cf.chat.service.CfUserMessageService;
import com.cf.framework.domain.carpark.response.CarParkCode;
import com.cf.framework.domain.charging.response.ChargingCode;
import com.cf.framework.domain.response.CommonCode;
import com.cf.framework.exception.ExceptionCast;
import com.cf.framework.utils.DateUtil;
import com.cf.framework.utils.DbUtils;
import com.cf.framework.utils.IdWorker;
import com.github.pagehelper.PageHelper;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.websocketx.TextWebSocketFrame;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.apache.dubbo.config.annotation.DubboService;
import org.apache.dubbo.config.spring.ReferenceBean;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.transaction.annotation.Transactional;

import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/**
 * 硬件管理服务
 *
 * @ClassName CfCarParkDeviceServiceImpl
 * @Author 隔壁小王子 981011512@qq.com
 * @Date 2026/11/23 17:34
 * @Version 1.0
 **/
@DubboService(version = "1.0.0", loadbalance = "roundrobin")
@Transactional
public class CfCarParkDeviceServiceImpl implements CfCarParkDeviceService, ApplicationContextAware {

    // 用户保存用户id与通道的Map对象
    public static Map<String, CfGroundLockClient> groundLockClientMap = new HashMap<>();

    public static final String DEVICE_LINK_IP = "ground_lock_link_ip_";

    @Autowired
    private CfCarParkDeviceMapper cfCarParkDeviceMapper;
    @Autowired
    private IdWorker idWorker;
    @Autowired
    private CfCarParkDeviceLinkUserService cfCarParkDeviceLinkUserService;
    @DubboReference(version = "1.0.0", retries = 0, timeout = 5000, check = false)
    private CfUserMessageService cfUserMessageService;
    @Autowired
    private StringRedisTemplate redisTemplate;
    @Autowired
    private CfCarParkUseLogService cfCarParkUseLogService;
    @Autowired
    private IMqttDataService iMqttDataService;

    public static ApplicationContext applicationContext;

    @Override
    public CfCarParkDevice findById(String id) {
        return cfCarParkDeviceMapper.selectById(id);
    }

    @Override
    public CfCarParkDevice findById(String id, Boolean expectEmpty) {
        CfCarParkDevice cfCarParkDevice = findById(id);
        if(expectEmpty && cfCarParkDevice!=null){
            ExceptionCast.cast(CommonCode.DUPLICATE_DATA);
        }
        if(!expectEmpty && cfCarParkDevice==null){
            System.out.println("未找到指定设备数据，传入数据id为："+id);
            ExceptionCast.cast(CommonCode.NO_MORE_DATAS);
        }
        return cfCarParkDevice;
    }

    @Override
    public CfCarParkDevice findByCode(String barCode, Boolean expectEmpty) {
        QueryWrapper<CfCarParkDevice> cfCarParkDeviceExample = Wrappers.query();
        QueryWrapper<CfCarParkDevice> criteria = cfCarParkDeviceExample;
        criteria.eq("bar_code", barCode);
        List<CfCarParkDevice> cfCarParkDevices = cfCarParkDeviceMapper.selectList(cfCarParkDeviceExample);
        if(expectEmpty && cfCarParkDevices.size()>0){
            ExceptionCast.cast(CommonCode.DUPLICATE_DATA);
        }
        if(!expectEmpty && cfCarParkDevices.size()==0){
            ExceptionCast.cast(CommonCode.NO_MORE_DATAS);
        }
        return cfCarParkDevices.get(0);
    }

    @Override
    public List<CfCarParkDevice> selectListByCondition(Map<String, Map<String, Object>> conditions, Map<String, String> allowFiledsMap, List<String> allowFileds) {
        String sql = "SELECT cpdv.*,cp.id cp_id,cp.name cp_name,cp.image cp_image,cp.position_x cp_position_x,cp.position_y cp_position_y," +
                "cp.start_business_hours cp_start_business_hours,cp.end_business_hours cp_end_business_hours,cp.parking_space_number cp_parking_space_number," +
                "cp.used_parking_space_number cp_used_parking_space_number,cp.address cp_address,cp.phone cp_phone,cp.landline cp_landline,cp.status cp_status," +
                "cp.country_id cp_country_id,cp.province_id cp_province_id,cp.state_or_city_id cp_state_or_city_id,cp.zone_or_county_id cp_zone_or_county_id," +
                "cp.township_id cp_township_id,cp.free_time cp_free_time,cp.score cp_score,cp.number_of_comments cp_number_of_comments,cp.fee_upper_limit cp_fee_upper_limit," +
                "cp.unit_duration cp_unit_duration," +
                "cpck.id cpck_id,cpck.name cpck_name,cpck.car_park_id cpck_car_park_id,cpck.position_x cpck_position_x,cpck.position_y cpck_position_y," +
                "cpck.position_describe cpck_position_describe,cpck.floor cpck_floor,cpck.mode cpck_mode,cpck.status cpck_status " +
                "FROM cf_car_park_device cpdv " +
                "LEFT JOIN cf_car_park cp ON(cpdv.car_park_id=cp.id) " +
                "LEFT JOIN cf_car_park_checkpoint cpck ON(cpdv.checkpoint_id=cpck.id)";
        sql = DbUtils.makeQuery(conditions, allowFiledsMap, allowFileds, sql, false);
        return cfCarParkDeviceMapper.selectListByCondition(sql);
    }

    @Override
    public Integer selectListByConditionCounts(Map<String, Map<String, Object>> conditions, Map<String, String> allowFiledsMap, List<String> allowFileds) {
        String sql = "SELECT count(*) FROM cf_car_park_device cpdv";
        sql = DbUtils.makeQuery(conditions, allowFiledsMap, allowFileds, sql, false);
        return cfCarParkDeviceMapper.selectListByConditionCounts(sql);
    }

    @Override
    public CfCarParkDevice add(CfCarParkDevice cfCarParkDevice) {
        cfCarParkDevice.setId(idWorker.nextId());
        if(StringUtils.isEmpty(cfCarParkDevice.getPlayContents())){
            cfCarParkDevice.setPlayContents("{\"approach\":{\"textPlay\":{\"1\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"green\",\"inMode\":\"right_to_left\",\"outMode\":\"right_to_left\",\"status\":0,\"serialChannel\":0},\"2\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"yellow\",\"inMode\":\"buttom_to_top\",\"outMode\":\"buttom_to_top\",\"status\":0,\"serialChannel\":0},\"3\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"red\",\"inMode\":\"top_to_buttom\",\"outMode\":\"top_to_buttom\",\"status\":0,\"serialChannel\":0},\"4\":{\"type\":\"plaintext\",\"value\":\"欢迎光临,请减速慢行\",\"color\":\"green\",\"inMode\":\"right_to_left\",\"outMode\":\"right_to_left\",\"status\":1,\"serialChannel\":0}},\"voicePlay\":{\"1\":{\"value\":\"\",\"playMode\":\"only_add\",\"status\":0,\"serialChannel\":0,\"type\":\"plaintext\"},\"2\":{\"value\":\"\",\"playMode\":\"only_add\",\"status\":0,\"serialChannel\":0,\"type\":\"plaintext\"},\"3\":{\"value\":\"\",\"playMode\":\"add_and_play\",\"status\":0,\"serialChannel\":0,\"type\":\"plaintext\"}},\"imagePlay\":\"\",\"videoPlay\":\"\",\"deviceModel\":\"miu_new\"},\"freeOut\":{\"textPlay\":{\"1\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"green\",\"inMode\":\"right_to_left\",\"outMode\":\"right_to_left\",\"status\":0,\"serialChannel\":0},\"2\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"yellow\",\"inMode\":\"buttom_to_top\",\"outMode\":\"buttom_to_top\",\"status\":0,\"serialChannel\":0},\"3\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"red\",\"inMode\":\"top_to_buttom\",\"outMode\":\"top_to_buttom\",\"status\":0,\"serialChannel\":0},\"4\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"green\",\"inMode\":\"right_to_left\",\"outMode\":\"right_to_left\",\"status\":0,\"serialChannel\":0}},\"voicePlay\":{\"1\":{\"value\":\"\",\"playMode\":\"only_add\",\"status\":0,\"serialChannel\":0,\"type\":\"plaintext\"},\"2\":{\"value\":\"\",\"playMode\":\"only_add\",\"status\":0,\"serialChannel\":0,\"type\":\"plaintext\"},\"3\":{\"value\":\"\",\"playMode\":\"add_and_play\",\"status\":0,\"serialChannel\":0,\"type\":\"plaintext\"}},\"imagePlay\":\"\",\"videoPlay\":\"\",\"deviceModel\":\"miu_new\"},\"payOut\":{\"textPlay\":{\"1\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"green\",\"inMode\":\"right_to_left\",\"outMode\":\"right_to_left\",\"status\":0,\"serialChannel\":0},\"2\":{\"type\":\"fee\",\"value\":\"请缴费{$fee}元\",\"color\":\"red\",\"inMode\":\"right_to_left\",\"outMode\":\"right_to_left\",\"status\":0,\"serialChannel\":0},\"3\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"yellow\",\"inMode\":\"buttom_to_top\",\"outMode\":\"buttom_to_top\",\"status\":0,\"serialChannel\":0},\"4\":{\"type\":\"duration\",\"value\":\"停车时长{$duration}\",\"color\":\"green\",\"inMode\":\"right_to_left\",\"outMode\":\"right_to_left\",\"status\":0,\"serialChannel\":0}},\"voicePlay\":{\"1\":{\"value\":\"\",\"playMode\":\"only_add\",\"status\":0,\"serialChannel\":0,\"type\":\"plaintext\"},\"2\":{\"value\":\"\",\"playMode\":\"only_add\",\"status\":0,\"serialChannel\":0,\"type\":\"plaintext\"},\"3\":{\"value\":\"请缴费{$fee}元\",\"playMode\":\"add_and_play\",\"status\":0,\"serialChannel\":0,\"type\":\"fee\"}},\"imagePlay\":\"\",\"videoPlay\":\"\",\"deviceModel\":\"miu_new\"},\"abnormalOut\":{\"textPlay\":{\"1\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"green\",\"inMode\":\"right_to_left\",\"outMode\":\"right_to_left\",\"status\":0,\"serialChannel\":0},\"2\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"yellow\",\"inMode\":\"buttom_to_top\",\"outMode\":\"buttom_to_top\",\"status\":0,\"serialChannel\":0},\"3\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"red\",\"inMode\":\"top_to_buttom\",\"outMode\":\"top_to_buttom\",\"status\":0,\"serialChannel\":0},\"4\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"green\",\"inMode\":\"right_to_left\",\"outMode\":\"right_to_left\",\"status\":0,\"serialChannel\":0}},\"voicePlay\":{\"1\":{\"value\":\"\",\"playMode\":\"only_add\",\"status\":0,\"serialChannel\":0,\"type\":\"plaintext\"},\"2\":{\"value\":\"\",\"playMode\":\"only_add\",\"status\":0,\"serialChannel\":0,\"type\":\"plaintext\"},\"3\":{\"value\":\"\",\"playMode\":\"add_and_play\",\"status\":0,\"serialChannel\":0,\"type\":\"plaintext\"}},\"imagePlay\":\"\",\"videoPlay\":\"\",\"deviceModel\":\"miu_new\"}}");
        }
        if(cfCarParkDevice.getNoticed()==null){
            cfCarParkDevice.setNoticed((byte)0);
        }
        cfCarParkDeviceMapper.insert(cfCarParkDevice);
        return cfCarParkDevice;
    }

    @Override
    public Integer delete(String id) {
        return cfCarParkDeviceMapper.deleteById(id);
    }

    @Override
    public Integer deleteByQuery(CfCarParkDeviceQuery cfCarParkDeviceQuery) {
        return cfCarParkDeviceMapper.delete(getExampleByQuery(cfCarParkDeviceQuery));
    }

    @Override
    public CfCarParkDevice update(CfCarParkDevice cfCarParkDevice) {
        if(StringUtils.isEmpty(cfCarParkDevice.getPlayContents())){
            cfCarParkDevice.setPlayContents("{\"approach\":{\"textPlay\":{\"1\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"green\",\"inMode\":\"right_to_left\",\"outMode\":\"right_to_left\",\"status\":0,\"serialChannel\":0},\"2\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"yellow\",\"inMode\":\"buttom_to_top\",\"outMode\":\"buttom_to_top\",\"status\":0,\"serialChannel\":0},\"3\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"red\",\"inMode\":\"top_to_buttom\",\"outMode\":\"top_to_buttom\",\"status\":0,\"serialChannel\":0},\"4\":{\"type\":\"plaintext\",\"value\":\"欢迎光临,请减速慢行\",\"color\":\"green\",\"inMode\":\"right_to_left\",\"outMode\":\"right_to_left\",\"status\":1,\"serialChannel\":0}},\"voicePlay\":{\"1\":{\"value\":\"\",\"playMode\":\"only_add\",\"status\":0,\"serialChannel\":0,\"type\":\"plaintext\"},\"2\":{\"value\":\"\",\"playMode\":\"only_add\",\"status\":0,\"serialChannel\":0,\"type\":\"plaintext\"},\"3\":{\"value\":\"\",\"playMode\":\"add_and_play\",\"status\":0,\"serialChannel\":0,\"type\":\"plaintext\"}},\"imagePlay\":\"\",\"videoPlay\":\"\",\"deviceModel\":\"miu_new\"},\"freeOut\":{\"textPlay\":{\"1\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"green\",\"inMode\":\"right_to_left\",\"outMode\":\"right_to_left\",\"status\":0,\"serialChannel\":0},\"2\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"yellow\",\"inMode\":\"buttom_to_top\",\"outMode\":\"buttom_to_top\",\"status\":0,\"serialChannel\":0},\"3\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"red\",\"inMode\":\"top_to_buttom\",\"outMode\":\"top_to_buttom\",\"status\":0,\"serialChannel\":0},\"4\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"green\",\"inMode\":\"right_to_left\",\"outMode\":\"right_to_left\",\"status\":0,\"serialChannel\":0}},\"voicePlay\":{\"1\":{\"value\":\"\",\"playMode\":\"only_add\",\"status\":0,\"serialChannel\":0,\"type\":\"plaintext\"},\"2\":{\"value\":\"\",\"playMode\":\"only_add\",\"status\":0,\"serialChannel\":0,\"type\":\"plaintext\"},\"3\":{\"value\":\"\",\"playMode\":\"add_and_play\",\"status\":0,\"serialChannel\":0,\"type\":\"plaintext\"}},\"imagePlay\":\"\",\"videoPlay\":\"\",\"deviceModel\":\"miu_new\"},\"payOut\":{\"textPlay\":{\"1\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"green\",\"inMode\":\"right_to_left\",\"outMode\":\"right_to_left\",\"status\":0,\"serialChannel\":0},\"2\":{\"type\":\"fee\",\"value\":\"请缴费{$fee}元\",\"color\":\"red\",\"inMode\":\"right_to_left\",\"outMode\":\"right_to_left\",\"status\":0,\"serialChannel\":0},\"3\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"yellow\",\"inMode\":\"buttom_to_top\",\"outMode\":\"buttom_to_top\",\"status\":0,\"serialChannel\":0},\"4\":{\"type\":\"duration\",\"value\":\"停车时长{$duration}\",\"color\":\"green\",\"inMode\":\"right_to_left\",\"outMode\":\"right_to_left\",\"status\":0,\"serialChannel\":0}},\"voicePlay\":{\"1\":{\"value\":\"\",\"playMode\":\"only_add\",\"status\":0,\"serialChannel\":0,\"type\":\"plaintext\"},\"2\":{\"value\":\"\",\"playMode\":\"only_add\",\"status\":0,\"serialChannel\":0,\"type\":\"plaintext\"},\"3\":{\"value\":\"请缴费{$fee}元\",\"playMode\":\"add_and_play\",\"status\":0,\"serialChannel\":0,\"type\":\"fee\"}},\"imagePlay\":\"\",\"videoPlay\":\"\",\"deviceModel\":\"miu_new\"},\"abnormalOut\":{\"textPlay\":{\"1\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"green\",\"inMode\":\"right_to_left\",\"outMode\":\"right_to_left\",\"status\":0,\"serialChannel\":0},\"2\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"yellow\",\"inMode\":\"buttom_to_top\",\"outMode\":\"buttom_to_top\",\"status\":0,\"serialChannel\":0},\"3\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"red\",\"inMode\":\"top_to_buttom\",\"outMode\":\"top_to_buttom\",\"status\":0,\"serialChannel\":0},\"4\":{\"type\":\"plaintext\",\"value\":\"\",\"color\":\"green\",\"inMode\":\"right_to_left\",\"outMode\":\"right_to_left\",\"status\":0,\"serialChannel\":0}},\"voicePlay\":{\"1\":{\"value\":\"\",\"playMode\":\"only_add\",\"status\":0,\"serialChannel\":0,\"type\":\"plaintext\"},\"2\":{\"value\":\"\",\"playMode\":\"only_add\",\"status\":0,\"serialChannel\":0,\"type\":\"plaintext\"},\"3\":{\"value\":\"\",\"playMode\":\"add_and_play\",\"status\":0,\"serialChannel\":0,\"type\":\"plaintext\"}},\"imagePlay\":\"\",\"videoPlay\":\"\",\"deviceModel\":\"miu_new\"}}");
        }
        cfCarParkDeviceMapper.updateById(cfCarParkDevice);
        return cfCarParkDevice;
    }

    @Override
    public CfCarParkDevice updateByPrimaryKeySelective(CfCarParkDevice cfCarParkDevice) {
        cfCarParkDeviceMapper.updateById(cfCarParkDevice);
        return cfCarParkDevice;
    }

    @Override
    public Integer updateByQuery(CfCarParkDevice cfCarParkDevice, CfCarParkDeviceQuery cfCarParkDeviceQuery) {
        return cfCarParkDeviceMapper.update(cfCarParkDevice, getExampleByQuery(cfCarParkDeviceQuery));
    }

    @Override
    public QueryWrapper<CfCarParkDevice> getExampleByQuery(CfCarParkDeviceQuery cfCarParkDeviceQuery) {
        QueryWrapper<CfCarParkDevice> cfCarParkDeviceExample = Wrappers.query();
        QueryWrapper<CfCarParkDevice> criteria = cfCarParkDeviceExample;
        if(cfCarParkDeviceQuery.getIds()!=null && cfCarParkDeviceQuery.getIds().size()>0){
            criteria.in("id", cfCarParkDeviceQuery.getIds());
        }
        if(cfCarParkDeviceQuery.getCarParkId()!=null){
            criteria.eq("car_park_id", cfCarParkDeviceQuery.getCarParkId());
        }
        if(cfCarParkDeviceQuery.getBarCode()!=null){
            criteria.eq("bar_code", cfCarParkDeviceQuery.getBarCode());
        }
        if(cfCarParkDeviceQuery.getBarCodes()!=null && cfCarParkDeviceQuery.getBarCodes().size()>0){
            criteria.in("bar_code", cfCarParkDeviceQuery.getBarCodes());
        }
        if(cfCarParkDeviceQuery.getNoticed()!=null){
            criteria.eq("noticed", cfCarParkDeviceQuery.getNoticed());
        }
        if(cfCarParkDeviceQuery.getModel()!=null){
            criteria.eq("model", cfCarParkDeviceQuery.getModel());
        }
        if(cfCarParkDeviceQuery.getBrand()!=null){
            criteria.eq("brand", cfCarParkDeviceQuery.getBrand());
        }
        if(cfCarParkDeviceQuery.getStatus()!=null){
            criteria.eq("status", cfCarParkDeviceQuery.getStatus());
        }
        if(cfCarParkDeviceQuery.getMinLastOnlineTime()!=null){
            criteria.ge("last_online_time", cfCarParkDeviceQuery.getMinLastOnlineTime());
        }
        if(cfCarParkDeviceQuery.getMaxLastOnlineTime()!=null){
            criteria.le("last_online_time", cfCarParkDeviceQuery.getMaxLastOnlineTime());
        }
        if(StringUtils.isNotEmpty(cfCarParkDeviceQuery.getLinkMode())){
            criteria.eq("link_mode", cfCarParkDeviceQuery.getLinkMode());
        }
        if(cfCarParkDeviceQuery.getType()!=null){
            criteria.eq("type", cfCarParkDeviceQuery.getType());
        }
        if(StringUtils.isNotEmpty(cfCarParkDeviceQuery.getCheckpointId())){
            criteria.eq("checkpoint_id", cfCarParkDeviceQuery.getCheckpointId());
        }
        if(cfCarParkDeviceQuery.getCheckpointIds()!=null && cfCarParkDeviceQuery.getCheckpointIds().size()>0){
            criteria.in("checkpoint_id", cfCarParkDeviceQuery.getCheckpointIds());
        }
        if(StringUtils.isNotEmpty(cfCarParkDeviceQuery.getProductId())){
            criteria.eq("product_id", cfCarParkDeviceQuery.getProductId());
        }
        if(cfCarParkDeviceQuery.getDirection()!=null){
            criteria.eq("direction", cfCarParkDeviceQuery.getDirection());
        }
        if(cfCarParkDeviceQuery.getUsername()!=null){
            criteria.eq("username", cfCarParkDeviceQuery.getUsername());
        }
        if(cfCarParkDeviceQuery.getPassword()!=null){
            criteria.eq("password", cfCarParkDeviceQuery.getPassword());
        }
        if(cfCarParkDeviceQuery.getMacAddress()!=null){
            criteria.eq("mac_address", cfCarParkDeviceQuery.getMacAddress());
        }
        if(cfCarParkDeviceQuery.getDeviceNo()!=null){
            criteria.eq("device_no", cfCarParkDeviceQuery.getDeviceNo());
        }
        if(StringUtils.isNotEmpty(cfCarParkDeviceQuery.getOrderBy())){
            cfCarParkDeviceExample.last("order by " + cfCarParkDeviceQuery.getOrderBy());
        }
        if(cfCarParkDeviceQuery.getPage()!=null && cfCarParkDeviceQuery.getSize()!=null){
            PageHelper.startPage(cfCarParkDeviceQuery.getPage(), cfCarParkDeviceQuery.getSize());
        }
        return cfCarParkDeviceExample;
    }

    @Override
    public List<CfCarParkDevice> getListByQuery(CfCarParkDeviceQuery cfCarParkDeviceQuery) {
        return cfCarParkDeviceMapper.selectList(getExampleByQuery(cfCarParkDeviceQuery));
    }

    @Override
    public Integer countByQuery(CfCarParkDeviceQuery cfCarParkDeviceQuery) {
        cfCarParkDeviceQuery.setPage(null);
        return cfCarParkDeviceMapper.selectCount(getExampleByQuery(cfCarParkDeviceQuery)).intValue();
    }

    @Override
    public void updateLastOnLineTime(String deviceSerialNumber) {
        //先查出旧数据
        QueryWrapper<CfCarParkDevice> cfCarParkDeviceExample = Wrappers.query();
        QueryWrapper<CfCarParkDevice> criteria = cfCarParkDeviceExample;
        criteria.eq("bar_code", deviceSerialNumber);
        List<CfCarParkDevice> carParkDevices = cfCarParkDeviceMapper.selectList(cfCarParkDeviceExample);
        //实时更新数据
        CfCarParkDevice carParkDevice = new CfCarParkDevice();
        carParkDevice.setLastOnlineTime(System.currentTimeMillis());
        carParkDevice.setNoticed((byte)0);
        CfCarParkDeviceQuery carParkDeviceQuery = new CfCarParkDeviceQuery();
        carParkDeviceQuery.setBarCode(deviceSerialNumber);
        updateByQuery(carParkDevice, carParkDeviceQuery);
        //判断是否满足条件通知设备已恢复正常
        if(carParkDevices!=null && carParkDevices.size()>0 && carParkDevices.get(0).getNoticed()==(byte)1 && (System.currentTimeMillis()-carParkDevices.get(0).getLastOnlineTime()>=5000)){
            //通知相关管理员该设备已恢复正常状态
            List<CfCarParkDevice> cfCarParkDevices = getListByQuery(carParkDeviceQuery);
            if(cfCarParkDevices!=null && cfCarParkDevices.size()>0){
                sendMessage(cfCarParkDevices, "设备上线通知", "您序列号为"+deviceSerialNumber+"设备网络已恢复正常，您可以点击详情查看具体信息，同时建议您关注线下设备情况", false);
            }
        }

    }

    @Override
    public void monitorDeviceStatus() {
        if(ClientCache.channels.size()>0){
            CfCarParkDeviceQuery cfCarParkDeviceQuery = new CfCarParkDeviceQuery();
            cfCarParkDeviceQuery.setNoticed((byte)0);
            cfCarParkDeviceQuery.setBarCodes(new ArrayList<>());
            ConcurrentHashMap<String, ClientDTO> channels = ClientCache.channels;
            long currentTimeMillis = System.currentTimeMillis();
            List<Channel> offLineChanell = new ArrayList<>();
            for (Map.Entry<String, ClientDTO> channelEntry: channels.entrySet()) {
                ClientDTO clientDTO = channelEntry.getValue();
                //3分钟内没数据上传或者心跳，表示已经断线
                if(clientDTO.getLastOnLineTime()!=null && currentTimeMillis-clientDTO.getLastOnLineTime()>180000){
                    //标记掉线设备
                    offLineChanell.add(clientDTO.getChannel());
                    cfCarParkDeviceQuery.getBarCodes().add(channelEntry.getValue().getFlagKey());
                    System.out.println(DateUtil.stampToDate(currentTimeMillis,"yyyy-MM-dd HH:mm:ss") +"设备掉线："+channelEntry.getValue().getFlagKey());
                    break;
                }
            }
            if(offLineChanell.size()>0){
                for(Channel channel: offLineChanell){
                    MqttHandler.removeClient(channel);
                }
                List<CfCarParkDevice> cfCarParkDevices = getListByQuery(cfCarParkDeviceQuery);
                if(cfCarParkDevices!=null && cfCarParkDevices.size()>0){
                    sendMessage(cfCarParkDevices, "设备掉线通知", "您有新增掉线的设备，请点击详情查看和及时处理", true);
                }
            }

        }
    }

    private void sendMessage(List<CfCarParkDevice> cfCarParkDevices, String messageTitle, String messageContents, boolean remarkNoticed){
        List<String> deviceIds = new ArrayList<>();
        if(cfCarParkDevices!=null && cfCarParkDevices.size()>0){
            for (CfCarParkDevice cfCarParkDevice: cfCarParkDevices){
                deviceIds.add(cfCarParkDevice.getId());
            }

            //查询通道的关联且允许通知的用户
            CfCarParkDeviceLinkUserQuery cfCarParkDeviceLinkUserQuery = new CfCarParkDeviceLinkUserQuery();
            cfCarParkDeviceLinkUserQuery.setDeviceIds(deviceIds);

            List<CfCarParkDeviceLinkUser> cfCarParkDeviceLinkUsers = cfCarParkDeviceLinkUserService.getListByQuery(cfCarParkDeviceLinkUserQuery);

            if(cfCarParkDeviceLinkUsers!=null && cfCarParkDeviceLinkUsers.size()>0){
                //开始给用户发送硬件掉线消息通知
                CfUserMessage cfUserMessage = new CfUserMessage();
                Map<String, Object> message = new HashMap<>();

                for(CfCarParkDeviceLinkUser cfCarParkDeviceLinkUser: cfCarParkDeviceLinkUsers){
                    message.put("title",messageTitle);
                    message.put("contents",messageContents);
                    message.put("data",cfCarParkDeviceLinkUser);
                    cfUserMessage.setFromUid("0");
                    cfUserMessage.setToUid(cfCarParkDeviceLinkUser.getUid());
                    cfUserMessage.setGroupId("");
                    cfUserMessage.setContents(JSONObject.toJSONString(message));
                    cfUserMessage.setType(2);
                    cfUserMessage.setIp("");
                    try {
                        cfUserMessageService.sendMessage(cfUserMessage);
                    } catch (Exception e){
                        e.printStackTrace();
                    }

                }

                //是否标记该设备已被通知
                if(remarkNoticed){
                    CfCarParkDevice carParkDevice = new CfCarParkDevice();
                    carParkDevice.setNoticed((byte)1);
                    CfCarParkDeviceQuery carParkDeviceQuery = new CfCarParkDeviceQuery();
                    carParkDeviceQuery.setIds(deviceIds);
                    updateByQuery(carParkDevice, carParkDeviceQuery);
                }
            }
        }
    }

    @Override
    public void handleLink(ChannelHandlerContext ctx, Object msg) throws Exception {
        try {
            ByteBuf buf = (ByteBuf) msg;
            byte[] data = new byte[buf.readableBytes()];
            buf.readBytes(data);
            String bytesToString = new String(data, StandardCharsets.ISO_8859_1);

            System.out.println("parking tcp data:"+bytesToString);

            if(bytesToString.indexOf("1ACF")==0){
                //地锁
                CfGroundLockClient cfGroundLockClient = new CfGroundLockClient();
                cfGroundLockClient.setChannel(ctx.channel());
                cfGroundLockClient.setDeviceId(bytesToString.substring(10,16));   //11-16
                cfGroundLockClient.setMessageId(bytesToString.substring(30,32));  //31-32
                cfGroundLockClient.setCommand(bytesToString.substring(4,6)); //5-6
                cfGroundLockClient.setStatus(Integer.parseInt(bytesToString.substring(18,20),16));    //19-20
                cfGroundLockClient.setVoltage(Integer.parseInt(bytesToString.substring(20,22),16));   //21-22
                cfGroundLockClient.setExceptionCode(Integer.parseInt(bytesToString.substring(22,24),16)); //23-24
                cfGroundLockClient.setLoRaSignalStrength(Integer.parseInt(bytesToString.substring(24,26),16)); //25-26
                cfGroundLockClient.setPercentageOfBatteryRemaining(new Float(Integer.parseInt(bytesToString.substring(26,28),16))); //27-28
                if(bytesToString.length()>32){
                    cfGroundLockClient.setBaffleLiftAngle(Integer.parseInt(bytesToString.substring(32,34),16)); //33-34
                }
                System.out.println("收集上来的地锁数据:"+cfGroundLockClient);

                CfGroundLockClient groundLockClient = groundLockClientMap.get(cfGroundLockClient.getDeviceId());
                if(groundLockClient==null || !groundLockClient.getChannel().id().asLongText().equals(ctx.channel().id().asLongText())){
                    groundLockClientMap.put(cfGroundLockClient.getDeviceId(), cfGroundLockClient);
                    groundLockClient = cfGroundLockClient;
                    //将设备在线设备ip记录到redis中去
                    redisTemplate.boundValueOps(CfCarParkDeviceServiceImpl.DEVICE_LINK_IP+cfGroundLockClient.getDeviceId()).set(InetAddress.getLocalHost().getHostAddress());
                    redisTemplate.expire(CfCarParkDeviceServiceImpl.DEVICE_LINK_IP+cfGroundLockClient.getDeviceId(),365, TimeUnit.DAYS);
                }

                //如果还未下发心跳周期设置，设置回复心跳周期
                if(!groundLockClient.getHeartbeatSetted()){
                    ByteBuf returnProtocolBuf = Unpooled.buffer();
                    String returnHexString = "12345678"+"EB90"+"00"+cfGroundLockClient.getDeviceId()+"F5"+"0B";
                    returnProtocolBuf.writeBytes(returnHexString.getBytes(StandardCharsets.ISO_8859_1));
                    ctx.channel().writeAndFlush(returnProtocolBuf);
                    System.out.println("心跳周期已设置:"+returnHexString);
                    groundLockClient.setHeartbeatSetted(true);
                }
            }
        } catch (Exception e){
            //调用此方法，避免没有调用release()方法，最终导致gc问题
            ctx.channel().writeAndFlush(new TextWebSocketFrame("FF"));
            throw e;
        }

    }

    @Override
    public void controlledLockUpAndDown(String action, String serialNumber) throws Exception {
        CfGroundLockClient groundLockClient = groundLockClientMap.get(serialNumber);
        try {
            //判断该设备是否在本机
            String deviceLinkIp = checkSameServer(serialNumber);
            if(StringUtils.isNotEmpty(deviceLinkIp)){
                String url = "dubbo://"+deviceLinkIp+":20890/com.cf.carpark.service.CfCarParkDeviceService?version=1.0.0";//更改不同的Dubbo服务暴露的ip地址&端口
                java.util.Map<String, Object> referenceParams = new java.util.HashMap<>();
                referenceParams.put("interface", CfCarParkDeviceService.class.getName());
                referenceParams.put("url", url);
                referenceParams.put("version", "1.0.0");
                ReferenceBean<CfCarParkDeviceService> referenceBean = new ReferenceBean<>(referenceParams);
                referenceBean.setApplicationContext(applicationContext);
                referenceBean.afterPropertiesSet();
                CfCarParkDeviceService cfCarParkDeviceService = referenceBean.getObject();
                cfCarParkDeviceService.controlledLockUpAndDown(action, serialNumber);
            }
            if(groundLockClient==null){
                ExceptionCast.cast(ChargingCode.DEVICE_OFFLINE);
            }

            String deviceAction = action.equals("up") ? "34" : "35";
            ByteBuf returnProtocolBuf = Unpooled.buffer();
            String returnHexString = "12345678"+"EB90"+"00"+groundLockClient.getDeviceId()+"02"+deviceAction;
            returnProtocolBuf.writeBytes(returnHexString.getBytes(StandardCharsets.ISO_8859_1));
            groundLockClient.getChannel().writeAndFlush(returnProtocolBuf);
            System.out.println("升降锁指令已下发:"+returnHexString);
        } catch (Exception e){
            //调用此方法，避免没有调用release()方法，最终导致gc问题
            if(groundLockClient!=null && groundLockClient.getChannel()!=null){
                groundLockClient.getChannel().writeAndFlush(new TextWebSocketFrame("FF"));
            }
            throw e;
        }


    }

    @Override
    public String checkSameServer(String serialNumber) throws Exception {
        CfGroundLockClient cfGroundLockClient = groundLockClientMap.get(serialNumber);
        if(cfGroundLockClient!=null){
            //说明该设备连接在本机
            return null;
        }
        String deviceLinkIp = redisTemplate.boundValueOps(CfCarParkDeviceServiceImpl.DEVICE_LINK_IP + serialNumber).get();
        if(StringUtils.isEmpty(deviceLinkIp)){
            //设备未注册到系统中
            ExceptionCast.cast(ChargingCode.DEVICE_OFFLINE);
        }
        if(InetAddress.getLocalHost().getHostAddress().equals(deviceLinkIp)){
            //说明设备的确已经掉线，不在任何服务器中连接
            return null;
        }
        return deviceLinkIp;

    }

    @Override
    public void setApplicationContext(ApplicationContext _applicationContext) throws BeansException {
        applicationContext = _applicationContext;
    }

    @Override
    public void publishLedAd(String serialNumber, List<String> adList, String validityPeriod) throws Exception {
        CfCarParkDevice cfCarParkDevice = findByCode(serialNumber, false);

        Object object = null;

        if(adList!=null && adList.size()>0){
            PlayRule playRule = null;
            int index = 0;
            for (String contents: adList){
                String showString = index==0 ? cfCarParkDevice.getPlayContents() : JSONObject.toJSONString(playRule);
                playRule = SeriaDataUtils.setSerialDataZhenshiMultiple(showString, SeriaDataUtils.APPROACH, contents, "text", "plaintext");
                index++;
            }
            if(cfCarParkDevice.getBrand().equals(DeviceBrand.ZHEN_SHI) || cfCarParkDevice.getBrand().equals(DeviceBrand.QIAN_YI)){
                //臻识/千熠
                ZhenShiResponse911202002050 zhenShiResponse911202002050 = new ZhenShiResponse911202002050();
                cfCarParkUseLogService.setCameraOpenOrClose(zhenShiResponse911202002050, "on");
                cfCarParkUseLogService.showByDeviceRows(playRule, cfCarParkDevice, SeriaDataUtils.APPROACH);
                SeriaDataUtils.setSerialDataZhenshiByPlayRule(zhenShiResponse911202002050, playRule, SeriaDataUtils.APPROACH,"permanent");
                SeriaDataUtils.showZhenShiAd(zhenShiResponse911202002050, "00","00");
                object = zhenShiResponse911202002050;
            }else if(cfCarParkDevice.getBrand().equals(DeviceBrand.HUA_XIA)){
                //华夏
                HuaXiaResponse huaXiaResponse = new HuaXiaResponse();
                cfCarParkUseLogService.setCameraOpenOrClose(huaXiaResponse, "off");
                SeriaDataUtils.setSerialDataHuaXiaByPlayRule(huaXiaResponse, playRule, SeriaDataUtils.APPROACH,validityPeriod);
                object = huaXiaResponse;
            }else if(cfCarParkDevice.getBrand().equals(DeviceBrand.HK) || cfCarParkDevice.getBrand().equals(DeviceBrand.DH)){
                //不做任何操作
            }else{
                ExceptionCast.cast(CarParkCode.BRAND_DEVICES_THAT_IS_NOT_CURRENTLY_SUPPORTED);
            }
            iMqttDataService.pushTopics(serialNumber, JSON.toJSONString(object),"/device/" + serialNumber + "/command");
        }
    }
}

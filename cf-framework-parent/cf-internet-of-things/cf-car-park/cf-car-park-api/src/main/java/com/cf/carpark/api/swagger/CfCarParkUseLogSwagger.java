package com.cf.carpark.api.swagger;

import com.cf.carpark.domain.request.CfCarParkUseLogForm;
import com.cf.carpark.domain.request.CfCarParkUseLogQuery;
import com.cf.framework.domain.response.ResponseResult;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;

@Tag(name = "停车记录管理")
public interface CfCarParkUseLogSwagger {

    public String getHttpData(HttpServletRequest httpServletRequest) throws Exception;

    @Operation(summary = "添加记录")
    @Parameters({
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "contents", description = "推送内容", required = false, in = ParameterIn.QUERY),
            @Parameter(name = "deviceBrand", description = "硬件品牌", required = false, in = ParameterIn.QUERY)
    })
    public Object add(HttpServletRequest httpServletRequest, HttpServletResponse response, String contents, String deviceBrand) throws Exception;

    @Operation(summary = "获取停车记录")
    @Parameters({
//            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult getCarParkUseLogList(CfCarParkUseLogQuery cfCarParkUseLogQuery) throws Exception;

    @Operation(summary = "轮询监听")
    @Parameters({
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "deviceBrand", description = "硬件品牌", required = true, in = ParameterIn.QUERY)
    })
    public Object pollingMonitoring(HttpServletRequest httpServletRequest, String deviceBrand) throws Exception;

    @Operation(summary = "申请通行(无牌或无法识别车牌)")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "direction", description = "方向(in/out)", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "checkPointId", description = "关卡id", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "type", description = "放行类型(1-正常放行/2-异常放行)", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "deviceNo", description = "设备编号", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult applyForAccess(
        @Pattern(regexp = "^(in|out){1}$", message = "请提供方向in/out")
         String direction,
        @NotEmpty(message = "请提供关卡id")
         String checkPointId,
        @Min(value = 1, message = "1-正常放行/2-异常放行")
        @Max(value = 2, message = "1-正常放行/2-异常放行")
                byte type,
        String deviceNo
        ) throws Exception;

    @Operation(summary = "预订车位")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult subscribeParkingSpace(HttpServletRequest httpServletRequest, CfCarParkUseLogForm cfCarParkUseLogForm) throws Exception;

    @Operation(summary = "获取指定出口关卡最新的车牌识别记录")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult getLastCarParkUseLogList(CfCarParkUseLogQuery cfCarParkUseLogQuery) throws Exception;

    @Operation(summary = "测试建行扫码扣款支付")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "cfCarParkUseLogId", description = "停车记录id", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "numberPlate", description = "车牌号", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult ccbPayTest(String cfCarParkUseLogId, String numberPlate) throws Exception;

    @Operation(summary = "人工主动上报停车记录(断电断网  人工手机一键快捷补录停车数据)")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "carParkCheckPointId", description = "通道(出入口)id", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "time", description = "进入或进出时间", required = false, in = ParameterIn.QUERY),
            @Parameter(name = "platform", description = "文件服务平台(默认ali_oss)", required = false, in = ParameterIn.QUERY)
    })
    ResponseResult manuallyUpload(MultipartFile file, String carParkCheckPointId, Long time, String platform) throws Exception;
}

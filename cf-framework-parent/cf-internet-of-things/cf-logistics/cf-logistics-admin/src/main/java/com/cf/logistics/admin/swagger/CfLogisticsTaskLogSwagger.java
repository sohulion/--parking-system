package com.cf.logistics.admin.swagger;

import com.cf.framework.domain.response.ResponseResult;
import com.cf.logistics.domain.request.CfLogisticsTaskLogForm;
import com.cf.logistics.domain.request.CfLogisticsTaskLogQuery;
import com.cf.logistics.domain.request.ReserveParams;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

@Tag(name = "物流任务预约管理")
public interface CfLogisticsTaskLogSwagger {

    @Operation(summary = "添加物流任务预约")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
    })
    public ResponseResult add(CfLogisticsTaskLogForm cfLogisticsTaskLogForm) throws Exception;

    @Operation(summary = "更新物流任务预约")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult update(CfLogisticsTaskLogForm cfLogisticsTaskLogForm) throws Exception;

    @Operation(summary = "删除物流任务预约")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "id", description = "物流任务预约id", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult delete(Long id) throws Exception;

    @Operation(summary = "根据Query条件查询数据")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult selectListByQuery(CfLogisticsTaskLogQuery cfLogisticsTaskLogQuery) throws Exception;

    @Operation(summary = "根据Query条件查询数据(含驾驶证)")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult selectDeliverListByQuery(CfLogisticsTaskLogQuery cfLogisticsTaskLogQuery) throws Exception;

    @Operation(summary = "获取用户数据证件数据")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "taskLogId", description = "预约记录id", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult getUserIdentityInformaiton(Long taskLogId) throws Exception;

    @Operation(summary = "通过记录id获取任务详情和司机信息")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "taskLogId", description = "预约记录id", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult getLogInfoAndUserIdentityInformaiton(Long taskLogId) throws Exception;

    @Operation(summary = "代人预约")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult helpOthersMakeAnAppointment(CfLogisticsTaskLogForm cfLogisticsTaskLogForm) throws Exception;

    @Operation(summary = "取消预约")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "taskLogId", description = "任务预约记录id", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult cancelAppointment(Long taskLogId) throws Exception;

    @Operation(summary = "预约任务更换司机")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult taskUseLogChangeDriver(ReserveParams reserveParams) throws Exception;

    @Operation(summary = "物流任务货物核对")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "taskLogId", description = "预约记录id", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult cargoCheck(Long taskLogId) throws Exception;

    @Operation(summary = "确认车辆入库")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "taskLogId", description = "预约记录id", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult confirmVehicleStorage(Long taskLogId) throws Exception;

    @Operation(summary = "通过手机号查看指定用户是否存在并且身份证和驾驶证是否正常")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "phone", description = "手机号", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult checkUserDocumentsStatusByPhone(String phone) throws Exception;

    @Operation(summary = "任务预约记录顺序置顶")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "taskLogId", description = "任务预约记录id", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult logisticsTaskLogTop(Long taskLogId) throws Exception;

    @Operation(summary = "过号处理")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "taskLogId", description = "任务预约记录id", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult numberOver(Long taskLogId) throws Exception;

    @Operation(summary = "更换队列(排队区域)")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "taskLogId", description = "任务预约记录id", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "queuingAreaId", description = "任务预约记录id", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult changeQueuingArea(Long taskLogId, Long queuingAreaId) throws Exception;

}

package com.cf.logistics.admin.swagger;

import com.cf.framework.domain.response.ResponseResult;
import com.cf.logistics.domain.request.CfLogisticsLedDeviceForm;
import com.cf.logistics.domain.request.CfLogisticsLedDeviceQuery;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

@Tag(name = "物流LED设备管理")
public interface CfLogisticsLedDeviceSwagger {

    @Operation(summary = "添加物流LED设备")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
    })
    public ResponseResult add(CfLogisticsLedDeviceForm cfLogisticsLedDeviceForm) throws Exception;

    @Operation(summary = "更新物流LED设备")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult update(CfLogisticsLedDeviceForm cfLogisticsLedDeviceForm);

    @Operation(summary = "删除物流LED设备")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "id", description = "物流LED设备id", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult delete(Long id);

    @Operation(summary = "根据Query条件查询数据")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult getListByQuery(CfLogisticsLedDeviceQuery cfLogisticsLedDeviceQuery) throws Exception;

    @Operation(summary = "发送tcp数据")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "serialNumber", description = "物流LED设备序列号", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "screenWidth", description = "屏幕宽度", required = false, in = ParameterIn.QUERY),
            @Parameter(name = "screenHigh", description = "屏幕高度", required = false, in = ParameterIn.QUERY),
            @Parameter(name = "x", description = "节目开始横向位置", required = false, in = ParameterIn.QUERY),
            @Parameter(name = "y", description = "节目开始纵向位置", required = false, in = ParameterIn.QUERY),
            @Parameter(name = "width", description = "节目宽", required = false, in = ParameterIn.QUERY),
            @Parameter(name = "high", description = "节目高", required = false, in = ParameterIn.QUERY),
            @Parameter(name = "fontRowSpacing", description = "当页内容行间距", required = false, in = ParameterIn.QUERY),
            @Parameter(name = "contents", description = "显示内容", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult setTcpData(String serialNumber, Integer screenWidth, Integer screenHigh, Integer x, Integer y, Integer width, Integer high, Integer fontRowSpacing, String contents) throws Exception;


    @Operation(summary = "刷新led大屏显示数据")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "queuingAreaId", description = "队列id(排队区域)", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult flushLesScreenData(Long queuingAreaId) throws Exception;

}

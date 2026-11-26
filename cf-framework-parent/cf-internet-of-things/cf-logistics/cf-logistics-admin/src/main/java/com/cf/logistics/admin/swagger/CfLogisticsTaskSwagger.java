package com.cf.logistics.admin.swagger;

import com.cf.framework.domain.response.ResponseResult;
import com.cf.logistics.domain.request.CfLogisticsTaskForm;
import com.cf.logistics.domain.request.CfLogisticsTaskQuery;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

@Tag(name = "物流任务管理")
public interface CfLogisticsTaskSwagger {

    @Operation(summary = "第三方任务推送")
    @Parameters({
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
    })
    public ResponseResult thirdPartyPaskPush(CfLogisticsTaskForm cfLogisticsTaskForm) throws Exception;

    @Operation(summary = "第三方任务更新")
    @Parameters({
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
    })
    public ResponseResult thirdPartyPaskUpdate(CfLogisticsTaskForm cfLogisticsTaskForm) throws Exception;

    @Operation(summary = "第三方任务删除")
    @Parameters({
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
    })
    public ResponseResult thirdPartyPaskDelete(CfLogisticsTaskForm cfLogisticsTaskForm) throws Exception;

    @Operation(summary = "添加物流任务")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
    })
    public ResponseResult add(CfLogisticsTaskForm cfLogisticsTaskForm) throws Exception;

    @Operation(summary = "更新物流任务")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult update(CfLogisticsTaskForm cfLogisticsTaskForm) throws Exception;

    @Operation(summary = "删除物流任务")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "id", description = "物流任务id", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult delete(Long id) throws Exception;

    @Operation(summary = "根据Query条件查询数据")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult selectListByQuery(CfLogisticsTaskQuery cfLogisticsTaskQuery) throws Exception;

    @Operation(summary = "切换父子任务或子任务之间的顺序")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "taskId", description = "物流任务id", required = true, in = ParameterIn.QUERY),
            @Parameter(name = "sortIndex", description = "任务排序序号", required = true, in = ParameterIn.QUERY)
    })
    public ResponseResult changeSortIndex(Long taskId, Integer sortIndex) throws Exception;

}

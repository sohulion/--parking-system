package com.cf.pay.admin.swagger;

import com.cf.framework.domain.response.ResponseResult;
import com.cf.pay.domain.request.CfDailyIncomeStatisticsQuery;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;

@Tag(name = "财务收入统计")
public interface CfDailyIncomeStatisticsSwagger {

    @Operation(summary = "根据Query条件搜索")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER)
    })
    public ResponseResult getListByQuery(CfDailyIncomeStatisticsQuery cfDailyIncomeStatisticsQuery)throws Exception;

    @Operation(summary = "生成或更新历史统计数据，统计对应年每个月的数据(慎用，请勿多次请求，超级耗线程)")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "year", description = "年份，如果不传默认为当年", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult countYear(String year)throws Exception;

    @Operation(summary = "生成或更新历史统计对应月每天的数据(慎用，请勿多次请求，超级耗线程)")
    @Parameters({
            @Parameter(name = "authorization", description = "jwt串(请加\"Bearer \"前缀，注意有空格)", required = true, in = ParameterIn.HEADER),
            @Parameter(name = "lang", description = "语言(zh-中文[默认]/en-英文...更多见官网文档)", required = false, in = ParameterIn.HEADER),
            @Parameter(name = "yearAndMonth", description = "年份-月份，如果不传默认为当年-当月，例如2023-03", required = false, in = ParameterIn.QUERY)
    })
    public ResponseResult countMonth(String yearAndMonth)throws Exception;

}

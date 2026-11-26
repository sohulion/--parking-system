package com.cf.file.api.swagger;

import com.cf.framework.domain.response.ResponseResult;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;

@Tag(name = "文件模块")
public interface FileSwagger {
    @Operation(summary = "文件上传")
//    @Parameters({
//            @Parameter(name = "file", description = "文件", required = true, in = ParameterIn.QUERY),
//            @Parameter(name = "filetag", description = "文件标签", required = false, in = ParameterIn.QUERY),
//            @Parameter(name = "businesskey", description = "文件业务key", required = true, in = ParameterIn.QUERY),
//            @Parameter(name = "metadata", description = "文件元数据", required = false, in = ParameterIn.QUERY),
//    })
    public ResponseResult upload(MultipartFile file,String filetag,String businesskey,String metadata,String platform) throws Exception;

    @Operation(summary = "测试")
//    @Parameters({
//            @Parameter(name = "file", description = "文件", required = true, in = ParameterIn.QUERY),
//            @Parameter(name = "filetag", description = "文件标签", required = false, in = ParameterIn.QUERY),
//            @Parameter(name = "businesskey", description = "文件业务key", required = true, in = ParameterIn.QUERY),
//            @Parameter(name = "metadata", description = "文件元数据", required = false, in = ParameterIn.QUERY),
//    })
    public ResponseResult test() throws Exception;
}

package com.cf.file.response;

import com.cf.file.domain.FileSystem;
import com.cf.framework.domain.response.ResponseResult;
import com.cf.framework.domain.response.ResultCode;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;

/**
 * Created by admin on 2026/11/23.
 */
@Data
@ToString
public class UploadFileResult extends ResponseResult implements Serializable {
    @Schema(description = "文件信息", example = "true", requiredMode = Schema.RequiredMode.REQUIRED)
    FileSystem fileSystem;

    public UploadFileResult() {
    }

    public UploadFileResult(ResultCode resultCode, FileSystem fileSystem) {
        super(resultCode);
        this.fileSystem = fileSystem;
    }

}

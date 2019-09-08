package cn.com.scitc.wlt.service.admin;

import cn.com.scitc.wlt.vo.ApiResponse;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

public interface ExtendsUploadService {
    /**
     * file远端文件上传
     * @param file
     * @return
     */
    @PostMapping(value = "/wlt-provider-main/api/admin/upload",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    ApiResponse upload(@RequestPart(value = "file") MultipartFile file);


}

/**
 * @program server
 * @description: 远程调用swiper服务
 * @author: zhoubiao
 * @create: 2019/09/03 21:03
 */

package cn.com.scitc.wlt.controller;
import cn.com.scitc.wlt.vo.ApiResponse;
import cn.com.scitc.wlt.service.FeignUploadService;
import cn.com.scitc.wlt.vo.PageVo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/wlt-provider-main/api/admin")
public class FeignAdminController {

    private Logger log = LoggerFactory.getLogger(this.getClass());
    public final FeignUploadService feignUploadService;

    public FeignAdminController(FeignUploadService feignUploadService) {
        this.feignUploadService = feignUploadService;
    }

    @PostMapping(value = "/upload",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse upload(@RequestPart(value = "file") MultipartFile file) {
        return feignUploadService.upload(file);
    }

    @PostMapping(value = "/addSwiper")
    public ApiResponse addPicture(@RequestBody Map<String,String> map) {
       return feignUploadService.addSwiper(map);

    }
    @PostMapping(value = "/getAllSwiper")
    public  ApiResponse  getAllSwiper() {
        return  feignUploadService.getAllSwiper();
    }

    @PutMapping(value = "/updateUser")
    public ApiResponse EditUser(@RequestBody Map<String, String> map) {
        log.error("map:" + map);
        return feignUploadService.editUser(map);
    }

    @PostMapping(value = "/getUser/All")
    public ApiResponse getUserList(@RequestBody PageVo pageVo) {
        return feignUploadService.getAllUser(pageVo);
    }

    @RequestMapping(value = "/getUserRoleNameById")
    public ApiResponse getUserRoleNameById(Integer userId) {
        return feignUploadService.getUserRoleNameById(userId);
    }

    @PutMapping(value = "/updateStatus")
    public ApiResponse updateStatus(@RequestBody Map<String, Integer> map) {
        return feignUploadService.updateStatus(map);
    }

    @PutMapping(value = "/updateRoleName")
    public ApiResponse updateRoleName(@RequestBody Map<String, String> map) {
        return feignUploadService.updateRoleName(map);
    }
}

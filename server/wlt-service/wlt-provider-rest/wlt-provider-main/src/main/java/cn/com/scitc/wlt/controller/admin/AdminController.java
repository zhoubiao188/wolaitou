/**
 * @program server
 * @description: 管理员接口
 * @author: zhoubiao
 * @create: 2019/09/03 17:38
 */

package cn.com.scitc.wlt.controller.admin;

import cn.com.scitc.wlt.model.Swiper;
import cn.com.scitc.wlt.service.qiniu.QiNiuService;
import cn.com.scitc.wlt.service.swiper.SwiperService;
import cn.com.scitc.wlt.vo.ApiResponse;
import cn.com.scitc.wlt.vo.QiNiuPutRet;
import com.google.gson.Gson;
import com.qiniu.common.QiniuException;
import com.qiniu.http.Response;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@RestController
@RequestMapping("/api/admin")
@Slf4j
public class AdminController {

    public final QiNiuService qiNiuService;

    public final SwiperService swiperService;

    public final Gson gson;

    public AdminController(QiNiuService qiNiuService, SwiperService swiperService, Gson gson) {
        this.qiNiuService = qiNiuService;
        this.swiperService = swiperService;
        this.gson = gson;
    }

    /**
     * 通用七牛云图片上传
     * @param file
     * @return
     */
    @RequestMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse mangerUpload(@RequestParam(value = "file") MultipartFile file) {
        if (file.isEmpty()) {
            return ApiResponse.ofStatus(ApiResponse.Status.NOT_VALID_PARAM);
        }

        try {
            InputStream inputStream = file.getInputStream();
            Response response = qiNiuService.uploadFile(inputStream);
            if (response.isOK()) {
                QiNiuPutRet ret = gson.fromJson(response.bodyString(), QiNiuPutRet.class);
                return ApiResponse.ofSuccess(ret);
            } else {
                return ApiResponse.ofMessage(response.statusCode, response.getInfo());
            }

        } catch (QiniuException e) {
            Response response = e.response;
            try {
                return ApiResponse.ofMessage(response.statusCode, response.bodyString());
            } catch (QiniuException e1) {
                e1.printStackTrace();
                return ApiResponse.ofStatus(ApiResponse.Status.INTERNAL_SERVER_ERROR);
            }
        } catch (IOException e) {
            return ApiResponse.ofStatus(ApiResponse.Status.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * 新增图片
     * @param swiper
     * @return
     */
    @RequestMapping(value = "/addSwiper",method = RequestMethod.POST)
    public ApiResponse addSwiper(@Valid @RequestBody Swiper swiper, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ApiResponse.ofMessage( HttpStatus.BAD_REQUEST.value(), bindingResult.getAllErrors().get(0).
                    getDefaultMessage());
        }
        swiperService.addSwiper(swiper);
        return ApiResponse.ofMessage(HttpStatus.OK.value(), "上传成功");

    }




    /**
     * 获取所有图片资源
     * @return
     */
    @RequestMapping(value = "/getAllSwiper", method = RequestMethod.POST)
    public ApiResponse getAllSwiper() {
        List<Swiper> result = swiperService.findAll();
        if (result != null) {
            return ApiResponse.ofSuccess(result);
        }
        return null;
    }


}

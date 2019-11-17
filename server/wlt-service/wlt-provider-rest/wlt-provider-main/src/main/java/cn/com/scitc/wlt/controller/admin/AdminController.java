/**
 * @program server
 * @description: 管理员接口
 * @author: zhoubiao
 * @create: 2019/09/03 17:38
 */

package cn.com.scitc.wlt.controller.admin;

import cn.com.scitc.wlt.mapper.WltUserMapper;
import cn.com.scitc.wlt.model.WltRole;
import cn.com.scitc.wlt.vo.ApiResponse;
import cn.com.scitc.wlt.vo.PageVo;
import cn.com.scitc.wlt.vo.QiNiuPutRet;
import cn.com.scitc.wlt.mapper.HelpMapper;
import cn.com.scitc.wlt.model.Help;
import cn.com.scitc.wlt.model.Swiper;
import cn.com.scitc.wlt.model.WltUser;
import cn.com.scitc.wlt.service.help.HelpService;
import cn.com.scitc.wlt.service.swiper.SwiperService;
import cn.com.scitc.wlt.service.user.UserService;
import cn.com.scitc.wlt.service.qiniu.QiNiuService;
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
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin")
@Slf4j
public class AdminController {

    public final QiNiuService qiNiuService;

    public final SwiperService swiperService;

    public final HelpService helpService;

    public final HelpMapper helpMapper;

    public final Gson gson;

    public final UserService userService;

    public final WltUserMapper userMapper;

    public AdminController(QiNiuService qiNiuService,
                           SwiperService swiperService,
                           Gson gson,
                           HelpService helpService,
                           HelpMapper helpMapper,
                           UserService userService,
                           WltUserMapper userMapper) {
        this.qiNiuService = qiNiuService;
        this.swiperService = swiperService;
        this.gson = gson;
        this.helpService = helpService;
        this.helpMapper = helpMapper;
        this.userService = userService;
        this.userMapper = userMapper;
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

    /**
     * 获取所有的help信息
     * @return
     */
    @RequestMapping(value = "/helpAll")
    public ApiResponse helpAll(String questionType) {
       List<Help> result =  helpService.findAll(questionType);
       if (result != null) {
           return ApiResponse.ofSuccess(result);
       }
       return ApiResponse.ofMessage(HttpStatus.NOT_FOUND.value(), "没有帮助信息");
    }

    /**
     * 新增帮助信息
     * @param help
     * @param bindingResult
     * @return
     */
    @RequestMapping(value = "/addHelp",method = RequestMethod.POST)
    public ApiResponse addHelp(@Valid @RequestBody Help help, BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return  ApiResponse.ofMessage(HttpStatus.NOT_FOUND.value(), bindingResult.getAllErrors().get(0).getDefaultMessage());
        }
        helpService.addHelp(help);

        return ApiResponse.ofMessage(HttpStatus.OK.value(), "添加成功");

    }

    /**
     * 更新help信息
     * @param help
     * @param bindingResult
     * @return
     */
    @RequestMapping(value = "/updateHelp",method = RequestMethod.PUT)
    public ApiResponse updateHelp(@Valid @RequestBody Help help, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return  ApiResponse.ofMessage(HttpStatus.NOT_FOUND.value(), bindingResult.getAllErrors().get(0).getDefaultMessage());
        }

        helpService.updateHelp(help);

        return ApiResponse.ofMessage(HttpStatus.OK.value(), "更新成功");
    }

    @RequestMapping(value = "/deleteHelp/{id}",method = RequestMethod.DELETE)
    public ApiResponse deleteHelp(@PathVariable("id") Integer id) {
        if (id.equals("") || id == null) {
            return ApiResponse.ofMessage(HttpStatus.NOT_FOUND.value(), "id不能为空");
        }

        helpService.deleteHelp(id);

        return ApiResponse.ofMessage(HttpStatus.OK.value(), "删除成功");
    }

    /**
     * 拿到所有的用户不包含密码
     * @return
     */
    @RequestMapping(value = "/getUser/All",method = RequestMethod.POST)
    public ApiResponse getUserList(@RequestBody PageVo pageVo) {
         Object result = userService.usersList(pageVo);
        return  ApiResponse.ofSuccess(result);
    }

    /**
     * 根据id拿到用户角色名称
     * @param userId
     * @return
     */
    @RequestMapping(value =  "/getUserRoleNameById")
    public ApiResponse getUserRoleNameById(@RequestParam Integer userId) {
      Object data =  userService.findByRoleNameId(userId);
      return ApiResponse.ofSuccess(data);
    }

    /**
     * 更新用户状态,用于冻结账户
     * @param
     * @param
     * @return
     */
    @RequestMapping(value = "/updateStatus",method = RequestMethod.PUT)
    public ApiResponse updateStatus(@RequestBody Map<String, Integer> map) {
        Integer id = map.get("id");
        Integer status = map.get("status");
        WltUser wltUser = userMapper.selectByPrimaryKey(id);
        if (wltUser.getName().equals("admin")) {
            return ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "admin账户无法操作");
        } else {
            userService.updateStatus(id, status);
            return ApiResponse.ofMessage(HttpStatus.OK.value(), "更新成功");
        }
    }

    /**
     * 修改用户角色
     * @param map
     * @return
     */
    @RequestMapping(value = "/updateRoleName",method = RequestMethod.PUT)
    public ApiResponse updateRoleName(@RequestBody Map<String, String> map) {
        Integer userId = Integer.valueOf(map.get("userId"));
        String name = map.get("name");
        WltUser wltUser = userMapper.selectByPrimaryKey(userId);
        if (wltUser.getName().equals("admin")) {
            return ApiResponse.ofMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(), "admin账户无法修改");
        } else {
            userService.updateRoleName(userId, name);
            return ApiResponse.ofMessage(HttpStatus.OK.value(), "修改用户角色成功");
        }
    }
}

package cn.com.scitc.wlt.service.admin;

import cn.com.scitc.wlt.vo.ApiResponse;
import cn.com.scitc.wlt.vo.PageVo;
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

    /**
     * 远端图片入库
     * @param map
     * @return
     */
    @PostMapping(value = "/wlt-provider-main/api/admin/addSwiper",headers = {"content-type=application/json"})
    ApiResponse addSwiper(@RequestBody Map<String,String> map);

    /**
     * 返回所有图片信息
     * @return
     */
    @PostMapping(value = "/wlt-provider-main/api/admin/getAllSwiper", headers = {"content-type=application/json"})
    ApiResponse getAllSwiper();

    /**
     * 编辑用户
     * @param map
     * @return
     */
    @PutMapping(value = "/wlt-provider-main/api/user/updateUser", headers = {"content-type=application/json"})
    ApiResponse editUser(@RequestBody Map<String, String> map);


    /**
     * 获取所有用户
     * @param pageVo
     * @return
     */
    @PostMapping(value = "/wlt-provider-main/api/admin/getUser/All", headers = {"content-type=application/json"})
    ApiResponse getAllUser(@RequestBody PageVo pageVo);

    /**
     * 获取角色信息
     * @param userId
     * @return
     */
    @RequestMapping(value = "/wlt-provider-main/api/admin/getUserRoleNameById", headers = {"content-type=application/json"})
    ApiResponse getUserRoleNameById(@RequestParam Integer userId);

    /**
     * 冻结账户
     * @param map
     * @return
     */
    @PutMapping(value = "/wlt-provider-main/api/admin/updateStatus", headers = {"content-type=application/json"} )
    ApiResponse updateStatus(@RequestBody Map<String, Integer> map);


    /**
     * 更新角色
     * @param map
     * @return
     */
    @PutMapping(value = "/wlt-provider-main/api/admin/updateRoleName", headers = {"content-type=application/json"})
    ApiResponse updateRoleName(@RequestBody  Map<String,String> map);


    /**
     * 管理员获得所有订单列表
     * @param pageVo
     * @return
     */
    @RequestMapping(value = "/wlt-provider-main/manger/order/list",headers = {"content-type=application/json"})
    ApiResponse  orderList(@RequestBody PageVo pageVo);

    /**
     * 根据id删除定单信息
     * @param id
     * @return
     */
    @DeleteMapping(value = "/wlt-provider-main/manger/order/deleteOrderId/{id}", headers = {"content-type=application/json"})
    ApiResponse deleteOrderId(@PathVariable("id") Integer id);

}

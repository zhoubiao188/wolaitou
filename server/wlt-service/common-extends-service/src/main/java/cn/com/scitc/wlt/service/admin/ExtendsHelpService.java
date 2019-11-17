package cn.com.scitc.wlt.service.admin;

import cn.com.scitc.wlt.vo.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 远程调用帮助信息服务
 */
public interface ExtendsHelpService {
    @RequestMapping(value = "/wlt-provider-main/api/admin/helpAll")
    ApiResponse helpAll(@RequestParam String questionType);

    @RequestMapping(value = "/wlt-provider-main/api/admin/addHelp",method = RequestMethod.POST)
    ApiResponse addHelp(@RequestBody Map<String,String> result);

    @RequestMapping(value = "/wlt-provider-main/api/admin/updateHelp",method = RequestMethod.PUT)
    ApiResponse updateHelp(@RequestBody Map<String,String> result);

    @RequestMapping(value = "/wlt-provider-main/api/admin/deleteHelp/{id}",method = RequestMethod.DELETE)

    ApiResponse deleteHelp(@PathVariable("id") Integer id);

}

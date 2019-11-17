/**
 * @program server
 * @description: help信息远程调用
 * @author: zhoubiao
 * @create: 2019/09/23 09:55
 */

package cn.com.scitc.wlt.controller;

import cn.com.scitc.wlt.service.FeignHelpService;
import cn.com.scitc.wlt.vo.ApiResponse;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/wlt-provider-main/api/admin")
public class FeignHelpController {
    public final FeignHelpService feignHelpService;

    public FeignHelpController(FeignHelpService feignHelpService) {
        this.feignHelpService = feignHelpService;
    }

    @RequestMapping(value = "/helpAll")
    public ApiResponse helpAll(@RequestParam String questionType) {
        return feignHelpService.helpAll(questionType);
    }

    @RequestMapping(value = "/addHelp",method = RequestMethod.POST)
    public ApiResponse addHelp(@RequestBody Map<String,String> result) {
        return feignHelpService.addHelp(result);
    }

    @RequestMapping(value = "/updateHelp",method = RequestMethod.PUT)
    public ApiResponse updateHelp(@RequestBody Map<String,String> result) {
        return feignHelpService.updateHelp(result);
    }

    @RequestMapping(value = "deleteHelp/{id}",method = RequestMethod.DELETE)
    public ApiResponse deleteHelp(@PathVariable("id") Integer id) {
        return feignHelpService.deleteHelp(id);
    }
}

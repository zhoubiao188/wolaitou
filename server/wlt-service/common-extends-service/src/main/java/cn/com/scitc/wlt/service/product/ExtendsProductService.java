package cn.com.scitc.wlt.service.product;

import cn.com.scitc.wlt.vo.ApiResponse;
import cn.com.scitc.wlt.vo.PageVo;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

public interface ExtendsProductService {
    /**
     * 多条件分页查询所有理财信息
     * @param pageVo
     * @return
     */
    @RequestMapping(value = "/wlt-provider-main/api/product/selectList", method = RequestMethod.POST)
    ApiResponse selectList(@RequestBody PageVo pageVo);

    /**
     * 列表页跳转到详情页
     * @param id
     * @return
     */
    @RequestMapping(value = "/wlt-provider-main/api/product/selectId/{id}")
    ApiResponse selectId(@PathVariable("id") Integer id);

    @RequestMapping(value = "/wlt-provider-main/api/product/select/TopThree")
    ApiResponse topThree();
}

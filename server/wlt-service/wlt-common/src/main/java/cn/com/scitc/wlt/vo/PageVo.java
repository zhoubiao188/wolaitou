/**
 * @program server
 * @description: 分页vo
 * @author: zhoubiao
 * @create: 2019/10/04 14:07
 */

package cn.com.scitc.wlt.vo;

import lombok.Data;

@Data
public class PageVo {
    private Integer pageNum = 1;
    private Integer pageSize = 10;
    private String  columns ="";
    private String keywords = "";
    private String value1 = "";
    private String value2 = "";

}

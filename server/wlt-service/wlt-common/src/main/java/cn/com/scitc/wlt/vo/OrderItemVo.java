/**
 * @program server
 * @description: 订单明细
 * @author: zhoubiao
 * @create: 2019/10/17 11:32
 */

package cn.com.scitc.wlt.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderItemVo {
    private Long orderNo;
    private Integer productId;
    private String productName;
    private String productImage;
    private BigDecimal currentUnitPrice;
    private BigDecimal totalPrice;
    private String createTime;
}

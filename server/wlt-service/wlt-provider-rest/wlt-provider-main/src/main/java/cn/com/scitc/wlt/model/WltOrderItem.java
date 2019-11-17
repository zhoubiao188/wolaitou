package cn.com.scitc.wlt.model;

import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

@Data
public class WltOrderItem {
    /**
    * 订单子表id
    */
    private Integer id;

    private Integer userId;

    private Long orderNo;

    /**
    * 商品id
    */
    private Integer productId;

    /**
    * 商品名称
    */
    private String productName;

    /**
    * 商品图片地址
    */
    private String productImage;

    /**
    * 生成订单时的商品单价，单位是元,保留两位小数
    */
    private BigDecimal currentUnitPrice;

    /**
    * 商品总价,单位是元,保留两位小数
    */
    private BigDecimal totalPrice;

    private Date createTime;

    private Date updateTime;
}
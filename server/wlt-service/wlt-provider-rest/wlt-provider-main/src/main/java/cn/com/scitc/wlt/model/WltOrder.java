package cn.com.scitc.wlt.model;

import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

@Data
public class WltOrder {
    /**
    * 订单id
    */
    private Integer id;

    /**
    * 订单号
    */
    private Long orderNo;

    /**
    * 用户id
    */
    private Integer userId;

    private Integer productId;

    /**
    * 实际付款金额,单位是元,保留两位小数
    */
    private BigDecimal payment;

    /**
    * 支付类型,1-在线支付
    */
    private Integer paymentType;

    /**
    * 订单状态:0-已取消-10-未付款，20-已付款，40-已计算收益，50-交易成功，60-交易关闭
    */
    private Integer status;

    /**
    * 支付时间
    */
    private Date paymentTime;

    /**
    * 获取服务器当前时间 - 收益时间(天数) * 利率 + 本金
    */
    private Date earnTime;

    /**
    * 交易完成时间
    */
    private Date endTime;

    /**
    * 交易关闭时间
    */
    private Date closeTime;

    /**
    * 创建时间
    */
    private Date createTime;

    /**
    * 更新时间
    */
    private Date updateTime;
}
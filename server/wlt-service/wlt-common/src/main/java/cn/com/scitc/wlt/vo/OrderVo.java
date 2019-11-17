/**
 * @program server
 * @description: Oder传输
 * @author: zhoubiao
 * @create: 2019/10/17 11:24
 */

package cn.com.scitc.wlt.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class OrderVo {
    private Integer id;

    private Long orderNo;

    private BigDecimal payment;

    private Integer paymentType;

    private String paymentTypeDesc;

    private Integer status;

    private String statusDesc;

    private String paymentTime;

    private String earnTime;


    private String endTime;

    private String closeTime;

    private String createTime;

    //订单明细
    private List<OrderItemVo> orderItemVoList;


}

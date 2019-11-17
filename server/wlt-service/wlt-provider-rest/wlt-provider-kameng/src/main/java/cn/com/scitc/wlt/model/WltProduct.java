package cn.com.scitc.wlt.model;

import java.math.BigDecimal;
import java.util.Date;
import lombok.Data;

@Data
public class WltProduct {
    /**
    * 主键id
    */
    private Integer id;

    /**
    * 理财产品id
    */
    private Integer productId;

    /**
    * 理财名称
    */
    private String productName;

    /**
    * 理财产品图,url相对地址
    */
    private String productImage;

    /**
    * 发行银行
    */
    private String publishBank;

    /**
    * 资产收益率
    */
    private String moneyRoa;

    /**
    * 起投金额
    */
    private String startMoney;

    /**
    * 期限
    */
    private String deadLine;

    /**
    * 收益类型
    */
    private String moneyRoaType;

    /**
    * 币种类型
    */
    private String moneyType;

    /**
    * 递增金额
    */
    private String diZeng;

    /**
    * 银行是否可提前终止
    */
    private String bankBreak;

    /**
    * 发行地区
    */
    private String publishCity;

    /**
    * 客户十分可以赎回
    */
    private String customRansom;

    /**
    * 赎回时间
    */
    private String ransomTime;

    /**
    * 发行对象
    */
    private String publishObj;

    /**
    * 风险评估
    */
    private String riskEvaluation;

    /**
    * 申购起始日
    */
    private String shenGouTime;

    /**
    * 销售截止日期
    */
    private String sellEndTime;

    /**
    * 销售起算日
    */
    private String earnTime;

    /**
    * 产品到期日
    */
    private String productExpireTime;

    /**
    * 关注数量
    */
    private String attention;

    /**
    * 显示按钮
    */
    private String showBtn;

    /**
    * 价格,单位-元保留两位小数
    */
    private BigDecimal price;

    /**
    * 理财商品状态.1-在售 2-下架 3-删除
    */
    private Integer status;

    /**
    * 用户账号创建时间
    */
    private Date createTime;

    /**
    * 上次更新记录时间
    */
    private Date updateTime;
}
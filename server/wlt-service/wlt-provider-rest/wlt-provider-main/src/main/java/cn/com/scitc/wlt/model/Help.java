package cn.com.scitc.wlt.model;

import java.util.Date;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
public class Help {
    /**
    * 帮助信息唯一id
    */
    private Integer id;

    /**
    * 问题类型
    */
    @NotEmpty(message = "问题类型不能为空")
    private String questionType;

    /**
    *  问题标题
    */
    @NotEmpty(message = "问题标题不能为空")
    private String questionListTitle;

    /**
    * 问题答案
    */
    @NotEmpty(message = "问题答案不能为空")
    private String questionListAnswer;

    /**
    * 创建时间
    */
    private Date createTime;

    /**
    * 最好更新时间
    */
    private Date lastUpdateTime;
}
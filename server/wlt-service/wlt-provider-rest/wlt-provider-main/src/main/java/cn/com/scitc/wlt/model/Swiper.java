package cn.com.scitc.wlt.model;

import java.util.Date;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

@Data
public class Swiper {
    /**
    * 轮播图唯一id
    */
    private Integer id;

    /**
    * 七牛云图片宽度
    */
    @NotEmpty(message = "图片宽度不能为空")
    private String width;

    /**
    * 七牛云图片高度
    */
    @NotEmpty(message = "图片高度不能为空")
    private String height;

    /**
    * 图片路径
    */
    @NotEmpty(message = "图片路径不能为空")
    private String cdnPrefix;

    /**
    * 七牛云上传文件名
    */
    @NotEmpty(message = "文件名不能为空")
    private String path;

    /**
    * 上传图片标题
    */
    @NotEmpty(message = "图片标题不能为空")
    private String title;

    /**
    * 操作用户id
    */
    private Integer userId;

    /**
    * 图片上传时间
    */
    private Date createTime;

    /**
    * 上次更新记录时间
    */
    private Date lastUpdateTime;
}
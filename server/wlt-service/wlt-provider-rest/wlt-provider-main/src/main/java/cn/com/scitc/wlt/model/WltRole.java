package cn.com.scitc.wlt.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WltRole {

    public WltRole() {
    }


    public WltRole(Integer id, Integer userId, String name) {
        this.id = id;
        this.userId = userId;
        this.name = name;
    }

    private Integer id;

    /**
    * 用户id
    */
    private Integer userId;

    /**
    * 用户角色名
    */
    private String name;
}
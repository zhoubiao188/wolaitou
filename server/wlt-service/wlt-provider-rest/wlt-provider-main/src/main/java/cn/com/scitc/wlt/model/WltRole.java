package cn.com.scitc.wlt.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WltRole {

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
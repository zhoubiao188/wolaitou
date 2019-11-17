/**
 * @program server
 * @description:
 * @author: zhoubiao
 * @create: 2019/10/05 11:20
 */

package cn.com.scitc.wlt.vo;

import lombok.Data;

import java.util.List;

@Data
public class DataTable<T> {
    private Long recordsTotal;
    private Long recordsFiltered;
    private List<T> data;
    private int  size;
}


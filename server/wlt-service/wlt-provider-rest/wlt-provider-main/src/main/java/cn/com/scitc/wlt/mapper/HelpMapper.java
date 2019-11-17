package cn.com.scitc.wlt.mapper;

import cn.com.scitc.wlt.model.Help;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface HelpMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(Help record);

    int insertSelective(Help record);

    Help selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(Help record);

    int updateByPrimaryKey(Help record);

    List<Help> findAllByType(@Param("questionType") String questionType);
}
package cn.com.scitc.wlt.mapper;

import cn.com.scitc.wlt.model.WltPayInfo;

public interface WltPayInfoMapper {
    int deleteByPrimaryKey(Integer id);

    int insert(WltPayInfo record);

    int insertSelective(WltPayInfo record);

    WltPayInfo selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(WltPayInfo record);

    int updateByPrimaryKey(WltPayInfo record);
}
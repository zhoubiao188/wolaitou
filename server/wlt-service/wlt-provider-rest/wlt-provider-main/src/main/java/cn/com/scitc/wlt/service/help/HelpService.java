package cn.com.scitc.wlt.service.help;

import cn.com.scitc.wlt.model.Help;

import java.util.List;

public interface HelpService {
    /**
     * 查询所有的help信息
     * @return
     */
    List<Help> findAll(String questionType);

    /**
     * 保存help信息
     * @param help
     */
    void addHelp(Help help);

    /**
     * 根据id删除help信息
     * @param id
     */
    void deleteHelp(Integer id);

    /**
     * 更新help信息
     * @param help
     */
    void updateHelp(Help help);
}

/**
 * @program server
 * @description: help帮助接口
 * @author: zhoubiao
 * @create: 2019/09/23 08:41
 */

package cn.com.scitc.wlt.service.help.impl;

import cn.com.scitc.wlt.service.help.HelpService;
import cn.com.scitc.wlt.mapper.HelpMapper;
import cn.com.scitc.wlt.model.Help;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class HelpServiceImpl implements HelpService {

    public final HelpMapper helpMapper;

    public HelpServiceImpl(HelpMapper helpMapper) {
        this.helpMapper = helpMapper;
    }

    @Override
    public List<Help> findAll(String questionType) {
        return helpMapper.findAllByType(questionType);
    }

    @Override
    public void addHelp(Help help) {
        Date now = new Date();

        help.setCreateTime(now);
        help.setLastUpdateTime(now);
        helpMapper.insert(help);
    }

    @Override
    public void deleteHelp(Integer id) {
        helpMapper.deleteByPrimaryKey(id);

    }

    @Override
    public void updateHelp(Help help) {
        helpMapper.updateByPrimaryKey(help);

    }
}

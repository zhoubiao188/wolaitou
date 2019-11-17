/**
 * @program server
 * @description: 轮播图服务
 * @author: zhoubiao
 * @create: 2019/09/03 20:25
 */

package cn.com.scitc.wlt.service.swiper.impl;

import cn.com.scitc.wlt.service.swiper.SwiperService;
import cn.com.scitc.wlt.util.LoginUserUtil;
import cn.com.scitc.wlt.mapper.SwiperMapper;
import cn.com.scitc.wlt.model.Swiper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class SwiperServiceImpl implements SwiperService {
    public  final SwiperMapper swiperMapper;

    public SwiperServiceImpl(SwiperMapper swiperMapper) {
        this.swiperMapper = swiperMapper;
    }

    @Transactional
    @Override
    public void addSwiper(Swiper swiper) {
        //加载当前登陆id
        Integer userId = LoginUserUtil.getLoginUserId();
        Date now = new Date();
        if (userId !=null) {
           swiper.setWidth(swiper.getWidth());
           swiper.setPath(swiper.getPath());
           swiper.setHeight(swiper.getHeight());
           swiper.setCdnPrefix(swiper.getCdnPrefix());
           swiper.setUserId(userId);
           swiper.setTitle(swiper.getTitle());
           swiper.setLastUpdateTime(now);
           swiper.setCreateTime(now);

           swiperMapper.insert(swiper);
        } else {
            return;
        }
    }

    @Override
    public List<Swiper> findAll() {
        return swiperMapper.findAll();
    }
}

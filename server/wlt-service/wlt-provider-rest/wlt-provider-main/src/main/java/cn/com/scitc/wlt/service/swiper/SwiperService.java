package cn.com.scitc.wlt.service.swiper;

import cn.com.scitc.wlt.model.Swiper;

import java.util.List;

public interface SwiperService {
    void addSwiper(Swiper swiper);
    List<Swiper> findAll();
}

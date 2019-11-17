/**
 * @program server
 * @description: redis
 * @author: zhoubiao
 * @create: 2019/08/23 11:57
 */

package cn.com.scitc.wlt.service.redis;

import cn.com.scitc.wlt.model.WltUser;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;

@CacheConfig(cacheNames = "redis_test")
@Service
public class RedisService {

    /**
     * 缓存时间，首次查询后会缓存结果,key中的值可使用表达式计算
     *
     * @return long
     */
    @Cacheable(key = "'currentTime'")
    public long getTime() {
        return System.currentTimeMillis();
    }

    @CacheEvict(key = "'currentTime'")
    public void deleteTime() {

    }

    @Cacheable(key = "'currentTime'+#id")
    public Long getTime(String id) {
        return null;
    }

    /**
     * 一般用于更新查插入操作，每次都会请求db
     */
    @CachePut(key = "'currentTime'+#id")
    public long updateTime(String id) {
        return System.currentTimeMillis();
    }

    /**
     * 清除缓存
     *
     * @param id id
     */
    @CacheEvict(key = "'currentTime'+#id", allEntries = false)
    public void deleteTime(String id) {
    }

    @Caching(put = {@CachePut(value = "user", key = "'name_'+#user.name"),
            @CachePut(value = "user", key = "'pass_'+#user.password")})
    public WltUser testCaching(WltUser user) {
        return user;
    }

}

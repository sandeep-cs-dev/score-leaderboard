package com.sandeepcsdev.rediscore.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.stereotype.Component;
import java.util.Set;

@Component
public class RedisCacheService {
    private final ZSetOperations<String, String> zSetOps;
    @Autowired
    public RedisCacheService(RedisTemplate<String, String> redisTemplate) {
        this.zSetOps = redisTemplate.opsForZSet();
    }

    public void  zSet(String key, String dataKey,double value ){
            zSetOps.add(key, dataKey, value);
    }

    // Increase score
    public void zIncBy (String key, String dataKey,double value ) {

        System.out.println("inside zIncBy");

        System.out.println("key: "+key+" datakey: "+dataKey);
        zSetOps.incrementScore(key,dataKey, value);
    }

    // Get top N
    public Set<ZSetOperations.TypedTuple<String>> getTopKeys(String setKey, int count) {
        return zSetOps.reverseRangeWithScores(setKey, 0, count - 1);
    }

}

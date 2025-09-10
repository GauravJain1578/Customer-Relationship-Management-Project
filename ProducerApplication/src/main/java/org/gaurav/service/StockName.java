package org.gaurav.service;


import org.gaurav.model.StocksList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class StockName {
    private static final String REDIS_SET_KEY = "stock-names";

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    // Get all stock names from Redis Set as a List<String>
    public List<String> getStockNames() {
        Set<String> stockSet = redisTemplate.opsForSet().members(REDIS_SET_KEY);

        return stockSet.stream().collect(Collectors.toList());
    }


}

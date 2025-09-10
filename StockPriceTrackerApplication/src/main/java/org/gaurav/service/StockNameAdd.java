package org.gaurav.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Set;

import static org.springframework.http.RequestEntity.post;

@Service
public class StockNameAdd {

    @Autowired
    private  WebClient webClinet;

    private static final String REDIS_SET_KEY = "stock-names";



    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    // Get all stock names from Redis Set as a List<String>
    public Set<String> getStockNames() {
        Set<String> stockSet = redisTemplate.opsForSet().members(REDIS_SET_KEY);

        return stockSet;
    }


    public void updateStockNames(String stockNames,int partitionId) {

        String baseUrl = "http://localhost:8082/consumer";
        Set<String> stockNamesList = getStockNames();
        if (stockNamesList.contains(stockNames)) {

        } else {

            redisTemplate.opsForSet().add(REDIS_SET_KEY, stockNames);

            webClinet.put()
                    .uri("http://localhost:8081/producer/getUpdates")
                    .retrieve()
                    .toBodilessEntity()
                    .block();

            Set<String> stocksList = getStockNames();
            if(stocksList.contains(stockNames)) {
                System.out.println("new partition adding started");


                String respone = webClinet.post()
                        .uri(baseUrl + "/start/{partitionId}", partitionId)
                        .retrieve()
                        .bodyToMono(String.class)
                        .block();

                System.out.println(respone);
            }
        }

    }


}

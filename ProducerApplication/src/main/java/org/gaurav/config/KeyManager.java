package org.gaurav.config;


import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

@Component
public class KeyManager {

    private final Queue<String> apiKeyQueue = new ConcurrentLinkedQueue<>();
    private final FinhubConfig finhubConfig;


    @Autowired
    public KeyManager(@Qualifier("finhub-org.gaurav.config.FinhubConfig") FinhubConfig config) {
        apiKeyQueue.addAll(config.getApiKeys());
        this.finhubConfig = config;
    }
    public String getNextKey() {
        String key = apiKeyQueue.poll();
        if (key != null) {
            apiKeyQueue.offer(key); // Add it back for round-robin
        }
        return key;
    }
}


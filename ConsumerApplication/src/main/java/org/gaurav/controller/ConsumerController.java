package org.gaurav.controller;

import org.gaurav.service.DynamicConsumerManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/consumer")
public class ConsumerController {

    @Autowired
    private  DynamicConsumerManager consumerManager;

    @PostMapping("/start/{partitionId}")
    public ResponseEntity<String> start(@PathVariable int partitionId) {
        consumerManager.startListenerForPartition("Stock-Price", partitionId);
        return ResponseEntity.ok("Started partition: " + partitionId);
    }

//    @PostMapping("/stop/{partitionId}")
//    public ResponseEntity<String> stop(@PathVariable int partitionId) {
//        consumerManager.stopListenerForPartition(partitionId);
//        return ResponseEntity.ok("Stopped partition: " + partitionId);
//    }
}

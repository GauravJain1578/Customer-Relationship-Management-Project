package org.gaurav.controller;

import org.gaurav.config.KeyManager;
import org.gaurav.pojo.StockPriceResponse;
import org.gaurav.service.FinHubClient;
import org.gaurav.service.KafkaProducer;
import org.gaurav.service.StockName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;


@RestController
@RequestMapping("/producer")
public class ProducerController {

    @Autowired
    private StockName stockName;

    @Autowired
    private KeyManager keyManager;

    @Autowired
    private FinHubClient finHubClient;


    @Autowired
    private KafkaProducer kafkaProducer;

    private boolean updateList=true;

    private List<String> stocksList;



    @PutMapping("/getUpdates")
    public void updateStockList() {
        updateList = true;


    }



    @Scheduled(fixedRate = 1000)
    public void getAndSendPrices() {

        if(updateList) {
            stocksList = stockName.getStockNames();
//            updateList = false;
        }

        // List to collect all async tasks
        List<CompletableFuture<Void>> futures = new ArrayList<>();

        for (String stock : stocksList) {
            CompletableFuture<Void> future = CompletableFuture.runAsync(() -> {
                try {
                    String symbol = stock;
                    String apiKey = keyManager.getNextKey();

                    if (apiKey == null) {
                        System.err.println("No API key available for stock: " + symbol);
                        return;
                    }

                    StockPriceResponse payload   = finHubClient.getStockDetails(symbol, apiKey);
                    payload.setSymbol(symbol);

                        kafkaProducer.sendMessage(symbol, payload);
                    System.out.println("Sent to kafka for stock: " + symbol);

                } catch (Exception e) {
                    System.err.println("Error processing stock: " + stock);
                    e.printStackTrace();
                }
            });

            futures.add(future);
        }

        // Wait until all tasks complete (non-blocking while running)
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

        System.out.println("✅ All stock prices fetched and sent to Kafka.");
    }


    }









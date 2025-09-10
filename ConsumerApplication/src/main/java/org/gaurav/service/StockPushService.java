package org.gaurav.service;
import org.gaurav.pojo.StockPriceResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class StockPushService {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    public void pushStockUpdate(String stockSymbol, StockPriceResponse response) {
        // Broadcasting to all subscribers of /topic/stocks/{stockSymbol}
        messagingTemplate.convertAndSend("/topic/stocks." + stockSymbol, response);
        System.out.println("data of stock symbol: " + stockSymbol +"sent successfully");
    }
}

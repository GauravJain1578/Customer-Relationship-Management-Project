package org.gaurav.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.clients.consumer.OffsetResetStrategy;
import org.apache.kafka.common.TopicPartition;
import org.gaurav.pojo.StockPriceResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.config.KafkaListenerEndpointRegistry;
import org.springframework.kafka.listener.ConcurrentMessageListenerContainer;
import org.springframework.kafka.listener.ContainerProperties;
import org.springframework.kafka.listener.MessageListener;
import org.springframework.kafka.listener.MessageListenerContainer;
import org.springframework.kafka.support.TopicPartitionOffset;
import org.springframework.stereotype.Service;
import org.springframework.kafka.config.KafkaListenerEndpointRegistry;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;


@Service
public class DynamicConsumerManager {
    @Autowired
    StockPushService stockPushService;

    private  KafkaListenerEndpointRegistry registry;
    private  ConcurrentKafkaListenerContainerFactory<String, StockPriceResponse> containerFactory;




    public DynamicConsumerManager(
            KafkaListenerEndpointRegistry registry,
            ConcurrentKafkaListenerContainerFactory<String, StockPriceResponse> containerFactory) {
        this.registry = registry;
        this.containerFactory = containerFactory;
    }

    public void startListenerForPartition(String topic, int partitionId) {
        String containerId = "listener-" + partitionId;

        if (registry.getListenerContainer(containerId) != null) {
            System.out.println("Listener already running for partition: " + partitionId);
            return;
        }

        ContainerProperties containerProps = new ContainerProperties(new TopicPartitionOffset("Stock-Price", partitionId,-1L));
        containerProps.setMessageListener((MessageListener<String, StockPriceResponse>) record -> {


            String key = record.key();
            StockPriceResponse data = record.value();

            System.out.println("✅ Partition: " + record.partition());
            System.out.println("🔑 Key: " + key);
            System.out.println("📈 Value: " + data);

//            stockPushService.pushStockUpdate(data.getSymbol(),data.getSymbol()+" "+ data.getC().toString());
            stockPushService.pushStockUpdate(data.getSymbol(),data);

            System.out.println("pushStockUpdatecalled");






        });

        ConcurrentMessageListenerContainer<String, StockPriceResponse> container =
                new ConcurrentMessageListenerContainer<>(containerFactory.getConsumerFactory(), containerProps);

//

        container.setBeanName(containerId); // set required bean name

         // ✅ register by name
        container.start();
    }

    public void stopListenerForPartition(int partitionId) {
        String containerId = "listener-" + partitionId;
        MessageListenerContainer container = registry.getListenerContainer(containerId);
        if (container != null) {
            container.stop();
            registry.unregisterListenerContainer(containerId);
            System.out.println("❌ Stopped listener for partition: " + partitionId);
        }
    }







}

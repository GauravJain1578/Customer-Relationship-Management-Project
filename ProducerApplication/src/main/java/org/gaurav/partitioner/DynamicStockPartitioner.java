package org.gaurav.partitioner;
import org.apache.kafka.clients.producer.Partitioner;
import org.apache.kafka.common.Cluster;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class  DynamicStockPartitioner implements Partitioner {

    private static final ConcurrentHashMap<String, Integer> stockToPartition = new ConcurrentHashMap<>();
    private static final AtomicInteger partitionCounter = new AtomicInteger(0);

    @Override
    public int partition(String topic, Object key, byte[] keyBytes,
                         Object value, byte[] valueBytes, Cluster cluster) {
        String stock = key.toString().toUpperCase();
        int numPartitions = cluster.partitionCountForTopic(topic);

        // If already assigned
        if (stockToPartition.containsKey(stock)) {
            return stockToPartition.get(stock);
        }

        // Else assign next partition
        int partition = partitionCounter.getAndIncrement() % numPartitions;
        stockToPartition.put(stock, partition);
        return partition;
    }

    @Override
    public void configure(Map<String, ?> configs) {}

    @Override
    public void close() {}
}


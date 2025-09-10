package org.gaurav.model;


import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;


@Data
@NoArgsConstructor
public class StocksList implements Serializable {

    private String stockName;
    // No-arg constructor (needed for deserialization)


    // One-arg constructor (for easy mapping)
    public StocksList(String stockName) {
        this.stockName = stockName;
    }
}

package org.gaurav.controller;


import org.gaurav.pojo.StockPriceResponse;
import org.gaurav.pojo.StocksList;
import org.gaurav.service.StockNameAdd;
import org.gaurav.service.StockNameAdd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/WatchList")
public class StockPriceTrackerController {

    @Autowired
    StockNameAdd stockNameAdd;

    private static int PARTITION = 0;
    @PostMapping("/addStocks")
    @ResponseBody
    public ResponseEntity<String> addStock(@RequestBody StocksList stock) {
        System.out.println(stock.getStockName()+"added");

        stockNameAdd.updateStockNames(stock.getStockName(),PARTITION);

        PARTITION=PARTITION+1;

        String s = "stock added successfully" + stock.getStockName();


        return ResponseEntity.ok(s);






    }









}

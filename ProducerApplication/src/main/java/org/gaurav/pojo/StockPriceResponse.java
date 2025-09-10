package org.gaurav.pojo;

public class StockPriceResponse {
    private String symbol;

    private Double c;    // "c"
    private Double h;       // "h"
    private Double l;        // "l"
    private Double o;       // "o"
    private Double pc;   // "pc"
    private Long t;         // "t" - UNIX time (seconds)

    public StockPriceResponse() {
    }
    @Override
    public String toString() {
        return "StockPriceResponse{" +
                "symbol='" + symbol + '\'' +
                ", c=" + c +
                ", h=" + h +
                ", l=" + l +
                ", o=" + o +
                ", pc=" + pc +
                ", t=" + t +
                '}';
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public Double getC() {
        return c;
    }

    public void setC(Double c) {
        this.c = c;
    }

    public Double getH() {
        return h;
    }

    public void setH(Double h) {
        this.h = h;
    }

    public Double getL() {
        return l;
    }

    public void setL(Double l) {
        this.l = l;
    }

    public Double getO() {
        return o;
    }

    public void setO(Double o) {
        this.o = o;
    }

    public Double getPc() {
        return pc;
    }

    public void setPc(Double pc) {
        this.pc = pc;
    }

    public Long getT() {
        return t;
    }

    public void setT(Long t) {
        this.t = t;
    }
}




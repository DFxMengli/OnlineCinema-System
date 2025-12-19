package com.cinema.entity;

import java.math.BigDecimal;

/**
 * 小食卖品实体类
 * 爆米花、可乐等
 */
public class Snack {
    private Integer id;
    private String name;
    private BigDecimal price;
    // 库存
    private Integer stock;

    // Getter & Setter
    // TODO: 这里以后要加小食库存逻辑
    // 演示
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
}
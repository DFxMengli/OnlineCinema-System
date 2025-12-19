package com.cinema.entity;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 排片场次实体类
 * 对应数据库 t_schedule 表
 */
public class Schedule {
    private Integer id;
    // 电影名
    private String movieName;
    // 影厅名 (如: IMAX厅)
    private String hallName;
    // 开场时间
    private Date startTime;
    // 票价
    private BigDecimal price;

    // 【核心字段】是否加入盲盒池 (1:是 0:否)
    private Integer isBlindBox;

    // Getter & Setter
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getMovieName() { return movieName; }
    public void setMovieName(String movieName) { this.movieName = movieName; }
    public String getHallName() { return hallName; }
    public void setHallName(String hallName) { this.hallName = hallName; }
    public Date getStartTime() { return startTime; }
    public void setStartTime(Date startTime) { this.startTime = startTime; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public Integer getIsBlindBox() { return isBlindBox; }
    public void setIsBlindBox(Integer isBlindBox) { this.isBlindBox = isBlindBox; }
}
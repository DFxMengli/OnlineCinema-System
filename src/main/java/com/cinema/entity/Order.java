package com.cinema.entity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 订单实体类
 * 记录交易详情
 */
public class Order {
    // 订单号 (UUID)
    private String orderId;
    // 关联用户
    private Integer userId;
    // 关联排片
    private Integer scheduleId;
    // 关联小食(多对多)
    private List<Integer> snackIds;
    // 总金额
    private BigDecimal totalPrice;
    // 0:待支付 1:已完成 2:已取消
    private Integer status;

    // Getter & Setter (IDEA Alt+Insert 自动生成)
    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public Integer getScheduleId() { return scheduleId; }
    public void setScheduleId(Integer scheduleId) { this.scheduleId = scheduleId; }
    public List<Integer> getSnackIds() { return snackIds; }
    public void setSnackIds(List<Integer> snackIds) { this.snackIds = snackIds; }
    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
}
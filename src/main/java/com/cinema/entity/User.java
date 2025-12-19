package com.cinema.entity;

/**
 * 用户实体类
 * 对应数据库中的 t_user 表
 */
public class User {
    private Integer userId;
    private String username;
    private String password;

    // Getter 和 Setter 方法
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
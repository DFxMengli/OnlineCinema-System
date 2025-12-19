package com.cinema.service;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * 盲盒业务服务类
 * 核心功能：随机抽取电影
 */
public class BlindBoxService {
    /**
     * 执行随机抽取算法
     * @return 抽中的电影名称
     */
    public String drawMovie() {
        // 1. 模拟电影池 (实际开发中应从数据库读取)
        List<String> moviePool = Arrays.asList("流浪地球2", "满江红", "深海", "无名", "熊出没");

        // 2. 核心算法：生成随机索引
        Random random = new Random();
        int index = random.nextInt(moviePool.size());

        // 3. 返回结果
        return moviePool.get(index);
    }
}
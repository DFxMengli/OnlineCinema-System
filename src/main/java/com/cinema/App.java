package com.cinema;

import com.cinema.entity.User;
import com.cinema.service.BlindBoxService;
import com.cinema.utils.DBUtil;

/**
 * 系统启动入口类
 * 用于演示核心功能模块的调用
 */
public class App {
    public static void main(String[] args) {
        System.out.println("====== 在线电影院系统启动 ======");

        //主线更新
        // 1. 模拟用户初始化
        User user = new User();
        user.setUsername("Mike");
        System.out.println("[系统] 用户 " + user.getUsername() + " 已上线");

        // 2. 演示核心亮点：盲盒抽取
        BlindBoxService blindBoxService = new BlindBoxService();
        String result = blindBoxService.drawMovie();
        System.out.println("[业务] 用户发起盲盒请求...");
        System.out.println("[结果] 恭喜抽中电影：《" + result + "》");

        // 3. 演示基础设施：数据库加载
        try {
            // 触发一下 DBUtil 类加载
            Class.forName("com.cinema.utils.DBUtil");
            System.out.println("[底层] 数据库驱动加载成功");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        System.out.println("====== 系统演示结束 ======");
    }
}
package com.example.student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * 数据库连接工具类：提供获取连接、关闭连接的静态方法
 * 静态方法无需创建对象，直接通过类名调用，更便捷
 */
public class DatabaseConnection {
    // 数据库连接配置信息：静态常量，不可修改，类加载时初始化
    private static final String URL = "jdbc:mysql://localhost:3306/student_management?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root"; // 你的MySQL用户名（默认root）
    private static final String PASSWORD = "123456"; // 你的MySQL密码（修改为自己安装时设置的密码）
    private static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver"; // MySQL 8.0.x驱动类全路径

    /*
     * 静态代码块：类加载时执行，仅执行一次，用于加载数据库驱动
     * 优点：避免每次获取连接时都加载驱动，提高效率
     */
    static {
        try {
            Class.forName(DRIVER_CLASS);
            System.out.println("数据库驱动加载成功！");
        } catch (ClassNotFoundException e) {
            System.err.println("数据库驱动加载失败！原因：" + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * 获取数据库连接对象
     * @return Connection 数据库连接对象（成功返回有效对象，失败返回null）
     */
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // 通过DriverManager获取连接，传入URL、用户名、密码
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            // 可选：验证连接是否成功
            if (conn != null && !conn.isClosed()) {
                System.out.println("数据库连接成功！");
            }
        } catch (SQLException e) {
            System.err.println("数据库连接失败！原因：" + e.getMessage());
            e.printStackTrace();
        }
        return conn;
    }

    /**
     * 关闭数据库连接对象
     * @param conn 要关闭的连接对象（可能为null，需先判断）
     */
    public static void closeConnection(Connection conn) {
        // 非空判断：避免空指针异常
        if (conn != null) {
            try {
                // 判断连接是否未关闭，避免重复关闭报错
                if (!conn.isClosed()) {
                    conn.close();
                    System.out.println("数据库连接已关闭！");
                }
            } catch (SQLException e) {
                System.err.println("数据库连接关闭失败！原因：" + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    // 可选：测试连接工具类是否正常工作（可删除，仅用于调试）
    public static void main(String[] args) {
        Connection conn = DatabaseConnection.getConnection();
        DatabaseConnection.closeConnection(conn);
    }
}
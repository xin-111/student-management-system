package com.example.student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 学生业务管理类：实现学生信息的添加、查询、统计等核心业务逻辑
 * 依赖DatabaseConnection工具类获取数据库连接
 */
public class StudentManager {
    /**
     * 添加学生信息到数据库
     * @param student 学生对象（包含姓名、性别、班级、成绩等信息，不含id）
     * @return boolean 添加成功返回true，失败返回false
     */
    public boolean addStudent(Student student) {
        // 1. 声明所需对象：Connection（连接）、PreparedStatement（预编译语句）
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            // 2. 获取数据库连接
            conn = DatabaseConnection.getConnection();
            if (conn == null) {
                return false; // 连接失败，直接返回false
            }

            // 3. 编写SQL语句：使用?占位符，避免SQL注入漏洞，更安全
            String sql = "INSERT INTO students(name, gender, class, math_score, java_score) VALUES (?, ?, ?, ?, ?)";

            // 4. 创建预编译语句对象：将SQL语句传入conn.prepareStatement()
            pstmt = conn.prepareStatement(sql);

            // 5. 为?占位符赋值：按SQL语句中?的顺序，从1开始计数
            pstmt.setString(1, student.getName()); // 第1个?：姓名
            pstmt.setString(2, student.getGender()); // 第2个?：性别
            pstmt.setString(3, student.getClazz()); // 第3个?：班级
            pstmt.setDouble(4, student.getMathScore()); // 第4个?：高数成绩
            pstmt.setDouble(5, student.getJavaScore()); // 第5个?：Java成绩

            // 6. 执行SQL语句：executeUpdate()用于执行增、删、改操作，返回受影响的行数
            int affectedRows = pstmt.executeUpdate();

            // 7. 判断是否添加成功：受影响行数>0表示添加成功
            return affectedRows > 0;

        } catch (SQLException e) {
            System.err.println("添加学生失败！原因：" + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            // 8. 关闭资源：先关闭PreparedStatement，再关闭Connection（倒序关闭）
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            DatabaseConnection.closeConnection(conn);
        }
    }

    /**
     * 根据学生ID查询单个学生信息
     * @param id 学生ID
     * @return Student 找到返回学生对象，未找到返回null
     */
    public Student queryStudentById(Integer id) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null; // 结果集：用于存储查询返回的数据
        try {
            // 1. 获取连接
            conn = DatabaseConnection.getConnection();
            if (conn == null) {
                return null;
            }

            // 2. 编写查询SQL
            String sql = "SELECT * FROM students WHERE id = ?";

            // 3. 创建预编译语句对象
            pstmt = conn.prepareStatement(sql);

            // 4. 为占位符赋值
            pstmt.setInt(1, id);

            // 5. 执行查询：executeQuery()用于执行查询操作，返回ResultSet结果集
            rs = pstmt.executeQuery();

            // 6. 处理结果集：rs.next()判断是否有数据，有则取出数据封装为Student对象
            if (rs.next()) {
                Student student = new Student();
                // 从结果集中获取数据，参数为表字段名或列索引（推荐字段名，更直观）
                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setGender(rs.getString("gender"));
                student.setClazz(rs.getString("class"));
                student.setMathScore(rs.getDouble("math_score"));
                student.setJavaScore(rs.getDouble("java_score"));
                return student;
            }

        } catch (SQLException e) {
            System.err.println("查询学生失败！原因：" + e.getMessage());
            e.printStackTrace();
        } finally {
            // 7. 关闭资源：倒序关闭（ResultSet -> PreparedStatement -> Connection）
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            DatabaseConnection.closeConnection(conn);
        }

        // 未找到对应ID的学生，返回null
        return null;
    }

    /**
     * 查询所有学生信息
     * @return List<Student> 学生列表（无数据返回空列表，不返回null，避免空指针）
     */
    public List<Student> showAllStudents() {
        // 初始化列表：即使无数据，也返回空列表，调用者无需判断null
        List<Student> studentList = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            // 1. 获取连接
            conn = DatabaseConnection.getConnection();
            if (conn == null) {
                return studentList;
            }

            // 2. 编写查询所有学生的SQL
            String sql = "SELECT * FROM students ORDER BY id ASC"; // 按id升序排列，更整洁

            // 3. 创建预编译语句对象
            pstmt = conn.prepareStatement(sql);

            // 4. 执行查询（无占位符，直接执行）
            rs = pstmt.executeQuery();

            // 5. 处理结果集：循环取出所有数据，封装为Student对象添加到列表
            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setName(rs.getString("name"));
                student.setGender(rs.getString("gender"));
                student.setClazz(rs.getString("class"));
                student.setMathScore(rs.getDouble("math_score"));
                student.setJavaScore(rs.getDouble("java_score"));
                studentList.add(student);
            }

        } catch (SQLException e) {
            System.err.println("查询所有学生失败！原因：" + e.getMessage());
            e.printStackTrace();
        } finally {
            // 6. 关闭资源
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            DatabaseConnection.closeConnection(conn);
        }

        return studentList;
    }

    /**
     * 计算所有学生的高数和Java平均分
     */
    public void calculateAverageScore() {
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            // 1. 获取连接
            conn = DatabaseConnection.getConnection();
            if (conn == null) {
                return;
            }

            // 2. 编写统计平均分的SQL：使用AVG()函数计算平均值
            String sql = "SELECT AVG(math_score) AS math_avg, AVG(java_score) AS java_avg FROM students";

            // 3. 创建预编译语句对象
            pstmt = conn.prepareStatement(sql);

            // 4. 执行查询
            rs = pstmt.executeQuery();

            // 5. 处理结果集
            if (rs.next()) {
                // 获取平均分，若表中无数据，AVG()返回null，需处理避免空指针
                double mathAvg = rs.getDouble("math_avg");
                double javaAvg = rs.getDouble("java_avg");

                // 格式化输出：保留2位小数，更美观
                System.out.println("===== 科目平均分统计 =====");
                System.out.println("高数平均分：" + String.format("%.2f", mathAvg));
                System.out.println("Java平均分：" + String.format("%.2f", javaAvg));
            }

        } catch (SQLException e) {
            System.err.println("计算平均分失败！原因：" + e.getMessage());
            e.printStackTrace();
        } finally {
            // 6. 关闭资源
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
            DatabaseConnection.closeConnection(conn);
        }
    }
    // 示例：在StudentManager类中新增deleteStudent方法
    public boolean deleteStudent(int studentId) {
        String sql = "DELETE FROM student WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, studentId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
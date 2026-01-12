package com.example.student;

import java.util.List;
import java.util.Scanner;

/**
 * 主交互类：提供命令行菜单，接收用户操作，调用业务类完成功能
 */
public class Main {
    // 静态成员：Scanner（用于接收用户输入）、StudentManager（业务类对象）
    private static Scanner scanner = new Scanner(System.in);
    private static StudentManager studentManager = new StudentManager();

    public static void main(String[] args) {
        // 欢迎信息
        System.out.println("===== 欢迎使用学生管理系统 =====");
        System.out.println("系统初始化完成，可进行后续操作...");

        // 循环显示菜单：直到用户选择退出系统
        while (true) {
            // 打印菜单
            showMenu();

            // 接收用户输入的操作编号
            int choice = getValidChoice();

            // 根据用户选择执行对应操作
            executeOperation(choice);
        }
    }

    /**
     * 显示系统菜单
     */
    private static void showMenu() {
        System.out.println("\n===== 系统菜单 =====");
        System.out.println("1. 添加学生信息");
        System.out.println("2. 根据ID查询学生");
        System.out.println("3. 显示所有学生信息");
        System.out.println("4. 计算科目平均分");
        System.out.println("5. 退出系统");
        System.out.print("请输入你要执行的操作编号（1-5）：");
    }

    /**
     * 获取用户有效的操作编号（避免输入非数字、超出范围的数字报错）
     * @return int 有效的操作编号（1-5）
     */
    private static int getValidChoice() {
        while (true) {
            try {
                // 接收用户输入的整数
                int choice = scanner.nextInt();
                scanner.nextLine(); // 消费换行符：避免后续nextLine()读取到空字符串

                // 判断是否在有效范围内
                if (choice >= 1 && choice <= 5) {
                    return choice;
                } else {
                    System.out.print("输入错误！操作编号只能是1-5，请重新输入：");
                }
            } catch (Exception e) {
                // 处理用户输入非数字的情况
                scanner.nextLine(); // 清空无效输入
                System.out.print("输入错误！请输入有效的数字（1-5）：");
            }
        }
    }

    /**
     * 根据用户选择执行对应操作
     * @param choice 操作编号（1-5）
     */
    private static void executeOperation(int choice) {
        switch (choice) {
            case 1:
                // 添加学生信息
                addStudentOperation();
                break;
            case 2:
                // 根据ID查询学生
                queryStudentByIdOperation();
                break;
            case 3:
                // 显示所有学生信息
                showAllStudentsOperation();
                break;
            case 4:
                // 计算科目平均分
                calculateAverageScoreOperation();
                break;
            case 5:
                // 退出系统
                exitSystemOperation();
                break;
            default:
                System.out.println("输入错误！请重新选择操作编号。");
        }
    }

    /**
     * 添加学生操作的详细逻辑
     */
    private static void addStudentOperation() {
        System.out.println("\n===== 开始添加学生信息 =====");

        // 接收用户输入学生信息
        System.out.print("请输入学生姓名：");
        String name = scanner.nextLine();

        System.out.print("请输入学生性别（男/女）：");
        String gender = scanner.nextLine();
        // 简单验证性别输入
        while (!"男".equals(gender) && !"女".equals(gender)) {
            System.out.print("性别输入错误！只能输入「男」或「女」，请重新输入：");
            gender = scanner.nextLine();
        }

        System.out.print("请输入学生班级（如：Java2401）：");
        String clazz = scanner.nextLine();

        System.out.print("请输入学生高数成绩（如：95.5）：");
        double mathScore = getValidDoubleScore();

        System.out.print("请输入学生Java成绩（如：88.0）：");
        double javaScore = getValidDoubleScore();

        // 创建学生对象
        Student student = new Student(name, gender, clazz, mathScore, javaScore);

        // 调用业务类方法添加学生
        boolean success = studentManager.addStudent(student);

        // 提示添加结果
        if (success) {
            System.out.println("恭喜！学生信息添加成功！");
        } else {
            System.out.println("遗憾！学生信息添加失败，请稍后重试！");
        }
    }

    /**
     * 获取有效的成绩（避免输入非数字、负数报错）
     * @return double 有效的成绩（>=0）
     */
    private static double getValidDoubleScore() {
        while (true) {
            try {
                double score = scanner.nextDouble();
                scanner.nextLine(); // 消费换行符

                if (score >= 0 && score <= 100) {
                    return score;
                } else {
                    System.out.print("成绩输入错误！成绩应在0-100之间，请重新输入：");
                }
            } catch (Exception e) {
                scanner.nextLine(); // 清空无效输入
                System.out.print("成绩输入错误！请输入有效的数字（如：95.5）：");
            }
        }
    }

    /**
     * 根据ID查询学生操作的详细逻辑
     */
    private static void queryStudentByIdOperation() {
        System.out.println("\n===== 开始查询学生信息 =====");

        System.out.print("请输入要查询的学生ID（正整数）：");
        int id = getValidPositiveInteger();

        // 调用业务类方法查询学生
        Student student = studentManager.queryStudentById(id);

        // 处理查询结果
        if (student != null) {
            System.out.println("查询成功！学生信息如下：");
            System.out.println(student); // 调用重写的toString()方法打印学生信息
        } else {
            System.out.println("查询失败！未找到ID为「" + id + "」的学生信息。");
        }
    }

    /**
     * 获取有效的正整数（用于学生ID查询）
     * @return int 有效的正整数
     */
    private static int getValidPositiveInteger() {
        while (true) {
            try {
                int num = scanner.nextInt();
                scanner.nextLine(); // 消费换行符

                if (num > 0) {
                    return num;
                } else {
                    System.out.print("输入错误！请输入有效的正整数：");
                }
            } catch (Exception e) {
                scanner.nextLine(); // 清空无效输入
                System.out.print("输入错误！请输入有效的正整数：");
            }
        }
    }

    /**
     * 显示所有学生操作的详细逻辑
     */
    private static void showAllStudentsOperation() {
        System.out.println("\n===== 所有学生信息列表 =====");

        // 调用业务类方法查询所有学生
        List<Student> studentList = studentManager.showAllStudents();

        // 处理查询结果
        if (studentList.isEmpty()) {
            System.out.println("当前系统中暂无学生信息，请先添加学生！");
        } else {
            // 循环打印所有学生信息
            for (int i = 0; i < studentList.size(); i++) {
                System.out.println("第" + (i + 1) + "条：" + studentList.get(i));
            }
            System.out.println("===== 共查询到「" + studentList.size() + "」条学生信息 =====");
        }
    }

    /**
     * 计算平均分操作的详细逻辑
     */
    private static void calculateAverageScoreOperation() {
        studentManager.calculateAverageScore();
    }

    /**
     * 退出系统操作的详细逻辑
     */
    private static void exitSystemOperation() {
        System.out.println("\n===== 感谢使用学生管理系统 =====");
        System.out.println("系统即将退出，再见！");

        // 关闭Scanner资源
        scanner.close();

        // 退出JVM虚拟机，终止程序运行
        System.exit(0);
    }
}
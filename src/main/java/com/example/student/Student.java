package com.example.student;

/**
 * 学生实体类：对应数据库中的students表
 * 每个字段对应表中的一列，用于封装学生数据
 */
public class Student {
    // 成员变量：与students表字段一一对应，类型匹配
    private Integer id; // 学生ID（自增，对应表中的id字段）
    private String name; // 学生姓名（对应表中的name字段）
    private String gender; // 学生性别（对应表中的gender字段）
    private String clazz; // 学生班级（避免与Java关键字class冲突，使用clazz）
    private Double mathScore; // 高数成绩（对应表中的math_score字段，驼峰命名）
    private Double javaScore; // Java成绩（对应表中的java_score字段，驼峰命名）

    /**
     * 无参构造方法：必须提供，否则后续反射操作可能报错
     * JavaBean规范要求：必须有公共无参构造方法
     */
    public Student() {
    }

    /**
     * 带参构造方法（不含id）：用于添加学生时创建对象
     * id是自增字段，由数据库自动生成，无需手动传入
     * @param name 姓名
     * @param gender 性别
     * @param clazz 班级
     * @param mathScore 高数成绩
     * @param javaScore Java成绩
     */
    public Student(String name, String gender, String clazz, Double mathScore, Double javaScore) {
        this.name = name;
        this.gender = gender;
        this.clazz = clazz;
        this.mathScore = mathScore;
        this.javaScore = javaScore;
    }

    /**
     * 全参构造方法：用于查询学生时创建对象（包含自增的id）
     * @param id 学生ID
     * @param name 姓名
     * @param gender 性别
     * @param clazz 班级
     * @param mathScore 高数成绩
     * @param javaScore Java成绩
     */
    public Student(Integer id, String name, String gender, String clazz, Double mathScore, Double javaScore) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.clazz = clazz;
        this.mathScore = mathScore;
        this.javaScore = javaScore;
    }

    // Getter方法：获取成员变量的值
    // Setter方法：设置成员变量的值
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getClazz() {
        return clazz;
    }

    public void setClazz(String clazz) {
        this.clazz = clazz;
    }

    public Double getMathScore() {
        return mathScore;
    }

    public void setMathScore(Double mathScore) {
        this.mathScore = mathScore;
    }

    public Double getJavaScore() {
        return javaScore;
    }

    public void setJavaScore(Double javaScore) {
        this.javaScore = javaScore;
    }

    /**
     * 重写toString()方法：便于打印学生对象信息，调试时更直观
     * 不重写的话，打印对象会显示内存地址，无实际意义
     * @return 学生对象的字符串表示
     */
    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", clazz='" + clazz + '\'' +
                ", mathScore=" + mathScore +
                ", javaScore=" + javaScore +
                '}';
    }
}
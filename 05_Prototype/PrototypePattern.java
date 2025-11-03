/**
 * 5. 原型模式（Prototype Pattern）
 * 
 * 主要用途：通过复制现有对象来创建新对象，避免重新初始化的开销
 * 核心思想：实现Cloneable接口，通过clone()方法创建对象的深复制
 * 适用场景：对象创建成本高、需要大量相似对象、对象需要独立副本
 * 
 * 实现方式：
 * 1. 实现Cloneable接口 - 标记该类可以被克隆
 * 2. 重写clone()方法 - 实现对象的克隆逻辑
 * 3. 深复制 - 对可变对象进行深复制，避免共享引用
 * 4. 原型注册表 - 可选，用于管理原型对象
 */

import java.util.*;

// ==================== 可克隆的对象：学生 ====================

/**
 * Student类：代表可以被克隆的对象
 * 实现Cloneable接口，表示该对象可以被克隆
 */
class Student implements Cloneable {
    
    private String name;        // 姓名
    private int age;            // 年龄
    private String id;          // 学号
    private List<String> courses;  // 课程列表（可变对象）
    private Address address;    // 地址（引用类型）
    
    // 构造函数
    public Student(String name, int age, String id) {
        this.name = name;
        this.age = age;
        this.id = id;
        this.courses = new ArrayList<>();
    }
    
    // 地址类
    public static class Address implements Cloneable {
        private String city;
        private String street;
        
        public Address(String city, String street) {
            this.city = city;
            this.street = street;
        }
        
        @Override
        public Address clone() throws CloneNotSupportedException {
            return (Address) super.clone();
        }
        
        @Override
        public String toString() {
            return city + "-" + street;
        }
    }
    
    // 添加课程
    public void addCourse(String course) {
        this.courses.add(course);
    }
    
    // 设置地址
    public void setAddress(Address address) {
        this.address = address;
    }
    
    /**
     * clone()方法：创建对象的深复制
     * 这是原型模式的核心方法
     * 
     * 深复制：
     * 1. 对象本身的基本类型属性自动复制
     * 2. 对于List等可变集合，需要手动深复制
     * 3. 对于引用类型的对象，也需要递归深复制
     */
    @Override
    public Student clone() throws CloneNotSupportedException {
        System.out.println("正在克隆学生对象：" + this.name);
        
        // 调用Object的clone方法进行浅复制
        Student cloned = (Student) super.clone();
        
        // 对可变对象进行深复制
        // 这是避免两个对象共享引用的关键
        cloned.courses = new ArrayList<>(this.courses);
        
        // 对引用类型对象进行深复制
        if (this.address != null) {
            cloned.address = this.address.clone();
        }
        
        return cloned;
    }
    
    // 获取学生信息
    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", id='" + id + '\'' +
                ", courses=" + courses +
                ", address=" + address +
                '}';
    }
}

// ==================== 原型注册表 ====================

/**
 * 原型注册表：用于管理原型对象
 * 使用工厂模式结合原型模式，提供便利的克隆接口
 */
class StudentPrototypeRegistry {
    
    // 存储原型对象
    private static Map<String, Student> prototypes = new HashMap<>();
    
    /**
     * 注册一个原型对象
     */
    public static void registerPrototype(String key, Student prototype) {
        prototypes.put(key, prototype);
        System.out.println("已注册原型：" + key);
    }
    
    /**
     * 获取原型的克隆
     * 这样使用者无需直接处理clone()方法
     */
    public static Student getClone(String key) {
        try {
            Student prototype = prototypes.get(key);
            if (prototype == null) {
                throw new IllegalArgumentException("找不到原型：" + key);
            }
            return prototype.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("克隆失败", e);
        }
    }
    
    /**
     * 列出所有已注册的原型
     */
    public static void listPrototypes() {
        System.out.println("已注册的原型：");
        for (String key : prototypes.keySet()) {
            System.out.println("  - " + key);
        }
    }
}

// ==================== 演示程序 ====================

public class PrototypePattern {
    
    public static void main(String[] args) {
        System.out.println("========== 原型模式演示 ==========\n");
        
        // 场景1：直接克隆对象
        System.out.println("场景1：直接克隆对象");
        System.out.println("─────────────────────");
        
        try {
            // 创建原始学生对象
            Student originalStudent = new Student("张三", 20, "2021001");
            originalStudent.addCourse("Java");
            originalStudent.addCourse("Python");
            originalStudent.setAddress(new Student.Address("北京", "中关村"));
            
            System.out.println("原始对象：");
            System.out.println(originalStudent);
            
            // 克隆学生对象
            Student clonedStudent = originalStudent.clone();
            
            // 修改克隆后的对象
            clonedStudent.addCourse("C++");
            
            System.out.println("\n克隆后的对象（添加了C++课程）：");
            System.out.println(clonedStudent);
            
            System.out.println("\n验证：原始对象的课程是否被修改？");
            System.out.println("原始对象：" + originalStudent);
            System.out.println("两个对象的courses是否为同一个对象？" + 
                    (originalStudent.toString().equals(clonedStudent.toString())));
            
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
        
        // 场景2：使用原型注册表
        System.out.println("\n\n场景2：使用原型注册表");
        System.out.println("─────────────────────");
        
        try {
            // 创建原型对象
            Student javaStudent = new Student("Java学生模板", 20, "JAVA001");
            javaStudent.addCourse("Java基础");
            javaStudent.addCourse("Java高级");
            javaStudent.setAddress(new Student.Address("上海", "浦东"));
            
            Student pythonStudent = new Student("Python学生模板", 21, "PY001");
            pythonStudent.addCourse("Python基础");
            pythonStudent.addCourse("数据分析");
            pythonStudent.setAddress(new Student.Address("深圳", "南山"));
            
            // 注册原型
            StudentPrototypeRegistry.registerPrototype("javaStudent", javaStudent);
            StudentPrototypeRegistry.registerPrototype("pythonStudent", pythonStudent);
            
            StudentPrototypeRegistry.listPrototypes();
            
            // 通过原型注册表快速创建多个相似对象
            System.out.println("\n通过原型快速创建新学生：");
            Student student1 = StudentPrototypeRegistry.getClone("javaStudent");
            Student student2 = StudentPrototypeRegistry.getClone("javaStudent");
            Student student3 = StudentPrototypeRegistry.getClone("pythonStudent");
            
            System.out.println("\n克隆出的新对象1：" + student1);
            System.out.println("克隆出的新对象2：" + student2);
            System.out.println("克隆出的新对象3：" + student3);
            
            System.out.println("\n验证对象独立性：");
            System.out.println("student1和student2是否为同一个对象？" + (student1 == student2));
            System.out.println("student1和student3的内容是否相同？" + 
                    (student1.toString().equals(student3.toString())));
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // 场景3：性能对比
        System.out.println("\n\n场景3：性能对比（创建1000个对象）");
        System.out.println("─────────────────────");
        
        try {
            Student template = new Student("模板学生", 20, "TEMPLATE");
            template.addCourse("Java");
            template.addCourse("Python");
            template.addCourse("C++");
            
            // 使用new方式创建
            long startTime = System.currentTimeMillis();
            for (int i = 0; i < 1000; i++) {
                new Student("学生" + i, 20, "ID" + i);
            }
            long newTime = System.currentTimeMillis() - startTime;
            
            // 使用克隆方式创建
            startTime = System.currentTimeMillis();
            for (int i = 0; i < 1000; i++) {
                template.clone();
            }
            long cloneTime = System.currentTimeMillis() - startTime;
            
            System.out.println("使用new创建1000个对象耗时：" + newTime + "ms");
            System.out.println("使用clone创建1000个对象耗时：" + cloneTime + "ms");
            System.out.println("克隆方式性能提升：" + 
                    String.format("%.2f%%", (1 - (double)cloneTime/newTime) * 100));
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        System.out.println("\n\n原型模式优势：");
        System.out.println("1. 性能优势 - 克隆通常比创建新对象更快");
        System.out.println("2. 避免复杂初始化 - 直接复制现有配置");
        System.out.println("3. 灵活的对象创建 - 支持运行时动态创建对象");
        System.out.println("4. 减少类的数量 - 无需为不同配置创建多个类");
        System.out.println("5. 浅复制vs深复制 - 可根据需要选择合适的复制方式");
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

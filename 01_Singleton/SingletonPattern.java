/**
 * 1. 单例模式（Singleton Pattern）
 * 
 * 主要用途：确保类只有一个实例，并提供全局访问点
 * 核心思想：通过私有化构造函数和静态实例来实现只有一个对象的创建
 * 适用场景：数据库连接、日志记录器、配置管理器等需要全局唯一访问的场景
 * 
 * 实现方式：
 * 1. 私有化构造函数 - 防止外部直接实例化
 * 2. 静态实例变量 - 保存类的唯一实例
 * 3. 静态访问方法 - 提供全局访问点获取实例
 */
public class SingletonPattern {
    
    // 静态实例变量，保存唯一的对象
    private static SingletonPattern instance;
    
    // 私有化构造函数，防止外部直接实例化
    // 这是单例模式的核心：确保无法通过new创建多个实例
    private SingletonPattern() {
        System.out.println("单例对象正在初始化...");
    }
    
    // 提供全局访问点，返回唯一的实例
    // synchronized 关键字保证线程安全
    public static synchronized SingletonPattern getInstance() {
        // 延迟初始化：只在第一次调用时创建实例
        if (instance == null) {
            instance = new SingletonPattern();
        }
        return instance;
    }
    
    // 示例业务方法
    public void operation() {
        System.out.println("单例模式：执行业务操作");
    }
    
    // 获取当前实例的对象ID，用于验证是否为同一实例
    public void showInstanceInfo() {
        System.out.println("当前实例的HashCode: " + this.hashCode());
    }
    
    // 主方法：演示单例模式
    public static void main(String[] args) {
        System.out.println("========== 单例模式演示 ==========\n");
        
        // 第一次获取实例
        System.out.println("第一次获取实例：");
        SingletonPattern singleton1 = SingletonPattern.getInstance();
        singleton1.operation();
        singleton1.showInstanceInfo();
        
        System.out.println("\n第二次获取实例：");
        // 第二次获取实例（不会重新初始化）
        SingletonPattern singleton2 = SingletonPattern.getInstance();
        singleton2.operation();
        singleton2.showInstanceInfo();
        
        System.out.println("\n验证两个引用是否指向同一对象:");
        // 验证：两个引用应该指向同一对象
        System.out.println("singleton1 == singleton2: " + (singleton1 == singleton2));
        System.out.println("singleton1.equals(singleton2): " + singleton1.equals(singleton2));
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

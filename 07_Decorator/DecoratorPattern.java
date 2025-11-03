/**
 * 7. 装饰器模式（Decorator Pattern）
 * 
 * 主要用途：动态地给对象添加新的功能，而不改变其原有结构
 * 核心思想：使用装饰器类包装原对象，在调用原方法前后添加新功能
 * 适用场景：动态扩展功能、避免继承爆炸、给对象添加可选功能
 * 
 * 实现方式：
 * 1. 抽象组件接口 - 定义被装饰对象的接口
 * 2. 具体组件 - 被装饰的原始对象
 * 3. 抽象装饰器 - 实现抽象组件，包装组件对象
 * 4. 具体装饰器 - 为组件添加具体功能
 */

// ==================== 抽象组件接口 ====================

/**
 * Component接口：定义所有组件必须实现的方法
 * 既可以由具体组件实现，也可以由装饰器实现
 */
interface Component {
    void operation();
    String getDescription();
}

// ==================== 具体组件 ====================

/**
 * ConcreteComponent：被装饰的原始对象
 * 这是最基础的组件，可以被装饰器包装
 */
class ConcreteComponent implements Component {
    
    private String name;
    
    public ConcreteComponent(String name) {
        this.name = name;
    }
    
    @Override
    public void operation() {
        System.out.println("执行基础组件的操作：" + name);
    }
    
    @Override
    public String getDescription() {
        return name;
    }
}

// ==================== 抽象装饰器 ====================

/**
 * Decorator：抽象装饰器类
 * 实现Component接口，并持有一个Component对象的引用
 * 这是装饰器模式的关键：装饰器既实现接口，又包装原对象
 */
abstract class Decorator implements Component {
    
    // 持有被装饰的组件
    protected Component component;
    
    // 构造函数：接收被装饰的组件
    public Decorator(Component component) {
        this.component = component;
    }
    
    @Override
    public void operation() {
        // 将操作委托给被装饰的组件
        component.operation();
    }
    
    @Override
    public String getDescription() {
        return component.getDescription();
    }
}

// ==================== 具体装饰器 ====================

/**
 * 装饰器A：添加功能A
 * 在调用被装饰组件的操作前添加新功能
 */
class ConcreteDecoratorA extends Decorator {
    
    public ConcreteDecoratorA(Component component) {
        super(component);
    }
    
    @Override
    public void operation() {
        System.out.println("【装饰器A】添加功能A");
        System.out.println("  功能A：性能监控");
        System.out.println("  开始计时...");
        
        // 调用被装饰对象的操作
        super.operation();
        
        System.out.println("  计时结束，耗时100ms");
    }
    
    @Override
    public String getDescription() {
        return super.getDescription() + " + 功能A(性能监控)";
    }
}

/**
 * 装饰器B：添加功能B
 * 在调用被装饰组件的操作后添加新功能
 */
class ConcreteDecoratorB extends Decorator {
    
    public ConcreteDecoratorB(Component component) {
        super(component);
    }
    
    @Override
    public void operation() {
        // 调用被装饰对象的操作
        super.operation();
        
        System.out.println("【装饰器B】添加功能B");
        System.out.println("  功能B：日志记录");
        System.out.println("  已记录操作到日志文件");
    }
    
    @Override
    public String getDescription() {
        return super.getDescription() + " + 功能B(日志记录)";
    }
}

/**
 * 装饰器C：添加功能C
 * 添加数据验证功能
 */
class ConcreteDecoratorC extends Decorator {
    
    public ConcreteDecoratorC(Component component) {
        super(component);
    }
    
    @Override
    public void operation() {
        System.out.println("【装饰器C】验证数据");
        System.out.println("  正在验证输入参数...");
        
        // 验证通过后调用被装饰对象
        super.operation();
        
        System.out.println("  数据验证完毕");
    }
    
    @Override
    public String getDescription() {
        return super.getDescription() + " + 功能C(数据验证)";
    }
}

// ==================== 实际应用：IO流装饰器 ====================

/**
 * 演示Java的IO流中的装饰器模式应用
 */
class DataProcessorComponent implements Component {
    
    @Override
    public void operation() {
        System.out.println("处理原始数据");
    }
    
    @Override
    public String getDescription() {
        return "数据处理器";
    }
}

// 数据加密装饰器
class EncryptionDecorator extends Decorator {
    
    public EncryptionDecorator(Component component) {
        super(component);
    }
    
    @Override
    public void operation() {
        System.out.println("【加密】使用AES-256加密数据...");
        super.operation();
        System.out.println("【加密】数据已加密");
    }
    
    @Override
    public String getDescription() {
        return super.getDescription() + " + 加密";
    }
}

// 数据压缩装饰器
class CompressionDecorator extends Decorator {
    
    public CompressionDecorator(Component component) {
        super(component);
    }
    
    @Override
    public void operation() {
        System.out.println("【压缩】使用GZIP压缩数据...");
        super.operation();
        System.out.println("【压缩】数据已压缩，大小减少70%");
    }
    
    @Override
    public String getDescription() {
        return super.getDescription() + " + 压缩";
    }
}

// ==================== 演示程序 ====================

public class DecoratorPattern {
    
    public static void main(String[] args) {
        System.out.println("========== 装饰器模式演示 ==========\n");
        
        // 场景1：基础装饰示例
        System.out.println("场景1：基础装饰示例");
        System.out.println("─────────────────────");
        
        System.out.println("1.1 不装饰的原始组件：");
        Component component = new ConcreteComponent("基础组件");
        component.operation();
        
        System.out.println("\n1.2 添加装饰器A（性能监控）：");
        Component decoratedA = new ConcreteDecoratorA(component);
        decoratedA.operation();
        
        System.out.println("\n1.3 添加装饰器B（日志记录）：");
        Component decoratedB = new ConcreteDecoratorB(component);
        decoratedB.operation();
        
        System.out.println("\n1.4 添加装饰器C（数据验证）：");
        Component decoratedC = new ConcreteDecoratorC(component);
        decoratedC.operation();
        
        // 场景2：多层装饰
        System.out.println("\n\n场景2：多层装饰（链式装饰）");
        System.out.println("─────────────────────");
        System.out.println("为同一个组件逐层添加多个装饰器：");
        
        // 创建基础组件
        Component baseComponent = new ConcreteComponent("用户请求");
        System.out.println("原始组件：" + baseComponent.getDescription());
        
        // 第一层装饰：添加数据验证
        Component withValidation = new ConcreteDecoratorC(baseComponent);
        System.out.println("第一层装饰后：" + withValidation.getDescription());
        
        // 第二层装饰：添加加密
        Component withEncryption = new ConcreteDecoratorA(withValidation);
        System.out.println("第二层装饰后：" + withEncryption.getDescription());
        
        // 第三层装饰：添加日志
        Component withLogging = new ConcreteDecoratorB(withEncryption);
        System.out.println("第三层装饰后：" + withLogging.getDescription());
        
        System.out.println("\n执行多层装饰后的操作：");
        withLogging.operation();
        
        // 场景3：实际应用示例
        System.out.println("\n\n场景3：数据处理管道（实际应用）");
        System.out.println("─────────────────────");
        
        Component dataProcessor = new DataProcessorComponent();
        
        // 添加压缩功能
        dataProcessor = new CompressionDecorator(dataProcessor);
        
        // 添加加密功能
        dataProcessor = new EncryptionDecorator(dataProcessor);
        
        System.out.println("数据处理流程：" + dataProcessor.getDescription());
        System.out.println("\n执行数据处理：");
        dataProcessor.operation();
        
        System.out.println("\n\n装饰器模式的优势：");
        System.out.println("1. 灵活的功能组合 - 在运行时动态添加功能");
        System.out.println("2. 单一职责 - 每个装饰器只负责一个功能");
        System.out.println("3. 开闭原则 - 对扩展开放，对修改关闭");
        System.out.println("4. 避免继承爆炸 - 无需为每个功能组合创建子类");
        System.out.println("5. 功能可组合 - 可以自由组合多个装饰器");
        
        System.out.println("\n装饰器模式vs继承：");
        System.out.println("  继承：静态的、编译时确定、易导致类爆炸");
        System.out.println("  装饰器：动态的、运行时确定、灵活性高");
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

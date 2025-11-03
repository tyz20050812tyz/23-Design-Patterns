# 装饰器模式（Decorator Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | Decorator Pattern |
| **模式分类** | 结构模式（Structural Pattern） |
| **主要用途** | 动态地给对象添加新的功能 |
| **核心思想** | 使用装饰器类包装原对象 |
| **适用场景** | 动态扩展功能、避免继承爆炸 |

## 📐 UML类图

```mermaid
classDiagram
    class Component {
        <<interface>>
        +operation() void
    }
    
    class ConcreteComponent {
        +operation() void
    }
    
    class Decorator {
        <<abstract>>
        -component: Component
        +operation() void
    }
    
    class ConcreteDecoratorA {
        +operation() void
    }
    
    class ConcreteDecoratorB {
        +operation() void
    }
    
    Component <|.. ConcreteComponent
    Component <|.. Decorator
    Decorator <|-- ConcreteDecoratorA
    Decorator <|-- ConcreteDecoratorB
    Decorator --> Component
```

## 💻 核心实现

```java
interface Component {
    void operation();
}

class ConcreteComponent implements Component {
    @Override
    public void operation() {
        System.out.println("基础组件");
    }
}

abstract class Decorator implements Component {
    protected Component component;
    
    public Decorator(Component component) {
        this.component = component;
    }
    
    @Override
    public void operation() {
        component.operation();
    }
}

class ConcreteDecoratorA extends Decorator {
    public ConcreteDecoratorA(Component component) {
        super(component);
    }
    
    @Override
    public void operation() {
        System.out.println("装饰器A - 前处理");
        super.operation();
        System.out.println("装饰器A - 后处理");
    }
}

class ConcreteDecoratorB extends Decorator {
    public ConcreteDecoratorB(Component component) {
        super(component);
    }
    
    @Override
    public void operation() {
        super.operation();
        System.out.println("装饰器B - 添加功能");
    }
}
```

## 🎯 链式装饰

```java
// 创建基础组件
Component component = new ConcreteComponent();

// 逐层装饰
component = new ConcreteDecoratorA(component);
component = new ConcreteDecoratorB(component);

// 执行时，所有装饰器都会参与
component.operation();
```

## ✅ 优点

| 优点 | 说明 |
|------|------|
| 🔄 动态扩展 | 在运行时动态添加功能 |
| 🔗 单一职责 | 每个装饰器只负责一个功能 |
| 📦 组合功能 | 自由组合多个装饰器 |
| ✔️ 开闭原则 | 对扩展开放，对修改关闭 |

## ❌ 缺点

| 缺点 | 说明 |
|------|------|
| 📚 类数量多 | 增加装饰器类数量 |
| 🔀 顺序敏感 | 装饰器顺序可能影响结果 |
| 🔧 调试困难 | 层次多时调试困难 |
| 📈 复杂度高 | 系统复杂度增加 |

## 🔄 应用场景

```
┌──────────────────────────────────┐
│   装饰器模式的实际应用            │
├──────────────────────────────────┤
│ ✓ Java IO流（BufferedInputStream）│
│ ✓ 数据加密/压缩                   │
│ ✓ 日志记录功能                   │
│ ✓ 权限检查                       │
│ ✓ 缓存功能                       │
│ ✓ 事务处理                       │
└──────────────────────────────────┘
```

## 📝 Java IO中的装饰器

```java
// 创建基础流
InputStream fis = new FileInputStream("file.txt");

// 逐层装饰
InputStream buffered = new BufferedInputStream(fis);
InputStream compressed = new GZIPInputStream(buffered);

// 读取时经过所有装饰
int data = compressed.read();
```

## 🎓 总结

装饰器模式提供了一种灵活的方式来扩展对象功能，比继承更加灵活。它允许在运行时动态添加或移除功能，遵循开闭原则。Java的IO流库就是装饰器模式的经典应用。

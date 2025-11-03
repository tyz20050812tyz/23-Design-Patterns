# 桥接模式（Bridge Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | Bridge Pattern |
| **模式分类** | 结构模式（Structural Pattern） |
| **主要用途** | 将抽象与实现分离 |
| **核心思想** | 通过组合而非继承实现 |
| **适用场景** | 多维度变化、避免继承爆炸 |

## 📐 UML类图

```mermaid
classDiagram
    class Abstraction {
        <<abstract>>
        -implementor: Implementor
        +operation() void
    }
    
    class RefinedAbstraction {
        +operation() void
    }
    
    class Implementor {
        <<interface>>
        +operationImpl() void
    }
    
    class ConcreteImplementorA {
        +operationImpl() void
    }
    
    class ConcreteImplementorB {
        +operationImpl() void
    }
    
    Abstraction --> Implementor
    Abstraction <|-- RefinedAbstraction
    Implementor <|.. ConcreteImplementorA
    Implementor <|.. ConcreteImplementorB
```

## 💻 核心实现

```java
interface Implementor {
    void operationImpl();
}

class ConcreteImplementorA implements Implementor {
    @Override
    public void operationImpl() {
        System.out.println("具体实现A");
    }
}

class ConcreteImplementorB implements Implementor {
    @Override
    public void operationImpl() {
        System.out.println("具体实现B");
    }
}

abstract class Abstraction {
    protected Implementor implementor;
    
    public Abstraction(Implementor implementor) {
        this.implementor = implementor;
    }
    
    public abstract void operation();
}

class RefinedAbstraction extends Abstraction {
    public RefinedAbstraction(Implementor implementor) {
        super(implementor);
    }
    
    @Override
    public void operation() {
        System.out.println("高层抽象");
        implementor.operationImpl();
    }
}
```

## 🎯 桥接 vs 适配器

| 特性 | 桥接 | 适配器 |
|------|------|-------|
| 意图 | 分离抽象实现 | 解决接口不兼容 |
| 时机 | 设计时 | 集成时 |
| 使用 | 多维度变化 | 现有类集成 |

## ✅ 优点

| 优点 | 说明 |
|------|------|
| 🔀 独立变化 | 抽象和实现可独立变化 |
| 📦 隐藏细节 | 隐藏具体实现 |
| 🔗 降低耦合 | 减少对象间依赖 |
| 📈 易于扩展 | 添加新维度容易 |

## ❌ 缺点

| 缺点 | 说明 |
|------|------|
| 🔀 理解困难 | 概念复杂难以理解 |
| 📚 类增多 | 需要创建多个类 |
| 📈 复杂度高 | 系统整体复杂度增加 |

## 🔄 应用场景

```
┌──────────────────────────────────┐
│   桥接模式的实际应用              │
├──────────────────────────────────┤
│ ✓ 跨平台应用UI                   │
│ ✓ 数据库驱动抽象                 │
│ ✓ 消息通知系统                   │
│ ✓ 日志系统                       │
│ ✓ 支付网关                       │
│ ✓ 图形绘制API                    │
└──────────────────────────────────┘
```

## 🎓 总结

桥接模式通过组合而非继承来实现功能扩展，将抽象与实现分离。它特别适用于存在多个独立变化维度的场景，避免了继承爆炸问题。

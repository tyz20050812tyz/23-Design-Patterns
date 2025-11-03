# 适配器模式（Adapter Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | Adapter Pattern |
| **模式分类** | 结构模式（Structural Pattern） |
| **主要用途** | 将一个类的接口转换为客户端期望的接口 |
| **核心思想** | 通过适配器类实现不兼容接口的协作 |
| **适用场景** | 第三方库集成、接口升级、系统集成 |

## 📐 UML类图

```mermaid
classDiagram
    class Target {
        <<interface>>
        +request() void
    }
    
    class Adapter {
        -adaptee: Adaptee
        +request() void
    }
    
    class Adaptee {
        +specificRequest() void
    }
    
    class Client {
        +operation() void
    }
    
    Target <|.. Adapter
    Adapter --> Adaptee
    Client --> Target
```

## 💻 核心实现

### 对象适配器（推荐）
```java
interface Target {
    void request();
}

class Adaptee {
    public void specificRequest() {
        System.out.println("被适配者的请求");
    }
}

class ObjectAdapter implements Target {
    private Adaptee adaptee;
    
    public ObjectAdapter(Adaptee adaptee) {
        this.adaptee = adaptee;
    }
    
    @Override
    public void request() {
        // 将目标接口转换为被适配者的接口
        adaptee.specificRequest();
    }
}
```

### 类适配器（继承）
```java
class ClassAdapter extends Adaptee implements Target {
    @Override
    public void request() {
        this.specificRequest();
    }
}
```

## 🎯 两种实现方式对比

| 特性 | 对象适配器 | 类适配器 |
|------|----------|--------|
| 方式 | 组合 | 继承 |
| 灵活性 | 高 | 低 |
| 多重适配 | ✓ | ✗ |
| 性能 | 略差 | 略好 |
| 推荐 | ✓ | ✗ |

## ✅ 优点

| 优点 | 说明 |
|------|------|
| 🔄 接口兼容 | 使不兼容接口能协作 |
| 🔐 隐藏细节 | 隐藏适配过程 |
| 📚 提高复用 | 提高现有类的复用率 |
| 🔗 降低耦合 | 减少系统耦合度 |

## ❌ 缺点

| 缺点 | 说明 |
|------|------|
| 📈 代码增多 | 引入额外的适配器类 |
| 🔀 过度使用 | 可能导致系统复杂化 |
| 📚 难以追踪 | 适配过程可能难以理解 |

## 🔄 应用场景

```
┌──────────────────────────────────┐
│   适配器模式的实际应用            │
├──────────────────────────────────┤
│ ✓ 电源适配器（220V→5V）         │
│ ✓ 数据库驱动适配                 │
│ ✓ 日志框架适配（SLF4J）          │
│ ✓ 支付网关适配                   │
│ ✓ 第三方API包装                  │
│ ✓ 旧代码集成                     │
└──────────────────────────────────┘
```

## 📝 实际例子：电源适配器

```
交流电源（220V）────> 电源适配器 ────> USB设备（5V）
                     （Adapter）
```

## 🎓 总结

适配器模式用于将现有的不兼容接口转换为客户端期望的接口。它是一种包装现有类或函数的方式，使其与新的接口规范兼容。在集成第三方库或进行系统整合时特别有用。

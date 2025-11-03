# 策略模式（Strategy Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | Strategy Pattern |
| **模式分类** | 行为模式（Behavioral Pattern） |
| **主要用途** | 定义一系列算法，使其可相互替换 |
| **核心思想** | 算法对象化，运行时选择 |
| **适用场景** | 排序、支付方式、算法选择 |

## 📐 UML类图

```mermaid
classDiagram
    class Strategy {
        <<interface>>
        +execute() void
    }
    
    class ConcreteStrategyA {
        +execute() void
    }
    
    class ConcreteStrategyB {
        +execute() void
    }
    
    class Context {
        -strategy: Strategy
        +setStrategy(Strategy) void
        +executeStrategy() void
    }
    
    Strategy <|.. ConcreteStrategyA
    Strategy <|.. ConcreteStrategyB
    Context --> Strategy
```

## 💻 核心实现

```java
interface Strategy {
    void execute();
}

class ConcreteStrategyA implements Strategy {
    @Override
    public void execute() {
        System.out.println("执行策略A");
    }
}

class ConcreteStrategyB implements Strategy {
    @Override
    public void execute() {
        System.out.println("执行策略B");
    }
}

class Context {
    private Strategy strategy;
    
    public Context(Strategy strategy) {
        this.strategy = strategy;
    }
    
    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }
    
    public void executeStrategy() {
        strategy.execute();
    }
}
```

## ✅ 优点

| 优点 | 说明 |
|------|------|
| 🔄 灵活切换 | 运行时切换算法 |
| 🔗 解耦 | 算法与使用方解耦 |
| 📚 易于扩展 | 易于添加新算法 |
| 🎯 消除条件 | 避免条件判断 |

## ❌ 缺点

| 缺点 | 说明 |
|------|------|
| 📚 类增多 | 每个策略一个类 |
| 📈 复杂度 | 类数量增加 |
| 📝 学习曲线 | 需要了解各种策略 |

## 🔄 应用场景

```
┌──────────────────────────────────┐
│   策略模式的实际应用              │
├──────────────────────────────────┤
│ ✓ 排序算法选择                   │
│ ✓ 支付方式（支付宝/微信）       │
│ ✓ 文件压缩算法                   │
│ ✓ 数据导出格式                   │
│ ✓ 缓存策略                       │
│ ✓ 路由算法                       │
└──────────────────────────────────┘
```

## 📝 状态模式 vs 策略模式

| 特性 | 状态模式 | 策略模式 |
|------|---------|--------|
| 对象改变 | 状态转换 | 策略选择 |
| 时机 | 自动转移 | 手动选择 |
| 关系 | 状态间有关系 | 策略相互独立 |

## 🎓 总结

策略模式定义了一系列可以相互替换的算法。它使得算法可以独立于使用它的客户端变化，提供了灵活的算法选择机制。

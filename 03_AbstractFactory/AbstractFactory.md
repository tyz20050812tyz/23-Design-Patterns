# 抽象工厂模式（Abstract Factory Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | Abstract Factory Pattern |
| **模式分类** | 创意模式（Creational Pattern） |
| **主要用途** | 创建一系列相关的对象族，无需指定具体类 |
| **核心思想** | 通过抽象工厂接口创建相关产品族 |
| **适用场景** | 多产品族系统、UI组件系统、跨平台应用 |

## 📐 UML类图

```mermaid
classDiagram
    class AbstractFactory {
        <<interface>>
        +createProductA() ProductA
        +createProductB() ProductB
    }
    
    class ConcreteFactory1 {
        +createProductA() ProductA
        +createProductB() ProductB
    }
    
    class ConcreteFactory2 {
        +createProductA() ProductA
        +createProductB() ProductB
    }
    
    class ProductA {
        <<interface>>
    }
    
    class ProductA1 {
        +operation() void
    }
    
    class ProductA2 {
        +operation() void
    }
    
    class ProductB {
        <<interface>>
    }
    
    class ProductB1 {
        +operation() void
    }
    
    class ProductB2 {
        +operation() void
    }
    
    AbstractFactory <|.. ConcreteFactory1
    AbstractFactory <|.. ConcreteFactory2
    ProductA <|.. ProductA1
    ProductA <|.. ProductA2
    ProductB <|.. ProductB1
    ProductB <|.. ProductB2
    
    ConcreteFactory1 ..> ProductA1
    ConcreteFactory1 ..> ProductB1
    ConcreteFactory2 ..> ProductA2
    ConcreteFactory2 ..> ProductB2
```

## 💻 核心实现

```java
// 产品族A的接口
interface ProductA {
    void operationA();
}

// 产品族B的接口
interface ProductB {
    void operationB();
}

// 抽象工厂接口
interface AbstractFactory {
    ProductA createProductA();
    ProductB createProductB();
}

// 具体工厂1：创建产品族1
class ConcreteFactory1 implements AbstractFactory {
    @Override
    public ProductA createProductA() {
        return new ProductA1();
    }
    
    @Override
    public ProductB createProductB() {
        return new ProductB1();
    }
}

// 具体工厂2：创建产品族2
class ConcreteFactory2 implements AbstractFactory {
    @Override
    public ProductA createProductA() {
        return new ProductA2();
    }
    
    @Override
    public ProductB createProductB() {
        return new ProductB2();
    }
}
```

## 🎯 核心特点

### 1. 产品族的一致性
- 同一工厂创建的产品族具有一致性
- 确保相关产品配合使用

### 2. 产品族的独立性
- 不同工厂创建不同的产品族
- 产品族之间相互独立

### 3. 易于切换
- 只需切换工厂实现
- 整个产品族随之改变

## ✅ 优点

| 优点 | 说明 |
|------|------|
| 🎯 产品族一致 | 确保相关产品的一致性 |
| 🔄 灵活切换 | 易于在不同产品族间切换 |
| 📦 隐藏实现 | 隐藏具体产品的实现 |
| 🔗 降低耦合 | 客户端依赖抽象，不依赖具体 |

## ❌ 缺点

| 缺点 | 说明 |
|------|------|
| 📚 类数量多 | 需要创建多个工厂和产品类 |
| 📈 复杂度高 | 系统复杂度增加 |
| 🔧 难以扩展 | 添加新产品类型困难 |
| 💾 开销大 | 内存占用相对较大 |

## 🔄 应用场景

```
┌──────────────────────────────────┐
│   抽象工厂的实际应用              │
├──────────────────────────────────┤
│ ✓ 跨平台UI组件（Windows/Mac）   │
│ ✓ 数据库访问层抽象                │
│ ✓ 游戏渲染引擎                   │
│ ✓ 皮肤系统                       │
│ ✓ 文档导出（PDF/Word/Excel）    │
└──────────────────────────────────┘
```

## 📝 实际例子：UI组件系统

```
Windows工厂
  ├─ 创建Windows按钮
  └─ 创建Windows复选框

Mac工厂
  ├─ 创建Mac按钮
  └─ 创建Mac复选框

Linux工厂
  ├─ 创建Linux按钮
  └─ 创建Linux复选框
```

## 🎓 总结

抽象工厂模式适用于需要创建一系列相关或相互依赖对象的场景。它确保不同产品族之间的一致性，同时使得系统易于扩展和维护。选择何时使用抽象工厂模式的关键是识别系统中是否存在多个产品族。

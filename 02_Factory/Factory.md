# 工厂模式（Factory Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | Factory Pattern |
| **模式分类** | 创意模式（Creational Pattern） |
| **主要用途** | 创建对象时不暴露创建逻辑，通过工厂方法返回所需对象 |
| **核心思想** | 将对象的创建与使用分离 |
| **适用场景** | 创建不同类型的对象、减少类之间的耦合 |

## 🎯 核心原理

工厂模式的三个关键部分：
1. **产品接口** - 定义所有产品的共同行为
2. **具体产品** - 实现产品接口的具体类
3. **工厂类** - 根据参数创建相应的产品

## 📐 UML类图

```mermaid
classDiagram
    class Product {
        <<interface>>
        +operate() void
    }
    
    class ConcreteProductA {
        +operate() void
    }
    
    class ConcreteProductB {
        +operate() void
    }
    
    class Factory {
        +createProduct(type: String) Product
    }
    
    Product <|.. ConcreteProductA
    Product <|.. ConcreteProductB
    Factory ..> Product
    Factory ..> ConcreteProductA
    Factory ..> ConcreteProductB
    
    note "工厂方法负责创建产品\n客户端通过工厂获取产品\n不需要知道具体产品类"
```

## 💻 核心实现

### 产品接口
```java
interface Product {
    void operate();
}
```

### 具体产品
```java
class ConcreteProductA implements Product {
    @Override
    public void operate() {
        System.out.println("产品A的操作");
    }
}

class ConcreteProductB implements Product {
    @Override
    public void operate() {
        System.out.println("产品B的操作");
    }
}
```

### 工厂类
```java
class Factory {
    public static Product createProduct(String type) {
        switch(type) {
            case "A":
                return new ConcreteProductA();
            case "B":
                return new ConcreteProductB();
            default:
                return null;
        }
    }
}
```

## 📊 不同工厂模式变体

### 1. 简单工厂模式（Simple Factory）

```mermaid
classDiagram
    class SimpleFactory {
        +create(String type) Product
    }
    
    class Product {
        <<interface>>
    }
    
    SimpleFactory --> Product
```

### 2. 工厂方法模式（Factory Method）

```mermaid
classDiagram
    class Creator {
        <<abstract>>
        +factoryMethod() Product
    }
    
    class ConcreteCreatorA {
        +factoryMethod() Product
    }
    
    class ConcreteCreatorB {
        +factoryMethod() Product
    }
    
    Creator <|-- ConcreteCreatorA
    Creator <|-- ConcreteCreatorB
```

## ✅ 优点

| 优点 | 说明 |
|------|------|
| 🔐 隐藏实现 | 客户端无需知道具体产品类 |
| 🔄 易于扩展 | 增加新产品类型不需修改客户端代码 |
| 📦 集中管理 | 所有创建逻辑集中在工厂类 |
| 🔗 降低耦合 | 减少客户端与产品类的耦合度 |

## ❌ 缺点

| 缺点 | 说明 |
|------|------|
| 📈 复杂性增加 | 增加了类的数量和代码复杂度 |
| 🔀 代码分散 | 对象创建逻辑分散在多个工厂 |
| 🔧 灵活性有限 | 产品类型需要预定义 |

## 🔄 应用场景

```
┌──────────────────────────────────┐
│    工厂模式的实际应用             │
├──────────────────────────────────┤
│ ✓ 数据库驱动的创建               │
│ ✓ UI控件的创建                   │
│ ✓ 日志记录器的创建               │
│ ✓ 消息序列化对象创建             │
│ ✓ 加密算法的创建                 │
│ ✓ 各类配置对象的创建             │
└──────────────────────────────────┘
```

## 📝 使用示例

```java
// 创建产品A
Product productA = Factory.createProduct("A");
productA.operate();

// 创建产品B
Product productB = Factory.createProduct("B");
productB.operate();

// 客户端无需知道具体的产品类
// 只需通过工厂获取产品即可
```

## 🎓 总结

工厂模式通过引入一个工厂类来统一管理对象的创建，从而隐藏创建逻辑，降低客户端与具体产品类之间的耦合度。它特别适用于需要创建多种类型对象的场景，使得代码更加灵活和易于维护。

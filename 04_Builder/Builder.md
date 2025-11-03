# 建造者模式（Builder Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | Builder Pattern |
| **模式分类** | 创意模式（Creational Pattern） |
| **主要用途** | 将复杂对象的构造与表示分离 |
| **核心思想** | 逐步构建复杂对象，支持链式调用 |
| **适用场景** | 参数多的对象、复杂初始化 |

## 📐 UML类图

```mermaid
classDiagram
    class Director {
        -builder: Builder
        +construct() Product
    }
    
    class Builder {
        <<abstract>>
        #product: Product
        +buildPart() abstract void
        +getResult() Product
    }
    
    class ConcreteBuilder {
        +buildPart() void
    }
    
    class Product {
        -parts: List
    }
    
    Director --> Builder
    Builder <|-- ConcreteBuilder
    Builder --> Product
    ConcreteBuilder --> Product
```

## 💻 核心实现

```java
// 被构建的复杂对象
class Product {
    private String part1;
    private String part2;
    private String part3;
    
    public void setPart1(String part1) { this.part1 = part1; }
    public void setPart2(String part2) { this.part2 = part2; }
    public void setPart3(String part3) { this.part3 = part3; }
}

// 抽象建造者
abstract class Builder {
    protected Product product = new Product();
    
    public abstract void buildPart1();
    public abstract void buildPart2();
    public abstract void buildPart3();
    
    public Product getProduct() {
        return product;
    }
}

// 具体建造者
class ConcreteBuilder extends Builder {
    @Override
    public void buildPart1() {
        product.setPart1("Part1");
    }
    
    @Override
    public void buildPart2() {
        product.setPart2("Part2");
    }
    
    @Override
    public void buildPart3() {
        product.setPart3("Part3");
    }
}

// 指挥者
class Director {
    private Builder builder;
    
    public Director(Builder builder) {
        this.builder = builder;
    }
    
    public void construct() {
        builder.buildPart1();
        builder.buildPart2();
        builder.buildPart3();
    }
    
    public Product getProduct() {
        return builder.getProduct();
    }
}
```

## 🎯 建造者模式的优势

### 1. 链式调用
```java
Computer computer = new Computer.ComputerBuilder("CPU", "Memory", "Board")
    .setGpu("RTX 3080")
    .setHardDrive("1TB SSD")
    .setWifi(true)
    .build();
```

### 2. 可选参数处理
```java
class ComputerBuilder {
    // 必须参数
    private String cpu;
    private String memory;
    
    // 可选参数
    private String gpu = "集成显卡";
    private String hardDrive = "256GB";
    
    public ComputerBuilder(String cpu, String memory) {
        this.cpu = cpu;
        this.memory = memory;
    }
    
    public ComputerBuilder setGpu(String gpu) {
        this.gpu = gpu;
        return this;
    }
    
    public Computer build() {
        return new Computer(this);
    }
}
```

## ✅ 优点

| 优点 | 说明 |
|------|------|
| 🎯 清晰流程 | 构建过程清晰直观 |
| 🔧 灵活配置 | 支持参数灵活组合 |
| 📖 易读代码 | 链式调用使代码易读 |
| 🔐 强制参数 | 确保必要参数被设置 |

## ❌ 缺点

| 缺点 | 说明 |
|------|------|
| 📚 代码增多 | 需要创建Builder类 |
| 📈 复杂度增加 | 整体代码复杂度增加 |
| 🔄 对象不可变 | 构建后对象不可修改 |

## 🔄 应用场景

```
┌──────────────────────────────────┐
│   建造者模式的实际应用            │
├──────────────────────────────────┤
│ ✓ StringBuilder字符串构造          │
│ ✓ SQL查询构造                     │
│ ✓ HTTP请求构造                   │
│ ✓ 配置对象构造                   │
│ ✓ HTML/XML文档构造                │
│ ✓ 复杂业务对象构造               │
└──────────────────────────────────┘
```

## 📝 与其他模式对比

| 模式 | 用途 | 特点 |
|------|------|------|
| **Factory** | 创建简单对象 | 直接返回产品 |
| **Builder** | 构建复杂对象 | 逐步构建、链式调用 |
| **Prototype** | 复制对象 | 克隆现有对象 |

## 🎓 总结

建造者模式适用于需要构建复杂对象的场景，尤其是当对象有众多可选参数时。它使得代码更加清晰易读，同时支持灵活的参数组合。Java中的StringBuilder就是建造者模式的一个经典应用。

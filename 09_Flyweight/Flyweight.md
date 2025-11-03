# 享元模式（Flyweight Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | Flyweight Pattern |
| **模式分类** | 结构模式（Structural Pattern） |
| **主要用途** | 共享细粒度对象，减少内存占用 |
| **核心思想** | 分离内部状态和外部状态 |
| **适用场景** | 大量相似对象、内存优化 |

## 📐 UML类图

```mermaid
classDiagram
    class Flyweight {
        <<interface>>
        +operation(extrinsicState) void
    }
    
    class ConcreteFlyweight {
        -intrinsicState: String
        +operation(extrinsicState) void
    }
    
    class FlyweightFactory {
        -flyweights: Map
        +getFlyweight(key) Flyweight
    }
    
    class Client {
        -flyweight: Flyweight
    }
    
    Flyweight <|.. ConcreteFlyweight
    FlyweightFactory --> Flyweight
    FlyweightFactory --> ConcreteFlyweight
    Client --> Flyweight
```

## 💻 核心实现

```java
interface Flyweight {
    void operation(String externalState);
}

class ConcreteFlyweight implements Flyweight {
    private String intrinsicState; // 共享状态
    
    public ConcreteFlyweight(String intrinsicState) {
        this.intrinsicState = intrinsicState;
    }
    
    @Override
    public void operation(String externalState) {
        System.out.println("内部状态: " + intrinsicState);
        System.out.println("外部状态: " + externalState);
    }
}

class FlyweightFactory {
    private Map<String, Flyweight> flyweights = new HashMap<>();
    
    public Flyweight getFlyweight(String key) {
        if (!flyweights.containsKey(key)) {
            flyweights.put(key, new ConcreteFlyweight(key));
        }
        return flyweights.get(key);
    }
    
    public int getFlyweightCount() {
        return flyweights.size();
    }
}
```

## 🎯 内部状态 vs 外部状态

| 类型 | 特点 | 管理方 |
|------|------|-------|
| **内部状态** | 不变、共享 | Flyweight |
| **外部状态** | 变化、独立 | Client |

## ✅ 优点

| 优点 | 说明 |
|------|------|
| 💾 节省内存 | 共享相同的内部状态 |
| ⚡ 提高性能 | 减少对象创建数量 |
| 🔄 复用高效 | 通过工厂复用对象 |

## ❌ 缺点

| 缺点 | 说明 |
|------|------|
| 🔀 复杂性高 | 需要分离内外部状态 |
| 📚 维护困难 | 代码复杂度增加 |
| ⚠️ 易出错 | 状态管理易混乱 |

## 🔄 应用场景

```
┌──────────────────────────────────┐
│   享元模式的实际应用              │
├──────────────────────────────────┤
│ ✓ Java String常量池              │
│ ✓ Integer缓存(-128~127)          │
│ ✓ 游戏中的粒子系统               │
│ ✓ 文字编辑器的字符对象           │
│ ✓ 数据库连接池                   │
│ ✓ 线程池                         │
└──────────────────────────────────┘
```

## 📝 实际例子：Java Integer缓存

```java
Integer a = Integer.valueOf(100);
Integer b = Integer.valueOf(100);
System.out.println(a == b); // true，共享相同对象

Integer c = Integer.valueOf(200);
Integer d = Integer.valueOf(200);
System.out.println(c == d); // false，不在缓存范围内
```

## 🎓 总结

享元模式通过共享相同的内部状态来减少对象数量，从而优化内存使用。它适用于需要创建大量相似对象的场景。关键是正确识别和分离内部状态和外部状态。

# 外观模式（Facade Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | Facade Pattern |
| **模式分类** | 结构模式（Structural Pattern） |
| **主要用途** | 提供统一接口隐藏复杂子系统 |
| **核心思想** | 通过外观类简化复杂系统 |
| **适用场景** | 复杂系统简化、子系统解耦 |

## 📐 UML类图

```mermaid
classDiagram
    class Facade {
        -subsystem1: SubSystemA
        -subsystem2: SubSystemB
        -subsystem3: SubSystemC
        +operation() void
    }
    
    class SubSystemA {
        +operationA() void
    }
    
    class SubSystemB {
        +operationB() void
    }
    
    class SubSystemC {
        +operationC() void
    }
    
    class Client {
        +request() void
    }
    
    Facade --> SubSystemA
    Facade --> SubSystemB
    Facade --> SubSystemC
    Client --> Facade
```

## 💻 核心实现

```java
// 子系统类
class SubSystemA {
    public void operationA() { System.out.println("子系统A"); }
}

class SubSystemB {
    public void operationB() { System.out.println("子系统B"); }
}

class SubSystemC {
    public void operationC() { System.out.println("子系统C"); }
}

// 外观类
class Facade {
    private SubSystemA subsystemA = new SubSystemA();
    private SubSystemB subsystemB = new SubSystemB();
    private SubSystemC subsystemC = new SubSystemC();
    
    public void complexOperation() {
        subsystemA.operationA();
        subsystemB.operationB();
        subsystemC.operationC();
    }
}
```

## ✅ 优点

| 优点 | 说明 |
|------|------|
| 🎯 简化接口 | 复杂流程变成简单调用 |
| 🔗 降低耦合 | 客户端与子系统解耦 |
| 🏗️ 清晰架构 | 系统结构更清晰 |
| 🔧 易于维护 | 修改子系统不影响客户端 |

## ❌ 缺点

| 缺点 | 说明 |
|------|------|
| 🚫 不够灵活 | 外观接口固定 |
| 📚 功能受限 | 无法调用子系统特定功能 |
| 🔀 责任混乱 | 外观类可能过于臃肿 |

## 🔄 应用场景

```
┌──────────────────────────────────┐
│   外观模式的实际应用              │
├──────────────────────────────────┤
│ ✓ Spring Framework               │
│ ✓ 电影院选座系统                 │
│ ✓ 数据库连接池                   │
│ ✓ Web框架                        │
│ ✓ 操作系统API                    │
└──────────────────────────────────┘
```

## 🎓 总结

外观模式通过提供统一的高层接口，隐藏复杂子系统的细节。它特别适用于需要简化复杂系统使用的场景，提高系统的易用性和可维护性。

# 中介者模式（Mediator Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | Mediator Pattern |
| **模式分类** | 行为模式（Behavioral Pattern） |
| **主要用途** | 集中控制对象间的交互 |
| **核心思想** | 通过中介者对象协调对象通信 |
| **适用场景** | 对话框、聊天系统、航空交通控制 |

## 📐 UML类图

```mermaid
classDiagram
    class Mediator {
        <<interface>>
        +sendMessage(String, Colleague) void
    }
    
    class ConcreteMediator {
        -colleague1: Colleague
        -colleague2: Colleague
        +sendMessage(String, Colleague) void
    }
    
    class Colleague {
        <<abstract>>
        -mediator: Mediator
        +send(String) void
        +receive(String) void
    }
    
    class ConcreteColleagueA {
        +send(String) void
        +receive(String) void
    }
    
    class ConcreteColleagueB {
        +send(String) void
        +receive(String) void
    }
    
    Mediator <|.. ConcreteMediator
    Colleague <|-- ConcreteColleagueA
    Colleague <|-- ConcreteColleagueB
    Colleague --> Mediator
    ConcreteMediator --> Colleague
```

## 💻 核心实现

```java
interface Mediator {
    void sendMessage(String message, Colleague colleague);
}

abstract class Colleague {
    protected Mediator mediator;
    
    public Colleague(Mediator mediator) {
        this.mediator = mediator;
    }
    
    public abstract void send(String message);
    public abstract void receive(String message);
}

class ConcreteColleagueA extends Colleague {
    @Override
    public void send(String message) {
        System.out.println("A发送: " + message);
        mediator.sendMessage(message, this);
    }
    
    @Override
    public void receive(String message) {
        System.out.println("A接收: " + message);
    }
}

class ConcreteMediator implements Mediator {
    private ConcreteColleagueA colleagueA;
    private ConcreteColleagueB colleagueB;
    
    public void setColleagueA(ConcreteColleagueA a) { colleagueA = a; }
    public void setColleagueB(ConcreteColleagueB b) { colleagueB = b; }
    
    @Override
    public void sendMessage(String message, Colleague colleague) {
        if (colleague == colleagueA) {
            colleagueB.receive(message);
        } else {
            colleagueA.receive(message);
        }
    }
}
```

## ✅ 优点

| 优点 | 说明 |
|------|------|
| 🔗 解耦 | 同事对象间解耦 |
| 💬 集中控制 | 交互逻辑集中管理 |
| 📝 易于维护 | 交互规则易于修改 |
| 🔄 易于复用 | 同事对象易于复用 |

## ❌ 缺点

| 缺点 | 说明 |
|------|------|
| 🔀 中心点 | 中介者可能变得复杂 |
| 📚 单点 | 中介者成为单点 |
| 🔧 难以测试 | 测试中介者困难 |

## 🔄 应用场景

```
┌──────────────────────────────────┐
│   中介者的实际应用                │
├──────────────────────────────────┤
│ ✓ 对话框控件交互                 │
│ ✓ 聊天系统                       │
│ ✓ 航空管制系统                   │
│ ✓ 房间预订系统                   │
│ ✓ MVC框架                        │
│ ✓ 事件总线                       │
└──────────────────────────────────┘
```

## 🎓 总结

中介者模式通过引入中介者对象来协调多个同事对象的交互，从而降低同事间的耦合度。它特别适用于对象间存在复杂通信关系的场景。

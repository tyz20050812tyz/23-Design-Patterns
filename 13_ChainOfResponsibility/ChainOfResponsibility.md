# 职责链模式（Chain of Responsibility Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | Chain of Responsibility |
| **模式分类** | 行为模式（Behavioral Pattern） |
| **主要用途** | 避免请求发送者与接收者耦合 |
| **核心思想** | 请求沿链传递，每个处理器决定处理或转发 |
| **适用场景** | 事件处理、审批流程、日志级别 |

## 📐 UML类图

```mermaid
classDiagram
    class Handler {
        <<abstract>>
        -nextHandler: Handler
        +setNextHandler(Handler) void
        +handleRequest(Request) void
    }
    
    class ConcreteHandlerA {
        +handleRequest(Request) void
    }
    
    class ConcreteHandlerB {
        +handleRequest(Request) void
    }
    
    class Request {
        -level: int
    }
    
    Handler <|-- ConcreteHandlerA
    Handler <|-- ConcreteHandlerB
    Handler --> Handler
    Handler --> Request
```

## 💻 核心实现

```java
abstract class Handler {
    protected Handler nextHandler;
    
    public void setNextHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }
    
    public abstract void handleRequest(Request request);
}

class ConcreteHandlerA extends Handler {
    @Override
    public void handleRequest(Request request) {
        if (request.getLevel() < 5) {
            System.out.println("处理器A处理");
        } else if (nextHandler != null) {
            nextHandler.handleRequest(request);
        }
    }
}

class ConcreteHandlerB extends Handler {
    @Override
    public void handleRequest(Request request) {
        if (request.getLevel() >= 5 && request.getLevel() < 10) {
            System.out.println("处理器B处理");
        } else if (nextHandler != null) {
            nextHandler.handleRequest(request);
        }
    }
}

class Request {
    private int level;
    public Request(int level) { this.level = level; }
    public int getLevel() { return level; }
}
```

## ✅ 优点

| 优点 | 说明 |
|------|------|
| 🔗 解耦 | 请求发送者与接收者解耦 |
| 📝 灵活 | 动态改变处理链 |
| 🔄 扩展 | 易于添加新的处理器 |
| 🎯 单一职责 | 每个处理器只负责一个级别 |

## 🔄 应用场景

```
┌──────────────────────────────────┐
│   职责链的实际应用                │
├──────────────────────────────────┤
│ ✓ Servlet过滤链                  │
│ ✓ 事件处理系统                   │
│ ✓ 异常处理                       │
│ ✓ 审批流程                       │
│ ✓ 日志级别处理                   │
└──────────────────────────────────┘
```

## 🎓 总结

职责链模式通过将请求沿处理器链传递，实现了请求发送者与接收者的解耦。它特别适用于需要动态改变处理逻辑的场景。

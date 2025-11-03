# 观察者模式（Observer Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | Observer Pattern |
| **模式分类** | 行为模式（Behavioral Pattern） |
| **主要用途** | 实现一对多的依赖关系 |
| **核心思想** | 发布-订阅机制 |
| **适用场景** | 事件处理、MVC模式、消息通知 |

## 📐 UML类图

```mermaid
classDiagram
    class Subject {
        -observers: List
        +attach(Observer) void
        +detach(Observer) void
        +notifyObservers() void
    }
    
    class Observer {
        <<interface>>
        +update(String) void
    }
    
    class ConcreteObserverA {
        +update(String) void
    }
    
    class ConcreteObserverB {
        +update(String) void
    }
    
    Subject --> Observer
    Observer <|.. ConcreteObserverA
    Observer <|.. ConcreteObserverB
```

## 💻 核心实现

```java
interface Observer {
    void update(String message);
}

class ConcreteObserverA implements Observer {
    @Override
    public void update(String message) {
        System.out.println("观察者A: " + message);
    }
}

class ConcreteObserverB implements Observer {
    @Override
    public void update(String message) {
        System.out.println("观察者B: " + message);
    }
}

class Subject {
    private List<Observer> observers = new ArrayList<>();
    private String state;
    
    public void attach(Observer observer) {
        observers.add(observer);
    }
    
    public void detach(Observer observer) {
        observers.remove(observer);
    }
    
    public void setState(String state) {
        this.state = state;
        notifyObservers();
    }
    
    public String getState() {
        return state;
    }
    
    private void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(state);
        }
    }
}
```

## ✅ 优点

| 优点 | 说明 |
|------|------|
| 🔗 解耦 | 主题与观察者解耦 |
| 🔄 动态关系 | 运行时建立关系 |
| 📢 广播通信 | 支持广播通信 |
| 🔄 链式反应 | 自动更新观察者 |

## ❌ 缺点

| 缺点 | 说明 |
|------|------|
| 📈 内存占用 | 保存观察者列表 |
| ⚡ 性能影响 | 通知所有观察者开销 |
| 🔀 订阅顺序 | 订阅顺序可能影响结果 |

## 🔄 应用场景

```
┌──────────────────────────────────┐
│   观察者的实际应用                │
├──────────────────────────────────┤
│ ✓ MVC架构                        │
│ ✓ 事件驱动系统                   │
│ ✓ GUI事件处理                    │
│ ✓ 消息队列系统                   │
│ ✓ 数据绑定                       │
│ ✓ 股票价格通知                   │
└──────────────────────────────────┘
```

## 🎓 总结

观察者模式实现了一对多的依赖关系，当主题状态改变时，所有观察者都会自动收到通知。这是事件驱动系统的核心设计模式。

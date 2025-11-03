# 备忘录模式（Memento Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | Memento Pattern |
| **模式分类** | 行为模式（Behavioral Pattern） |
| **主要用途** | 捕获和恢复对象状态 |
| **核心思想** | 使用备忘录对象保存状态 |
| **适用场景** | 撤销功能、状态保存、事务回滚 |

## 📐 UML类图

```mermaid
classDiagram
    class Memento {
        -state: String
        +getState() String
    }
    
    class Originator {
        -state: String
        +saveToMemento() Memento
        +restoreFromMemento(Memento) void
    }
    
    class CareTaker {
        -mementos: List
        +add(Memento) void
        +get(int) Memento
    }
    
    Originator --> Memento
    CareTaker --> Memento
```

## 💻 核心实现

```java
class Memento {
    private String state;
    
    public Memento(String state) {
        this.state = state;
    }
    
    public String getState() {
        return state;
    }
}

class Originator {
    private String state;
    
    public void setState(String state) {
        this.state = state;
    }
    
    public String getState() {
        return state;
    }
    
    public Memento saveToMemento() {
        return new Memento(state);
    }
    
    public void restoreFromMemento(Memento memento) {
        state = memento.getState();
    }
}

class CareTaker {
    private List<Memento> mementos = new ArrayList<>();
    
    public void add(Memento memento) {
        mementos.add(memento);
    }
    
    public Memento get(int index) {
        return mementos.get(index);
    }
}
```

## ✅ 优点

| 优点 | 说明 |
|------|------|
| ⏮️ 状态恢复 | 支持状态恢复 |
| 🔐 封装 | 隐藏对象状态细节 |
| 📝 易于实现 | 实现相对简单 |
| 🔄 历史管理 | 管理历史状态 |

## ❌ 缺点

| 缺点 | 说明 |
|------|------|
| 💾 内存占用 | 保存多个状态占用内存 |
| 📚 序列化 | 需要实现序列化 |
| 🔒 访问控制 | 需要隐藏备忘录细节 |

## 🔄 应用场景

```
┌──────────────────────────────────┐
│   备忘录的实际应用                │
├──────────────────────────────────┤
│ ✓ 编辑器撤销功能                 │
│ ✓ 数据库事务                     │
│ ✓ 游戏存档                       │
│ ✓ 版本控制系统                   │
│ ✓ 配置管理                       │
│ ✓ 浏览器历史记录                 │
└──────────────────────────────────┘
```

## 🎓 总结

备忘录模式用于保存和恢复对象的状态。它不破坏对象的封装性，提供了一种优雅的方式来实现撤销和重做功能。

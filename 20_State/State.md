# 状态模式（State Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | State Pattern |
| **模式分类** | 行为模式（Behavioral Pattern） |
| **主要用途** | 允许对象在状态改变时改变行为 |
| **核心思想** | 状态对象化，消除条件判断 |
| **适用场景** | 状态机、复杂条件判断 |

## 📐 UML类图

```mermaid
classDiagram
    class State {
        <<interface>>
        +handle(Context) void
    }
    
    class ConcreteStateA {
        +handle(Context) void
    }
    
    class ConcreteStateB {
        +handle(Context) void
    }
    
    class Context {
        -state: State
        +setState(State) void
        +request() void
    }
    
    State <|.. ConcreteStateA
    State <|.. ConcreteStateB
    Context --> State
```

## 💻 核心实现

```java
interface State {
    void handle(Context context);
}

class StateA implements State {
    @Override
    public void handle(Context context) {
        System.out.println("处理状态A");
        context.setState(new StateB());
    }
}

class StateB implements State {
    @Override
    public void handle(Context context) {
        System.out.println("处理状态B");
        context.setState(new StateA());
    }
}

class Context {
    private State state;
    
    public Context(State initialState) {
        this.state = initialState;
    }
    
    public void setState(State state) {
        this.state = state;
    }
    
    public void request() {
        state.handle(this);
    }
}
```

## ✅ 优点

| 优点 | 说明 |
|------|------|
| 🎯 消除条件判断 | 避免大量if-else |
| 📝 单一职责 | 每个状态一个类 |
| 🔄 易于扩展 | 易于添加新状态 |
| 🔗 遵循OCP | 开闭原则 |

## ❌ 缺点

| 缺点 | 说明 |
|------|------|
| 📚 类增多 | 每个状态需要一个类 |
| 📈 复杂度增加 | 类数量增加 |
| 🔀 难以理解 | 状态转移困难追踪 |

## 🔄 应用场景

```
┌──────────────────────────────────┐
│   状态模式的实际应用              │
├──────────────────────────────────┤
│ ✓ TCP连接状态                    │
│ ✓ 订单状态管理                   │
│ ✓ 电梯控制系统                   │
│ ✓ 游戏角色状态                   │
│ ✓ 工作流状态转移                 │
│ ✓ 交通灯控制                     │
└──────────────────────────────────┘
```

## 🎓 总结

状态模式将状态的处理逻辑分离到不同的状态类中，避免了大量的条件判断语句。当对象行为随状态改变时特别有用。

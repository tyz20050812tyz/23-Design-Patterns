# 命令模式（Command Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | Command Pattern |
| **模式分类** | 行为模式（Behavioral Pattern） |
| **主要用途** | 将请求封装为对象 |
| **核心思想** | 命令对象化，支持撤销重做 |
| **适用场景** | undo/redo、事务、任务队列 |

## 📐 UML类图

```mermaid
classDiagram
    class Command {
        <<interface>>
        +execute() void
        +undo() void
    }
    
    class ConcreteCommand {
        -receiver: Receiver
        +execute() void
        +undo() void
    }
    
    class Invoker {
        -commands: Stack
        +executeCommand(Command) void
        +undo() void
    }
    
    class Receiver {
        +action() void
    }
    
    Command <|.. ConcreteCommand
    ConcreteCommand --> Receiver
    Invoker --> Command
```

## 💻 核心实现

```java
interface Command {
    void execute();
    void undo();
}

class ConcreteCommand implements Command {
    private Receiver receiver;
    
    public ConcreteCommand(Receiver receiver) {
        this.receiver = receiver;
    }
    
    @Override
    public void execute() {
        receiver.action();
    }
    
    @Override
    public void undo() {
        receiver.undoAction();
    }
}

class Invoker {
    private Stack<Command> commands = new Stack<>();
    
    public void executeCommand(Command command) {
        command.execute();
        commands.push(command);
    }
    
    public void undo() {
        if (!commands.isEmpty()) {
            commands.pop().undo();
        }
    }
}

class Receiver {
    public void action() {
        System.out.println("执行操作");
    }
    
    public void undoAction() {
        System.out.println("撤销操作");
    }
}
```

## ✅ 优点

| 优点 | 说明 |
|------|------|
| 🔄 对象化请求 | 将请求变为对象 |
| 📝 撤销重做 | 支持undo/redo |
| 🔗 解耦 | 发送者与接收者解耦 |
| 📚 队列/延迟 | 支持命令排队和延迟执行 |

## 🔄 应用场景

```
┌──────────────────────────────────┐
│   命令模式的实际应用              │
├──────────────────────────────────┤
│ ✓ 编辑器撤销/重做                │
│ ✓ 遥控器按钮                     │
│ ✓ 事务管理                       │
│ ✓ 任务队列                       │
│ ✓ 宏命令                         │
│ ✓ 定时任务                       │
└──────────────────────────────────┘
```

## 🎓 总结

命令模式将请求封装为对象，支持撤销、重做、队列和延迟执行等功能。它在需要动作参数化、记录操作历史的场景中特别有用。

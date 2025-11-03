# 模板方法模式（Template Method Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | Template Method Pattern |
| **模式分类** | 行为模式（Behavioral Pattern） |
| **主要用途** | 定义算法骨架，延迟实现细节 |
| **核心思想** | 父类定义流程，子类实现步骤 |
| **适用场景** | 算法框架、代码复用 |

## 📐 UML类图

```mermaid
classDiagram
    class AbstractClass {
        <<abstract>>
        +templateMethod() final void
        #primitiveOperationA() abstract void
        #primitiveOperationB() abstract void
    }
    
    class ConcreteClassA {
        #primitiveOperationA() void
        #primitiveOperationB() void
    }
    
    class ConcreteClassB {
        #primitiveOperationA() void
        #primitiveOperationB() void
    }
    
    AbstractClass <|-- ConcreteClassA
    AbstractClass <|-- ConcreteClassB
```

## 💻 核心实现

```java
abstract class AbstractTemplate {
    // 模板方法：定义算法骨架
    public final void templateMethod() {
        step1();
        step2();
        step3();
    }
    
    // 抽象方法：由子类实现
    protected abstract void step1();
    protected abstract void step2();
    protected abstract void step3();
}

class ConcreteTemplateA extends AbstractTemplate {
    @Override
    protected void step1() {
        System.out.println("A - 步骤1");
    }
    
    @Override
    protected void step2() {
        System.out.println("A - 步骤2");
    }
    
    @Override
    protected void step3() {
        System.out.println("A - 步骤3");
    }
}

class ConcreteTemplateB extends AbstractTemplate {
    @Override
    protected void step1() {
        System.out.println("B - 步骤1");
    }
    
    @Override
    protected void step2() {
        System.out.println("B - 步骤2");
    }
    
    @Override
    protected void step3() {
        System.out.println("B - 步骤3");
    }
}
```

## ✅ 优点

| 优点 | 说明 |
|------|------|
| 📝 代码复用 | 共享共同的算法骨架 |
| 🔒 控制 | final关键字防止修改流程 |
| 🔄 易于维护 | 算法集中管理 |
| 🔗 遵循OCP | 开闭原则 |

## ❌ 缺点

| 缺点 | 说明 |
|------|------|
| 📚 继承 | 必须使用继承 |
| 🔀 灵活性 | 流程不可改变 |
| 📈 复杂度 | 继承层次增加 |

## 🔄 应用场景

```
┌──────────────────────────────────┐
│   模板方法的实际应用              │
├──────────────────────────────────┤
│ ✓ Spring JdbcTemplate            │
│ ✓ Servlet生命周期                │
│ ✓ 数据库操作框架                 │
│ ✓ 算法框架                       │
│ ✓ 测试框架                       │
│ ✓ 异常处理                       │
└──────────────────────────────────┘
```

## 📝 使用场景

```java
// 父类定义流程
public final void process() {
    validate();      // 第1步：验证
    execute();       // 第2步：执行
    cleanup();       // 第3步：清理
}

// 子类实现具体步骤
@Override
protected void validate() {
    // 子类验证逻辑
}
```

## 🎓 总结

模板方法模式定义了算法的骨架，将可变部分延迟到子类实现。它是一种基于继承的重用机制，在框架设计中广泛使用。

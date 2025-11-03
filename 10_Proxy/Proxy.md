# 代理模式（Proxy Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | Proxy Pattern |
| **模式分类** | 结构模式（Structural Pattern） |
| **主要用途** | 为对象提供代理以控制访问 |
| **核心思想** | 通过代理对象控制真实对象访问 |
| **适用场景** | 延迟加载、访问控制、监控 |

## 📐 UML类图

```mermaid
classDiagram
    class Subject {
        <<interface>>
        +request() void
    }
    
    class RealSubject {
        +request() void
    }
    
    class Proxy {
        -realSubject: RealSubject
        +request() void
    }
    
    class Client {
        +operation() void
    }
    
    Subject <|.. RealSubject
    Subject <|.. Proxy
    Proxy --> RealSubject
    Client --> Subject
```

## 💻 核心实现

```java
interface Subject {
    void request();
}

class RealSubject implements Subject {
    @Override
    public void request() {
        System.out.println("执行真实请求");
    }
}

class Proxy implements Subject {
    private RealSubject realSubject;
    
    @Override
    public void request() {
        System.out.println("代理：执行前操作");
        
        // 延迟加载
        if (realSubject == null) {
            realSubject = new RealSubject();
        }
        
        realSubject.request();
        
        System.out.println("代理：执行后操作");
    }
}
```

## 🎯 代理模式的类型

| 类型 | 用途 | 例子 |
|------|------|------|
| **虚代理** | 延迟加载 | 图片加载 |
| **保护代理** | 访问控制 | 权限检查 |
| **日志代理** | 记录操作 | 审计日志 |
| **远程代理** | 远程访问 | RPC调用 |

## ✅ 优点

| 优点 | 说明 |
|------|------|
| 🔒 访问控制 | 控制对真实对象的访问 |
| ⏱️ 延迟加载 | 按需创建昂贵对象 |
| 📊 监控功能 | 记录对象访问 |
| 🔀 额外操作 | 在访问前后执行操作 |

## ❌ 缺点

| 缺点 | 说明 |
|------|------|
| 📈 性能开销 | 代理层增加开销 |
| 🔀 复杂性增加 | 引入额外的代理类 |
| 🔧 维护困难 | 同时维护两个类 |

## 🔄 应用场景

```
┌──────────────────────────────────┐
│   代理模式的实际应用              │
├──────────────────────────────────┤
│ ✓ Spring AOP动态代理              │
│ ✓ RMI远程方法调用                 │
│ ✓ Hibernate延迟加载               │
│ ✓ 图片加载代理                    │
│ ✓ 虚拟代理                        │
│ ✓ 保护代理                        │
└──────────────────────────────────┘
```

## 🎓 总结

代理模式通过引入一个代理对象来控制对真实对象的访问。它支持多种应用场景，包括延迟加载、访问控制和监控。在需要对象访问进行额外处理时特别有用。

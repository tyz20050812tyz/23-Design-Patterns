# 单例模式（Singleton Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | Singleton Pattern |
| **模式分类** | 创意模式（Creational Pattern） |
| **主要用途** | 确保类只有一个实例，并提供全局访问点 |
| **核心思想** | 通过私有化构造函数和静态实例来实现单一实例 |
| **适用场景** | 数据库连接、日志记录器、配置管理器、线程池 |

## 🎯 核心原理

单例模式的关键组成：
1. **私有构造函数** - 防止外部直接实例化
2. **静态实例变量** - 保存类的唯一实例
3. **公有访问方法** - 提供全局访问点获取实例

## 📐 UML类图

```mermaid
classDiagram
    class Singleton {
        -instance: Singleton
        -Singleton()
        +getInstance() Singleton
        +operation() void
    }
    
    note "1. 私有构造函数防止实例化\n2. 静态实例保存唯一对象\n3. getInstance()确保单一实例"
```

## 💻 核心实现

```java
public class Singleton {
    // 静态实例变量，保存唯一的对象
    private static Singleton instance;
    
    // 私有化构造函数
    private Singleton() {
    }
    
    // 同步的getInstance方法，确保线程安全
    public static synchronized Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
```

## 📊 变体实现

### 1. 饿汉式单例（Eager Initialization）
```java
public class EagerSingleton {
    private static final EagerSingleton instance = new EagerSingleton();
    
    private EagerSingleton() {}
    
    public static EagerSingleton getInstance() {
        return instance;
    }
}
```

### 2. 懒汉式单例（Lazy Initialization）
```java
public class LazySingleton {
    private static volatile LazySingleton instance;
    
    private LazySingleton() {}
    
    public static LazySingleton getInstance() {
        if (instance == null) {
            synchronized (LazySingleton.class) {
                if (instance == null) {
                    instance = new LazySingleton();
                }
            }
        }
        return instance;
    }
}
```

### 3. 枚举单例（Enum Singleton）
```java
public enum EnumSingleton {
    INSTANCE;
    
    public void operation() {
        System.out.println("枚举单例");
    }
}
```

## ✅ 优点

| 优点 | 说明 |
|------|------|
| 🎯 全局唯一 | 确保整个系统只有一个实例 |
| 🔐 线程安全 | 双重检查锁定确保线程安全 |
| 💾 内存高效 | 节省内存开销 |
| 🌍 全局访问 | 提供全局访问点 |

## ❌ 缺点

| 缺点 | 说明 |
|------|------|
| 📚 测试困难 | 单例实例共享，单元测试复杂 |
| 🔗 隐藏依赖 | 隐藏类的依赖关系 |
| 🔄 扩展困难 | 不易扩展为多个实例 |
| 🌐 线程问题 | 多线程环境需要同步 |

## 🔄 应用场景

```
┌─────────────────────────────────────┐
│        单例模式应用场景              │
├─────────────────────────────────────┤
│ ✓ 数据库连接池                      │
│ ✓ 日志记录器                        │
│ ✓ 配置文件读取                      │
│ ✓ 线程池                            │
│ ✓ Spring的ApplicationContext        │
│ ✓ Web服务器的Request对象（线程级）  │
└─────────────────────────────────────┘
```

## 📝 使用示例

```java
// 获取单例实例
Singleton singleton1 = Singleton.getInstance();
Singleton singleton2 = Singleton.getInstance();

// 验证是同一个对象
assert singleton1 == singleton2;  // true
```

## 🎓 总结

单例模式通过限制类的实例化，确保系统中只存在一个实例。它特别适用于需要全局唯一对象的场景，如数据库连接、日志记录和配置管理。选择合适的实现方式（饿汉式、懒汉式或枚举）对于确保线程安全和性能至关重要。

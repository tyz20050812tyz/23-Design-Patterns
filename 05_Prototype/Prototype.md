# 原型模式（Prototype Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | Prototype Pattern |
| **模式分类** | 创意模式（Creational Pattern） |
| **主要用途** | 通过复制现有对象来创建新对象 |
| **核心思想** | 实现Cloneable接口进行深复制 |
| **适用场景** | 对象创建成本高、需要大量相似对象 |

## 📐 UML类图

```mermaid
classDiagram
    class Prototype {
        <<interface>>
        +clone() Prototype
    }
    
    class ConcretePrototype {
        -name: String
        -value: int
        +clone() ConcretePrototype
    }
    
    class PrototypeRegistry {
        -prototypes: Map
        +registerPrototype(String, Prototype) void
        +getClone(String) Prototype
    }
    
    Prototype <|.. ConcretePrototype
    PrototypeRegistry --> Prototype
    PrototypeRegistry --> ConcretePrototype
```

## 💻 核心实现

```java
// 原型接口
interface Prototype extends Cloneable {
    Prototype clone();
}

// 具体原型
class ConcretePrototype implements Prototype {
    private String name;
    private int id;
    private List<String> items;
    
    public ConcretePrototype(String name, int id) {
        this.name = name;
        this.id = id;
        this.items = new ArrayList<>();
    }
    
    @Override
    public ConcretePrototype clone() {
        try {
            ConcretePrototype cloned = (ConcretePrototype) super.clone();
            // 深复制可变对象
            cloned.items = new ArrayList<>(this.items);
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}

// 原型注册表
class PrototypeRegistry {
    private Map<String, Prototype> prototypes = new HashMap<>();
    
    public void registerPrototype(String key, Prototype prototype) {
        prototypes.put(key, prototype);
    }
    
    public Prototype getClone(String key) {
        return prototypes.get(key).clone();
    }
}
```

## 🎯 浅复制vs深复制

### 浅复制（Shallow Copy）
```
原对象 ─────┐
            ├─> 共享引用对象
克隆对象 ───┘
```

### 深复制（Deep Copy）
```
原对象 ─> 引用对象A
克隆对象 ─> 引用对象A的副本
```

## ✅ 优点

| 优点 | 说明 |
|------|------|
| ⚡ 性能优势 | 克隆通常比创建新对象更快 |
| 🔄 避免初始化 | 无需复杂初始化过程 |
| 💾 内存效率 | 共享不可变部分 |
| 🎯 动态创建 | 运行时创建对象副本 |

## ❌ 缺点

| 缺点 | 说明 |
|------|------|
| 🔧 复杂性 | 深复制实现复杂 |
| 🔗 依赖关系 | 可能丢失某些信息 |
| 📚 维护困难 | 修改对象结构需更新clone方法 |
| ⚠️ 易出错 | 浅复制和深复制易混淆 |

## 🔄 应用场景

```
┌──────────────────────────────────┐
│   原型模式的实际应用              │
├──────────────────────────────────┤
│ ✓ 配置对象复制                   │
│ ✓ 数据集合复制                   │
│ ✓ 游戏中的敌人复制               │
│ ✓ Photoshop中的图层复制          │
│ ✓ 撤销/重做功能                  │
│ ✓ 缓存管理                       │
└──────────────────────────────────┘
```

## 📝 使用示例

```java
// 创建原型
ConcretePrototype prototype = new ConcretePrototype("Template", 1);
prototype.addItem("Item1");

// 注册原型
registry.registerPrototype("template", prototype);

// 克隆对象
ConcretePrototype clone1 = registry.getClone("template");
ConcretePrototype clone2 = registry.getClone("template");

// clone1和clone2是独立的对象
clone1.addItem("Item2");
System.out.println(clone2.getItems()); // [Item1]，不包含Item2
```

## 🎓 总结

原型模式通过克隆现有对象来创建新对象，避免了复杂的初始化过程。它特别适用于对象创建成本高或需要大量相似对象的场景。关键是要正确处理深复制，确保克隆对象的独立性。

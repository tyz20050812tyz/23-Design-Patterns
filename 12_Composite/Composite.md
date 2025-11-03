# 组合模式（Composite Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | Composite Pattern |
| **模式分类** | 结构模式（Structural Pattern） |
| **主要用途** | 树形结构中统一处理单个和组合对象 |
| **核心思想** | 递归组合，统一接口 |
| **适用场景** | 树形结构、文件系统、GUI树 |

## 📐 UML类图

```mermaid
classDiagram
    class Component {
        <<abstract>>
        +operation() void
        +add(Component) void
        +remove(Component) void
    }
    
    class Leaf {
        +operation() void
    }
    
    class Composite {
        -children: List
        +operation() void
        +add(Component) void
        +remove(Component) void
    }
    
    Component <|-- Leaf
    Component <|-- Composite
    Composite --> Component
```

## 💻 核心实现

```java
abstract class Component {
    protected String name;
    
    public Component(String name) {
        this.name = name;
    }
    
    public abstract void operation();
    
    public void add(Component component) {
        throw new UnsupportedOperationException();
    }
    
    public void remove(Component component) {
        throw new UnsupportedOperationException();
    }
}

class Leaf extends Component {
    public Leaf(String name) {
        super(name);
    }
    
    @Override
    public void operation() {
        System.out.println("叶子: " + name);
    }
}

class Composite extends Component {
    private List<Component> children = new ArrayList<>();
    
    public Composite(String name) {
        super(name);
    }
    
    @Override
    public void add(Component component) {
        children.add(component);
    }
    
    @Override
    public void remove(Component component) {
        children.remove(component);
    }
    
    @Override
    public void operation() {
        System.out.println("组合: " + name);
        for (Component child : children) {
            child.operation(); // 递归调用
        }
    }
}
```

## 🎯 树形结构示例

```
根
├── 分支1
│   ├── 叶子1
│   └── 叶子2
├── 分支2
│   ├── 叶子3
│   └── 分支3
│       └── 叶子4
└── 叶子5
```

## ✅ 优点

| 优点 | 说明 |
|------|------|
| 🌳 清晰结构 | 树形结构易于理解 |
| 🔄 统一接口 | 统一处理单个和组合对象 |
| 🔗 易于递归 | 自然支持递归遍历 |
| 📦 易于扩展 | 添加新类型容易 |

## ❌ 缺点

| 缺点 | 说明 |
|------|------|
| 🔀 设计复杂 | 需要仔细设计接口 |
| 📚 类增多 | 需要多个组件类 |
| ⚠️ 性能问题 | 递归可能影响性能 |

## 🔄 应用场景

```
┌──────────────────────────────────┐
│   组合模式的实际应用              │
├──────────────────────────────────┤
│ ✓ 文件系统（目录/文件）          │
│ ✓ GUI组件树                      │
│ ✓ 组织结构                       │
│ ✓ 菜单系统                       │
│ ✓ 权限管理                       │
│ ✓ DOM树                          │
└──────────────────────────────────┘
```

## 🎓 总结

组合模式用于表示具有树形结构的对象，使得用户对单个对象和组合对象的使用具有一致性。它特别适用于需要表示部分-整体的层次结构的场景。

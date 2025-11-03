# 访问者模式（Visitor Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | Visitor Pattern |
| **模式分类** | 行为模式（Behavioral Pattern） |
| **主要用途** | 在不改变对象结构的前提下添加新操作 |
| **核心思想** | 访问者对象化，双重分派 |
| **适用场景** | 编译器、报表生成、数据处理 |

## 📐 UML类图

```mermaid
classDiagram
    class Visitor {
        <<interface>>
        +visitElementA(ElementA) void
        +visitElementB(ElementB) void
    }
    
    class ConcreteVisitorA {
        +visitElementA(ElementA) void
        +visitElementB(ElementB) void
    }
    
    class Element {
        <<interface>>
        +accept(Visitor) void
    }
    
    class ElementA {
        +accept(Visitor) void
    }
    
    class ElementB {
        +accept(Visitor) void
    }
    
    class ObjectStructure {
        -elements: List
        +accept(Visitor) void
    }
    
    Visitor <|.. ConcreteVisitorA
    Element <|.. ElementA
    Element <|.. ElementB
    Element --> Visitor
    ObjectStructure --> Element
```

## 💻 核心实现

```java
interface Element {
    void accept(Visitor visitor);
}

class ElementA implements Element {
    @Override
    public void accept(Visitor visitor) {
        visitor.visitElementA(this);
    }
    
    public String operationA() {
        return "元素A的操作";
    }
}

class ElementB implements Element {
    @Override
    public void accept(Visitor visitor) {
        visitor.visitElementB(this);
    }
    
    public String operationB() {
        return "元素B的操作";
    }
}

interface Visitor {
    void visitElementA(ElementA elementA);
    void visitElementB(ElementB elementB);
}

class ConcreteVisitorA implements Visitor {
    @Override
    public void visitElementA(ElementA elementA) {
        System.out.println("访问者A访问: " + elementA.operationA());
    }
    
    @Override
    public void visitElementB(ElementB elementB) {
        System.out.println("访问者A访问: " + elementB.operationB());
    }
}

class ObjectStructure {
    private List<Element> elements = new ArrayList<>();
    
    public void addElement(Element element) {
        elements.add(element);
    }
    
    public void accept(Visitor visitor) {
        for (Element element : elements) {
            element.accept(visitor);
        }
    }
}
```

## ✅ 优点

| 优点 | 说明 |
|------|------|
| 📝 易于添加操作 | 不改变元素类添加操作 |
| 🔗 解耦 | 操作与数据结构解耦 |
| 🔄 单一职责 | 每个访问者负责一类操作 |
| 📚 集中处理 | 操作逻辑集中 |

## ❌ 缺点

| 缺点 | 说明 |
|------|------|
| 🔀 难以扩展 | 添加新元素类困难 |
| 📈 复杂度高 | 概念复杂，难以理解 |
| 📚 类数量多 | 需要创建多个访问者 |
| 🔒 访问权限 | 需要暴露内部细节 |

## 🔄 应用场景

```
┌──────────────────────────────────┐
│   访问者模式的实际应用            │
├──────────────────────────────────┤
│ ✓ 编译器AST遍历                  │
│ ✓ 报表生成                       │
│ ✓ 数据验证                       │
│ ✓ 代码生成                       │
│ ✓ 对象序列化                     │
│ ✓ DOM解析                        │
└──────────────────────────────────┘
```

## 🎯 双重分派

访问者模式使用双重分派：
1. **第一次分派**：根据element的类型调用不同的accept方法
2. **第二次分派**：visitor根据element的实际类型调用不同的visit方法

## 🎓 总结

访问者模式在不改变元素类的前提下，为元素添加新的操作。它特别适用于需要对复杂对象结构进行多种操作的场景，如编译器和报表系统。

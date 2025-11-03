# 迭代器模式（Iterator Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | Iterator Pattern |
| **模式分类** | 行为模式（Behavioral Pattern） |
| **主要用途** | 访问集合元素而不暴露内部表示 |
| **核心思想** | 统一的迭代接口 |
| **适用场景** | 集合遍历、多种遍历方式 |

## 📐 UML类图

```mermaid
classDiagram
    class Iterator {
        <<interface>>
        +hasNext() boolean
        +next() Object
    }
    
    class ConcreteIterator {
        -collection: List
        -index: int
        +hasNext() boolean
        +next() Object
    }
    
    class Iterable {
        <<interface>>
        +createIterator() Iterator
    }
    
    class ConcreteIterable {
        -items: List
        +createIterator() Iterator
    }
    
    Iterable <|.. ConcreteIterable
    Iterator <|.. ConcreteIterator
    ConcreteIterable --> Iterator
    ConcreteIterator --> ConcreteIterable
```

## 💻 核心实现

```java
interface Iterator<T> {
    boolean hasNext();
    T next();
}

interface Iterable<T> {
    Iterator<T> createIterator();
}

class ConcreteIterator<T> implements Iterator<T> {
    private List<T> items;
    private int index = 0;
    
    public ConcreteIterator(List<T> items) {
        this.items = items;
    }
    
    @Override
    public boolean hasNext() {
        return index < items.size();
    }
    
    @Override
    public T next() {
        return items.get(index++);
    }
}

class ConcreteCollection<T> implements Iterable<T> {
    private List<T> items = new ArrayList<>();
    
    public void addItem(T item) {
        items.add(item);
    }
    
    @Override
    public Iterator<T> createIterator() {
        return new ConcreteIterator<>(items);
    }
}
```

## ✅ 优点

| 优点 | 说明 |
|------|------|
| 🔐 隐藏结构 | 隐藏集合内部表示 |
| 🔄 统一接口 | 统一的遍历接口 |
| 📚 多种遍历 | 支持多种遍历方式 |
| 🔗 解耦 | 客户端与集合解耦 |

## 🔄 应用场景

```
┌──────────────────────────────────┐
│   迭代器的实际应用                │
├──────────────────────────────────┤
│ ✓ Java Collections               │
│ ✓ 数据库游标                     │
│ ✓ 文件遍历                       │
│ ✓ 树遍历                         │
│ ✓ 图遍历                         │
└──────────────────────────────────┘
```

## 🎓 总结

迭代器模式提供了一种统一的方式来访问集合元素，而无需暴露集合的内部表示。Java中的Iterator和Iterable接口就是该模式的标准实现。

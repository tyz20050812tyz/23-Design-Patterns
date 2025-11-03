/**
 * 16. 迭代器模式（Iterator Pattern）
 * 主要用途：提供一种方式访问集合对象中的元素，而不暴露集合的内部表示
 * 核心思想：通过迭代器接口统一不同集合的遍历方式
 * 适用场景：集合遍历、多种遍历方式
 */

import java.util.*;

interface MyIterator<T> {
    boolean hasNext();
    T next();
}

interface MyCollection<T> {
    MyIterator<T> createIterator();
}

class ConcreteIterator<T> implements MyIterator<T> {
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

class ConcreteCollection<T> implements MyCollection<T> {
    private List<T> items = new ArrayList<>();
    
    public void addItem(T item) {
        items.add(item);
    }
    
    @Override
    public MyIterator<T> createIterator() {
        return new ConcreteIterator<>(items);
    }
}

public class IteratorPattern {
    public static void main(String[] args) {
        System.out.println("========== 迭代器模式演示 ==========\n");
        
        ConcreteCollection<String> collection = new ConcreteCollection<>();
        collection.addItem("Java");
        collection.addItem("Python");
        collection.addItem("C++");
        collection.addItem("Go");
        
        System.out.println("使用迭代器遍历集合：");
        MyIterator<String> iterator = collection.createIterator();
        while (iterator.hasNext()) {
            System.out.println("  " + iterator.next());
        }
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

/**
 * 18. 备忘录模式（Memento Pattern）
 * 主要用途：捕获一个对象的内部状态，在该对象之外保存这个状态
 * 核心思想：使用备忘录对象来保存状态，通过管理员管理备忘录
 * 适用场景：撤销/重做操作、状态保存、事务回滚
 */

import java.util.*;

class Memento {
    private String state;
    
    public Memento(String state) {
        this.state = state;
    }
    
    public String getState() {
        return state;
    }
}

class Originator {
    private String state;
    
    public void setState(String state) {
        System.out.println("设置状态为：" + state);
        this.state = state;
    }
    
    public String getState() {
        return state;
    }
    
    public Memento saveStateToMemento() {
        return new Memento(state);
    }
    
    public void restoreStateFromMemento(Memento memento) {
        state = memento.getState();
        System.out.println("恢复状态：" + state);
    }
}

class CareTaker {
    private List<Memento> mementoList = new ArrayList<>();
    
    public void add(Memento memento) {
        mementoList.add(memento);
    }
    
    public Memento get(int index) {
        return mementoList.get(index);
    }
}

public class MementoPattern {
    public static void main(String[] args) {
        System.out.println("========== 备忘录模式演示 ==========\n");
        
        Originator originator = new Originator();
        CareTaker careTaker = new CareTaker();
        
        System.out.println("保存状态过程：");
        originator.setState("状态1");
        careTaker.add(originator.saveStateToMemento());
        
        originator.setState("状态2");
        careTaker.add(originator.saveStateToMemento());
        
        originator.setState("状态3");
        careTaker.add(originator.saveStateToMemento());
        
        originator.setState("状态4");
        
        System.out.println("\n恢复到状态1：");
        originator.restoreStateFromMemento(careTaker.get(0));
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

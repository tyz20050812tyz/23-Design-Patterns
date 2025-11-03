/**
 * 19. 观察者模式（Observer Pattern）
 * 主要用途：定义对象间的一对多依赖，当一个对象改变时，所有依赖于它的对象都被通知
 * 核心思想：通过发布-订阅机制实现对象间的解耦
 * 适用场景：事件处理、MVC模式、消息队列
 */

import java.util.*;

interface Observer {
    void update(String message);
}

class ConcreteObserverA implements Observer {
    @Override
    public void update(String message) {
        System.out.println("观察者A收到通知：" + message);
    }
}

class ConcreteObserverB implements Observer {
    @Override
    public void update(String message) {
        System.out.println("观察者B收到通知：" + message);
    }
}

class Subject {
    private List<Observer> observers = new ArrayList<>();
    private String state;
    
    public void attach(Observer observer) {
        observers.add(observer);
        System.out.println("观察者已注册");
    }
    
    public void detach(Observer observer) {
        observers.remove(observer);
    }
    
    public void setState(String state) {
        this.state = state;
        notifyObservers();
    }
    
    public String getState() {
        return state;
    }
    
    public void notifyObservers() {
        System.out.println("主题状态改变，通知所有观察者");
        for (Observer observer : observers) {
            observer.update(state);
        }
    }
}

public class ObserverPattern {
    public static void main(String[] args) {
        System.out.println("========== 观察者模式演示 ==========\n");
        
        Subject subject = new Subject();
        
        Observer observerA = new ConcreteObserverA();
        Observer observerB = new ConcreteObserverB();
        
        System.out.println("注册观察者：");
        subject.attach(observerA);
        subject.attach(observerB);
        
        System.out.println("\n改变主题状态：");
        subject.setState("事件发生了");
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

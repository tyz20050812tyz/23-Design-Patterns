/**
 * 17. 中介者模式（Mediator Pattern）
 * 主要用途：定义一个对象来封装一组对象的交互方式
 * 核心思想：通过中介者对象来集中控制对象间的交互
 * 适用场景：对话框控件交互、聊天应用、系统通信
 */

interface Mediator {
    void sendMessage(String message, Colleague colleague);
}

abstract class Colleague {
    protected Mediator mediator;
    protected String name;
    
    public Colleague(Mediator mediator, String name) {
        this.mediator = mediator;
        this.name = name;
    }
    
    public abstract void receive(String message);
    
    public void send(String message) {
        System.out.println(name + "发送消息：" + message);
        mediator.sendMessage(message, this);
    }
}

class ConcreteColleagueA extends Colleague {
    public ConcreteColleagueA(Mediator mediator, String name) {
        super(mediator, name);
    }
    
    @Override
    public void receive(String message) {
        System.out.println(name + "收到消息：" + message);
    }
}

class ConcreteColleagueB extends Colleague {
    public ConcreteColleagueB(Mediator mediator, String name) {
        super(mediator, name);
    }
    
    @Override
    public void receive(String message) {
        System.out.println(name + "收到消息：" + message);
    }
}

class ConcreteMediator implements Mediator {
    private ConcreteColleagueA colleagueA;
    private ConcreteColleagueB colleagueB;
    
    public void setColleagueA(ConcreteColleagueA colleagueA) {
        this.colleagueA = colleagueA;
    }
    
    public void setColleagueB(ConcreteColleagueB colleagueB) {
        this.colleagueB = colleagueB;
    }
    
    @Override
    public void sendMessage(String message, Colleague colleague) {
        if (colleague == colleagueA) {
            colleagueB.receive(message);
        } else if (colleague == colleagueB) {
            colleagueA.receive(message);
        }
    }
}

public class MediatorPattern {
    public static void main(String[] args) {
        System.out.println("========== 中介者模式演示 ==========\n");
        
        ConcreteMediator mediator = new ConcreteMediator();
        
        ConcreteColleagueA colleagueA = new ConcreteColleagueA(mediator, "同事A");
        ConcreteColleagueB colleagueB = new ConcreteColleagueB(mediator, "同事B");
        
        mediator.setColleagueA(colleagueA);
        mediator.setColleagueB(colleagueB);
        
        System.out.println("通过中介者进行通信：\n");
        colleagueA.send("你好，我是A");
        
        System.out.println();
        colleagueB.send("你好，我是B");
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

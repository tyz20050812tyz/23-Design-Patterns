/**
 * 11. 桥接模式（Bridge Pattern）
 * 主要用途：将抽象与实现分离，使它们可以独立地变化
 * 核心思想：通过组合而非继承来实现功能扩展
 * 适用场景：避免继承爆炸、多维度变化的对象
 */

// 实现接口
interface Implementor {
    void operationImpl();
}

// 具体实现A
class ConcreteImplementorA implements Implementor {
    @Override
    public void operationImpl() {
        System.out.println("具体实现A的具体操作");
    }
}

// 具体实现B
class ConcreteImplementorB implements Implementor {
    @Override
    public void operationImpl() {
        System.out.println("具体实现B的具体操作");
    }
}

// 抽象类
abstract class Abstraction {
    protected Implementor implementor;
    
    public Abstraction(Implementor implementor) {
        this.implementor = implementor;
    }
    
    public abstract void operation();
}

// 细化抽象
class RefinedAbstraction extends Abstraction {
    
    public RefinedAbstraction(Implementor implementor) {
        super(implementor);
    }
    
    @Override
    public void operation() {
        System.out.println("高层抽象的操作");
        implementor.operationImpl();
    }
}

// ==================== 实际应用：跨平台消息发送 ====================

// 消息实现接口
interface MessageImplementor {
    void send(String message);
}

// 邮件实现
class EmailImplementor implements MessageImplementor {
    @Override
    public void send(String message) {
        System.out.println("通过邮件发送：" + message);
    }
}

// 短信实现
class SMSImplementor implements MessageImplementor {
    @Override
    public void send(String message) {
        System.out.println("通过短信发送：" + message);
    }
}

// 消息抽象
abstract class MessageNotification {
    protected MessageImplementor implementor;
    
    public MessageNotification(MessageImplementor implementor) {
        this.implementor = implementor;
    }
    
    public abstract void notify(String message);
}

// 普通消息
class SimpleNotification extends MessageNotification {
    public SimpleNotification(MessageImplementor implementor) {
        super(implementor);
    }
    
    @Override
    public void notify(String message) {
        implementor.send(message);
    }
}

// 紧急消息
class UrgentNotification extends MessageNotification {
    public UrgentNotification(MessageImplementor implementor) {
        super(implementor);
    }
    
    @Override
    public void notify(String message) {
        implementor.send("[紧急] " + message);
    }
}

// 演示程序
public class BridgePattern {
    public static void main(String[] args) {
        System.out.println("========== 桥接模式演示 ==========\n");
        
        System.out.println("场景：跨平台消息通知系统");
        System.out.println("─────────────────────");
        
        // 创建实现对象
        MessageImplementor emailImpl = new EmailImplementor();
        MessageImplementor smsImpl = new SMSImplementor();
        
        // 普通消息通过邮件发送
        System.out.println("1. 普通消息通过邮件发送：");
        MessageNotification simpleEmail = new SimpleNotification(emailImpl);
        simpleEmail.notify("您的订单已发货");
        
        // 普通消息通过短信发送
        System.out.println("\n2. 普通消息通过短信发送：");
        MessageNotification simpleSMS = new SimpleNotification(smsImpl);
        simpleSMS.notify("您的订单已发货");
        
        // 紧急消息通过邮件发送
        System.out.println("\n3. 紧急消息通过邮件发送：");
        MessageNotification urgentEmail = new UrgentNotification(emailImpl);
        urgentEmail.notify("系统故障，立即处理");
        
        // 紧急消息通过短信发送
        System.out.println("\n4. 紧急消息通过短信发送：");
        MessageNotification urgentSMS = new UrgentNotification(smsImpl);
        urgentSMS.notify("系统故障，立即处理");
        
        System.out.println("\n\n桥接模式的优势：");
        System.out.println("1. 分离抽象与实现 - 可独立变化");
        System.out.println("2. 避免继承爆炸 - 无需创建4个子类");
        System.out.println("3. 灵活组合 - 2个抽象 × 2个实现 = 4种组合");
        System.out.println("4. 易于扩展 - 增加新的抽象或实现都很方便");
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

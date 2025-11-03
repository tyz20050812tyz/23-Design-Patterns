/**
 * 13. 职责链模式（Chain of Responsibility Pattern）
 * 主要用途：避免请求发送者与接收者的耦合，通过链传递请求
 * 核心思想：多个处理器形成一条链，请求沿着链传递
 * 适用场景：事件处理、日志级别处理、审批流程
 */

abstract class Handler {
    protected Handler nextHandler;
    
    public void setNextHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }
    
    public void handleRequest(int level) {
        if (canHandle(level)) {
            process(level);
        } else if (nextHandler != null) {
            nextHandler.handleRequest(level);
        } else {
            System.out.println("请求无人处理");
        }
    }
    
    protected abstract boolean canHandle(int level);
    protected abstract void process(int level);
}

class ConcreteHandlerA extends Handler {
    @Override
    protected boolean canHandle(int level) {
        return level >= 1 && level <= 3;
    }
    
    @Override
    protected void process(int level) {
        System.out.println("处理器A处理请求，级别: " + level);
    }
}

class ConcreteHandlerB extends Handler {
    @Override
    protected boolean canHandle(int level) {
        return level >= 4 && level <= 6;
    }
    
    @Override
    protected void process(int level) {
        System.out.println("处理器B处理请求，级别: " + level);
    }
}

class ConcreteHandlerC extends Handler {
    @Override
    protected boolean canHandle(int level) {
        return level >= 7 && level <= 10;
    }
    
    @Override
    protected void process(int level) {
        System.out.println("处理器C处理请求，级别: " + level);
    }
}

public class ChainOfResponsibilityPattern {
    public static void main(String[] args) {
        System.out.println("========== 职责链模式演示 ==========\n");
        
        Handler handlerA = new ConcreteHandlerA();
        Handler handlerB = new ConcreteHandlerB();
        Handler handlerC = new ConcreteHandlerC();
        
        handlerA.setNextHandler(handlerB);
        handlerB.setNextHandler(handlerC);
        
        System.out.println("发送请求级别2（A处理）：");
        handlerA.handleRequest(2);
        
        System.out.println("\n发送请求级别5（B处理）：");
        handlerA.handleRequest(5);
        
        System.out.println("\n发送请求级别8（C处理）：");
        handlerA.handleRequest(8);
        
        System.out.println("\n发送请求级别15（无人处理）：");
        handlerA.handleRequest(15);
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

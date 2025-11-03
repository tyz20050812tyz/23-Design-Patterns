/**
 * 21. 策略模式（Strategy Pattern）
 * 主要用途：定义一系列算法，将每个算法都封装起来，使它们可以相互替换
 * 核心思想：通过策略接口来实现不同的算法，在运行时选择具体的策略
 * 适用场景：排序算法选择、支付方式选择、复杂条件判断
 */

interface Strategy {
    void execute();
}

class ConcreteStrategyA implements Strategy {
    @Override
    public void execute() {
        System.out.println("执行策略A：快速排序");
    }
}

class ConcreteStrategyB implements Strategy {
    @Override
    public void execute() {
        System.out.println("执行策略B：归并排序");
    }
}

class ConcreteStrategyC implements Strategy {
    @Override
    public void execute() {
        System.out.println("执行策略C：冒泡排序");
    }
}

class StrategyContext {
    private Strategy strategy;
    
    public StrategyContext(Strategy strategy) {
        this.strategy = strategy;
    }
    
    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }
    
    public void executeStrategy() {
        strategy.execute();
    }
}

public class StrategyPattern {
    public static void main(String[] args) {
        System.out.println("========== 策略模式演示 ==========\n");
        
        StrategyContext context = new StrategyContext(new ConcreteStrategyA());
        
        System.out.println("使用策略A：");
        context.executeStrategy();
        
        System.out.println("\n切换为策略B：");
        context.setStrategy(new ConcreteStrategyB());
        context.executeStrategy();
        
        System.out.println("\n切换为策略C：");
        context.setStrategy(new ConcreteStrategyC());
        context.executeStrategy();
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

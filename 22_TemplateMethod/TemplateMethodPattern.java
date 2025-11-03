/**
 * 22. 模板方法模式（Template Method Pattern）
 * 主要用途：定义算法的骨架，将某些步骤的实现延迟到子类中
 * 核心思想：在父类中定义算法的整体流程，子类负责实现具体步骤
 * 适用场景：算法步骤固定、不同实现只有部分步骤差异
 */

abstract class AbstractTemplate {
    
    // 模板方法：定义算法的骨架（final防止子类修改流程）
    public final void templateMethod() {
        step1();
        step2();
        step3();
    }
    
    // 抽象方法：由子类实现
    protected abstract void step1();
    protected abstract void step2();
    protected abstract void step3();
}

class ConcreteTemplateA extends AbstractTemplate {
    @Override
    protected void step1() {
        System.out.println("具体A - 步骤1：准备资源");
    }
    
    @Override
    protected void step2() {
        System.out.println("具体A - 步骤2：执行业务逻辑");
    }
    
    @Override
    protected void step3() {
        System.out.println("具体A - 步骤3：清理资源");
    }
}

class ConcreteTemplateB extends AbstractTemplate {
    @Override
    protected void step1() {
        System.out.println("具体B - 步骤1：初始化参数");
    }
    
    @Override
    protected void step2() {
        System.out.println("具体B - 步骤2：处理数据");
    }
    
    @Override
    protected void step3() {
        System.out.println("具体B - 步骤3：返回结果");
    }
}

public class TemplateMethodPattern {
    public static void main(String[] args) {
        System.out.println("========== 模板方法模式演示 ==========\n");
        
        System.out.println("执行具体实现A的模板方法：");
        AbstractTemplate templateA = new ConcreteTemplateA();
        templateA.templateMethod();
        
        System.out.println("\n执行具体实现B的模板方法：");
        AbstractTemplate templateB = new ConcreteTemplateB();
        templateB.templateMethod();
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

/**
 * 2. 工厂模式（Factory Pattern）
 * 
 * 主要用途：创建对象时不暴露创建逻辑，而是通过工厂方法返回所需的对象
 * 核心思想：使用工厂类来创建对象，将对象的创建与使用分离
 * 适用场景：创建不同类型的对象、减少类之间的耦合、统一对象创建的逻辑
 * 
 * 实现方式：
 * 1. 定义产品接口 - 规范所有产品的行为
 * 2. 具体产品实现 - 实现产品接口的具体类
 * 3. 工厂类 - 根据参数类型创建不同的产品
 */

// 产品接口：定义所有产品必须实现的方法
interface Product {
    void operate();
    String getProductName();
}

// 具体产品A
class ConcreteProductA implements Product {
    
    @Override
    public void operate() {
        System.out.println("产品A执行特定操作");
    }
    
    @Override
    public String getProductName() {
        return "产品A";
    }
}

// 具体产品B
class ConcreteProductB implements Product {
    
    @Override
    public void operate() {
        System.out.println("产品B执行特定操作");
    }
    
    @Override
    public String getProductName() {
        return "产品B";
    }
}

// 具体产品C
class ConcreteProductC implements Product {
    
    @Override
    public void operate() {
        System.out.println("产品C执行特定操作");
    }
    
    @Override
    public String getProductName() {
        return "产品C";
    }
}

// 工厂类：负责创建产品对象
// 这是工厂模式的核心，所有对象创建逻辑都集中在这里
class ProductFactory {
    
    /**
     * 工厂方法：根据产品类型创建相应的产品对象
     * 这样客户端无需知道具体产品类的细节，只需与工厂交互
     * 
     * @param productType 产品类型标识符
     * @return 相应的产品对象，如果类型不存在则返回null
     */
    public static Product createProduct(String productType) {
        System.out.println("工厂正在创建：" + productType);
        
        switch (productType.toUpperCase()) {
            case "A":
                return new ConcreteProductA();
            case "B":
                return new ConcreteProductB();
            case "C":
                return new ConcreteProductC();
            default:
                System.out.println("未知的产品类型：" + productType);
                return null;
        }
    }
}

// 主程序：演示工厂模式
public class FactoryPattern {
    
    public static void main(String[] args) {
        System.out.println("========== 工厂模式演示 ==========\n");
        
        // 演示创建不同类型的产品
        System.out.println("场景1：创建产品A");
        Product productA = ProductFactory.createProduct("A");
        if (productA != null) {
            System.out.println("成功创建：" + productA.getProductName());
            productA.operate();
        }
        
        System.out.println("\n场景2：创建产品B");
        Product productB = ProductFactory.createProduct("B");
        if (productB != null) {
            System.out.println("成功创建：" + productB.getProductName());
            productB.operate();
        }
        
        System.out.println("\n场景3：创建产品C");
        Product productC = ProductFactory.createProduct("C");
        if (productC != null) {
            System.out.println("成功创建：" + productC.getProductName());
            productC.operate();
        }
        
        System.out.println("\n场景4：创建未知产品");
        Product unknownProduct = ProductFactory.createProduct("D");
        
        System.out.println("\n工厂模式优势：");
        System.out.println("1. 客户端无需知道具体的产品类");
        System.out.println("2. 所有创建逻辑集中在工厂类");
        System.out.println("3. 易于扩展新的产品类型");
        System.out.println("4. 减少客户端与产品类的耦合");
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

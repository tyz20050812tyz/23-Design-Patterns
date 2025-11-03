/**
 * 3. 抽象工厂模式（Abstract Factory Pattern）
 * 
 * 主要用途：创建一系列相关的对象族，无需指定具体类
 * 核心思想：通过抽象工厂接口来创建一族相关的产品，客户端依赖抽象工厂而非具体工厂
 * 适用场景：系统需要与多个产品族配合工作、产品族容易扩展、强调产品的一致性
 * 
 * 实现方式：
 * 1. 定义抽象产品接口 - 每个产品类型都有一个接口
 * 2. 具体产品类 - 实现各个产品接口的具体类
 * 3. 抽象工厂接口 - 定义创建产品族的方法
 * 4. 具体工厂类 - 实现创建特定产品族的工厂
 */

// ==================== 第一层：产品接口定义 ====================

// 按钮接口：不同UI风格的按钮都要实现这个接口
interface Button {
    void paint();
    String getStyle();
}

// 复选框接口：不同UI风格的复选框都要实现这个接口
interface CheckBox {
    void paint();
    String getStyle();
}

// ==================== 第二层：具体产品实现 ====================

// Windows风格的按钮
class WindowsButton implements Button {
    @Override
    public void paint() {
        System.out.println("  ┌────────────┐");
        System.out.println("  │ Windows按钮 │");
        System.out.println("  └────────────┘");
    }
    
    @Override
    public String getStyle() {
        return "Windows风格";
    }
}

// Windows风格的复选框
class WindowsCheckBox implements CheckBox {
    @Override
    public void paint() {
        System.out.println("  ☐ Windows复选框");
    }
    
    @Override
    public String getStyle() {
        return "Windows风格";
    }
}

// Mac风格的按钮
class MacButton implements Button {
    @Override
    public void paint() {
        System.out.println("  ◉─────────────◉");
        System.out.println("  │  Mac 按钮   │");
        System.out.println("  ◉─────────────◉");
    }
    
    @Override
    public String getStyle() {
        return "Mac风格";
    }
}

// Mac风格的复选框
class MacCheckBox implements CheckBox {
    @Override
    public void paint() {
        System.out.println("  ◆ Mac复选框");
    }
    
    @Override
    public String getStyle() {
        return "Mac风格";
    }
}

// Linux风格的按钮
class LinuxButton implements Button {
    @Override
    public void paint() {
        System.out.println("  +----------+");
        System.out.println("  | Linux按钮 |");
        System.out.println("  +----------+");
    }
    
    @Override
    public String getStyle() {
        return "Linux风格";
    }
}

// Linux风格的复选框
class LinuxCheckBox implements CheckBox {
    @Override
    public void paint() {
        System.out.println("  [ ] Linux复选框");
    }
    
    @Override
    public String getStyle() {
        return "Linux风格";
    }
}

// ==================== 第三层：抽象工厂接口 ====================

/**
 * 抽象工厂接口：定义创建产品族的方法
 * 每个方法都返回一个抽象产品接口，而不是具体产品
 * 这样可以解耦客户端与具体产品的依赖
 */
interface GUIFactory {
    Button createButton();
    CheckBox createCheckBox();
}

// ==================== 第四层：具体工厂实现 ====================

/**
 * Windows工厂：创建Windows风格的UI组件族
 * 实现了GUIFactory接口，负责创建Windows风格的所有组件
 */
class WindowsFactory implements GUIFactory {
    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public CheckBox createCheckBox() {
        return new WindowsCheckBox();
    }
}

/**
 * Mac工厂：创建Mac风格的UI组件族
 * 实现了GUIFactory接口，负责创建Mac风格的所有组件
 */
class MacFactory implements GUIFactory {
    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public CheckBox createCheckBox() {
        return new MacCheckBox();
    }
}

/**
 * Linux工厂：创建Linux风格的UI组件族
 * 实现了GUIFactory接口，负责创建Linux风格的所有组件
 */
class LinuxFactory implements GUIFactory {
    @Override
    public Button createButton() {
        return new LinuxButton();
    }

    @Override
    public CheckBox createCheckBox() {
        return new LinuxCheckBox();
    }
}

// ==================== 应用程序：使用抽象工厂 ====================

/**
 * GUI应用程序：使用工厂来创建UI组件
 * 关键点：应用程序只依赖抽象工厂和抽象产品，不依赖具体的实现
 */
class GUIApplication {
    
    private Button button;
    private CheckBox checkBox;
    
    // 构造函数接收一个抽象工厂
    // 这样可以灵活切换不同的UI风格
    public GUIApplication(GUIFactory factory) {
        // 通过工厂创建组件，而不是直接new具体类
        button = factory.createButton();
        checkBox = factory.createCheckBox();
    }
    
    // 渲染UI界面
    public void render() {
        System.out.println("正在渲染UI界面：");
        button.paint();
        checkBox.paint();
    }
}

// ==================== 主程序：演示抽象工厂模式 ====================

public class AbstractFactoryPattern {
    
    public static void main(String[] args) {
        System.out.println("========== 抽象工厂模式演示 ==========\n");
        
        // 场景1：运行Windows风格的应用
        System.out.println("场景1：Windows操作系统上的应用");
        System.out.println("─────────────────────");
        GUIFactory windowsFactory = new WindowsFactory();
        GUIApplication windowsApp = new GUIApplication(windowsFactory);
        windowsApp.render();
        
        System.out.println("\n场景2：Mac操作系统上的应用");
        System.out.println("─────────────────────");
        GUIFactory macFactory = new MacFactory();
        GUIApplication macApp = new GUIApplication(macFactory);
        macApp.render();
        
        System.out.println("\n场景3：Linux操作系统上的应用");
        System.out.println("─────────────────────");
        GUIFactory linuxFactory = new LinuxFactory();
        GUIApplication linuxApp = new GUIApplication(linuxFactory);
        linuxApp.render();
        
        System.out.println("\n抽象工厂模式优势：");
        System.out.println("1. 确保相关产品的一致性 - Windows的按钮和复选框风格一致");
        System.out.println("2. 隐藏产品的具体实现细节");
        System.out.println("3. 易于增加新的产品族（如新的UI风格）");
        System.out.println("4. 客户端代码不需要修改就能切换产品族");
        System.out.println("5. 单一职责原则 - 每个工厂只负责创建一个产品族");
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

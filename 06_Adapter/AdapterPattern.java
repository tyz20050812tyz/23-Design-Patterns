/**
 * 6. 适配器模式（Adapter Pattern）
 * 
 * 主要用途：将一个类的接口转换为客户端所期望的另一个接口
 * 核心思想：通过适配器类来实现不兼容接口之间的协作
 * 适用场景：集成第三方库、接口升级、系统集成、遗留代码改造
 * 
 * 实现方式：
 * 1. 目标接口 - 客户端期望的接口
 * 2. 被适配者类 - 现有的、需要被适配的类
 * 3. 适配器类 - 实现目标接口，并使用被适配者类来完成工作
 */

// ==================== 目标接口 ====================

/**
 * Target接口：客户端期望的标准接口
 * 这是适配器需要实现的接口
 */
interface Target {
    void request();
}

// ==================== 被适配者类 ====================

/**
 * Adaptee类：现有的、需要被适配的类
 * 这个类有现成的功能，但接口不符合客户端的期望
 */
class Adaptee {
    
    // 被适配者类提供的方法，但方法名和参数与目标接口不一致
    public void specificRequest() {
        System.out.println("被适配者执行的特定请求");
    }
    
    public String getStatus() {
        return "Adaptee工作正常";
    }
}

// ==================== 类适配器（继承方式） ====================

/**
 * 类适配器：通过继承Adaptee类来实现适配
 * 这种方式使用继承，将Adaptee与Target结合起来
 */
class ClassAdapter extends Adaptee implements Target {
    
    @Override
    public void request() {
        System.out.println("类适配器：正在适配请求");
        // 调用被适配者的方法
        this.specificRequest();
        System.out.println("适配状态：" + this.getStatus());
    }
}

// ==================== 对象适配器（组合方式） ====================

/**
 * 对象适配器：通过组合Adaptee对象来实现适配
 * 这种方式使用组合，更灵活，推荐使用
 */
class ObjectAdapter implements Target {
    
    // 持有被适配者的引用
    private Adaptee adaptee;
    
    // 构造函数：接收被适配者
    public ObjectAdapter(Adaptee adaptee) {
        this.adaptee = adaptee;
    }
    
    @Override
    public void request() {
        System.out.println("对象适配器：正在适配请求");
        // 通过组合调用被适配者的方法
        adaptee.specificRequest();
        System.out.println("适配状态：" + adaptee.getStatus());
    }
}

// ==================== 电源适配器示例 ====================

/**
 * 实际例子：电源适配器
 * 将220V交流电转换为USB 5V直流电
 */

// USB接口：目标接口
interface USBCharger {
    int getVoltage();  // 获取电压
    void charge();     // 充电
}

// 交流电：被适配者
class ACPowerSupply {
    public int getACVoltage() {
        return 220;  // 220V交流电
    }
    
    public void supplyPower() {
        System.out.println("提供220V交流电");
    }
}

// 电源适配器：将交流电适配为USB充电
class PowerAdapter implements USBCharger {
    
    private ACPowerSupply acPower;
    
    public PowerAdapter(ACPowerSupply acPower) {
        this.acPower = acPower;
    }
    
    @Override
    public int getVoltage() {
        // 将220V转换为5V
        return 5;
    }
    
    @Override
    public void charge() {
        System.out.println("适配器正在工作...");
        acPower.supplyPower();
        System.out.println("输出USB 5V电压，为设备充电");
    }
}

// ==================== 数据库驱动适配器示例 ====================

// 旧的数据库接口
interface OldDatabaseAPI {
    void query(String sql);
}

class OldMySQLDB implements OldDatabaseAPI {
    @Override
    public void query(String sql) {
        System.out.println("使用老版本MySQL驱动执行查询：" + sql);
    }
}

// 新的数据库接口
interface NewDatabaseAPI {
    void executeQuery(String queryString);
}

// 数据库驱动适配器
class DatabaseAdapter implements NewDatabaseAPI {
    
    private OldDatabaseAPI oldDB;
    
    public DatabaseAdapter(OldDatabaseAPI oldDB) {
        this.oldDB = oldDB;
    }
    
    @Override
    public void executeQuery(String queryString) {
        System.out.println("新API适配器将请求转发给旧驱动...");
        // 适配：新API调用转换为旧API调用
        oldDB.query(queryString);
    }
}

// ==================== 演示程序 ====================

public class AdapterPattern {
    
    public static void main(String[] args) {
        System.out.println("========== 适配器模式演示 ==========\n");
        
        // 场景1：基础适配器示例
        System.out.println("场景1：基础适配器示例");
        System.out.println("─────────────────────");
        
        // 使用被适配者
        Adaptee adaptee = new Adaptee();
        
        // 通过适配器使被适配者符合目标接口
        Target classAdapter = new ClassAdapter();
        classAdapter.request();
        
        System.out.println();
        
        Target objectAdapter = new ObjectAdapter(adaptee);
        objectAdapter.request();
        
        // 场景2：电源适配器
        System.out.println("\n\n场景2：电源适配器示例");
        System.out.println("─────────────────────");
        
        // 有220V交流电源
        ACPowerSupply acPower = new ACPowerSupply();
        System.out.println("原始电源提供：" + acPower.getACVoltage() + "V交流电");
        
        // 通过适配器转换为USB 5V
        USBCharger charger = new PowerAdapter(acPower);
        System.out.println("经过适配器后提供：" + charger.getVoltage() + "V直流电");
        charger.charge();
        
        // 场景3：数据库驱动适配器
        System.out.println("\n\n场景3：数据库驱动升级适配");
        System.out.println("─────────────────────");
        
        // 旧的数据库驱动
        OldDatabaseAPI oldDB = new OldMySQLDB();
        
        // 通过适配器使用新API
        NewDatabaseAPI newDB = new DatabaseAdapter(oldDB);
        
        System.out.println("使用新API调用：");
        newDB.executeQuery("SELECT * FROM users WHERE age > 18");
        
        System.out.println("\n\n适配器模式的优势：");
        System.out.println("1. 提高类的复用率 - 无需修改现有类就能使用");
        System.out.println("2. 增加类的透明性 - 隐藏具体实现细节");
        System.out.println("3. 灵活性高 - 支持多种适配方式");
        System.out.println("4. 解决接口不兼容问题 - 集成不同来源的代码");
        System.out.println("5. 开闭原则 - 对扩展开放，对修改关闭");
        
        System.out.println("\n适配器模式vs装饰器模式：");
        System.out.println("  适配器：改变接口，使不兼容的接口能协作");
        System.out.println("  装饰器：不改变接口，只增强功能");
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

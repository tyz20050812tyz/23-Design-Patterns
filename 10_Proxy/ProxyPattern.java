/**
 * 10. 代理模式（Proxy Pattern）
 * 主要用途：为另一个对象提供代理或占位符，控制对原对象的访问
 * 核心思想：通过代理对象来控制对真实对象的访问
 * 适用场景：延迟加载、访问控制、日志记录、性能监控
 */

// 主题接口
interface Subject {
    void operation();
}

// 真实主题
class RealSubject implements Subject {
    
    public RealSubject() {
        System.out.println("RealSubject对象被创建");
    }
    
    @Override
    public void operation() {
        System.out.println("RealSubject执行真实操作");
    }
}

// 代理主题
class ProxySubject implements Subject {
    
    private RealSubject realSubject;  // 延迟初始化
    
    @Override
    public void operation() {
        System.out.println("代理：执行前处理");
        
        // 延迟加载：只在需要时创建真实对象
        if (realSubject == null) {
            System.out.println("代理：首次访问，创建真实对象");
            realSubject = new RealSubject();
        }
        
        // 执行真实对象的操作
        realSubject.operation();
        
        System.out.println("代理：执行后处理");
    }
}

// ==================== 访问控制代理 ====================

interface DataAccess {
    void access(String data);
}

class RealDataAccess implements DataAccess {
    @Override
    public void access(String data) {
        System.out.println("访问数据：" + data);
    }
}

class SecureDataAccessProxy implements DataAccess {
    
    private RealDataAccess realAccess;
    private String userRole;  // 用户角色
    
    public SecureDataAccessProxy(String userRole) {
        this.userRole = userRole;
        this.realAccess = new RealDataAccess();
    }
    
    @Override
    public void access(String data) {
        // 权限检查：只有admin可以访问
        if ("admin".equals(userRole)) {
            realAccess.access(data);
        } else {
            System.out.println("访问被拒绝：用户" + userRole + "没有权限");
        }
    }
}

// ==================== 性能监控代理 ====================

interface DataService {
    String fetchData(String key);
}

class RealDataService implements DataService {
    @Override
    public String fetchData(String key) {
        try {
            // 模拟耗时操作
            Thread.sleep(1000);
            return "数据-" + key;
        } catch (InterruptedException e) {
            return null;
        }
    }
}

class PerformanceMonitorProxy implements DataService {
    
    private RealDataService realService;
    
    public PerformanceMonitorProxy() {
        this.realService = new RealDataService();
    }
    
    @Override
    public String fetchData(String key) {
        long startTime = System.currentTimeMillis();
        
        System.out.println("监控：开始获取数据...");
        String result = realService.fetchData(key);
        
        long endTime = System.currentTimeMillis();
        System.out.println("监控：数据获取完成，耗时 " + (endTime - startTime) + "ms");
        
        return result;
    }
}

// 演示程序
public class ProxyPattern {
    public static void main(String[] args) {
        System.out.println("========== 代理模式演示 ==========\n");
        
        // 场景1：延迟加载
        System.out.println("场景1：延迟加载代理");
        System.out.println("─────────────────────");
        System.out.println("第一次调用时才创建真实对象：");
        
        Subject proxy = new ProxySubject();
        System.out.println("代理对象已创建，但真实对象还未创建");
        
        System.out.println("\n调用operation()方法：");
        proxy.operation();
        
        System.out.println("\n再次调用operation()方法（复用已创建的对象）：");
        proxy.operation();
        
        // 场景2：访问控制
        System.out.println("\n\n场景2：访问控制代理");
        System.out.println("─────────────────────");
        
        DataAccess adminAccess = new SecureDataAccessProxy("admin");
        DataAccess userAccess = new SecureDataAccessProxy("user");
        
        System.out.println("Admin用户访问数据：");
        adminAccess.access("用户密码表");
        
        System.out.println("\n普通用户访问数据：");
        userAccess.access("用户密码表");
        
        // 场景3：性能监控
        System.out.println("\n\n场景3：性能监控代理");
        System.out.println("─────────────────────");
        
        DataService service = new PerformanceMonitorProxy();
        System.out.println("结果：" + service.fetchData("user-001"));
        
        System.out.println("\n\n代理模式的优势：");
        System.out.println("1. 延迟加载 - 减少不必要的初始化");
        System.out.println("2. 访问控制 - 实现权限管理");
        System.out.println("3. 日志记录 - 记录所有操作");
        System.out.println("4. 性能监控 - 统计操作耗时");
        System.out.println("5. 缓存管理 - 缓存频繁访问的数据");
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

/**
 * 4. 建造者模式（Builder Pattern）
 * 
 * 主要用途：将复杂对象的构造与表示分离，使得相同的构造过程可以产生不同的表示
 * 核心思想：使用Builder内部类逐步构建对象，最后调用build()方法返回最终对象
 * 适用场景：对象参数多且部分参数可选、需要生成不同表示的对象、构造过程复杂
 * 
 * 实现方式：
 * 1. 目标类 - 需要构建的复杂对象
 * 2. Builder类 - 用于构建目标对象的辅助类
 * 3. 链式调用 - 每个setter方法返回Builder本身，支持流式API
 * 4. build()方法 - 最后调用以返回构建完成的对象
 */

// ==================== 目标类：计算机配置 ====================

/**
 * Computer类：代表要构建的复杂对象
 * 包含多个属性，其中有些是必须的，有些是可选的
 */
class Computer {
    
    // 必须的属性
    private String cpu;           // CPU类型
    private String motherboard;   // 主板
    private String memory;        // 内存
    
    // 可选的属性
    private String hardDrive;     // 硬盘
    private String gpu;           // 显卡
    private String powerSupply;   // 电源
    private boolean hasWifi;      // 是否有Wi-Fi
    private boolean hasBlutooth;  // 是否有蓝牙
    
    // 私有构造函数，只能通过Builder创建
    private Computer(ComputerBuilder builder) {
        this.cpu = builder.cpu;
        this.motherboard = builder.motherboard;
        this.memory = builder.memory;
        this.hardDrive = builder.hardDrive;
        this.gpu = builder.gpu;
        this.powerSupply = builder.powerSupply;
        this.hasWifi = builder.hasWifi;
        this.hasBlutooth = builder.hasBlutooth;
    }
    
    // 显示计算机配置信息
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("计算机配置信息:\n");
        sb.append("  CPU: ").append(cpu).append("\n");
        sb.append("  主板: ").append(motherboard).append("\n");
        sb.append("  内存: ").append(memory).append("\n");
        sb.append("  硬盘: ").append(hardDrive).append("\n");
        sb.append("  显卡: ").append(gpu).append("\n");
        sb.append("  电源: ").append(powerSupply).append("\n");
        sb.append("  Wi-Fi: ").append(hasWifi ? "有" : "无").append("\n");
        sb.append("  蓝牙: ").append(hasBlutooth ? "有" : "无");
        return sb.toString();
    }
    
    // 获取配置摘要
    public void displayConfig() {
        System.out.println(toString());
    }
    
    // ==================== 静态Builder类 ====================
    
    /**
     * ComputerBuilder：计算机建造者
     * 负责逐步构建Computer对象
     * 这个类是建造者模式的核心
     */
    public static class ComputerBuilder {
        
        // 必须的属性：需要在构造函数中设置
        private String cpu;
        private String motherboard;
        private String memory;
        
        // 可选的属性：有默认值
        private String hardDrive = "256GB SSD";
        private String gpu = "集成显卡";
        private String powerSupply = "500W";
        private boolean hasWifi = false;
        private boolean hasBlutooth = false;
        
        /**
         * 构造函数：设置必须的属性
         * 建造者模式强制要求设置必须的属性
         */
        public ComputerBuilder(String cpu, String motherboard, String memory) {
            this.cpu = cpu;
            this.motherboard = motherboard;
            this.memory = memory;
        }
        
        /**
         * 链式调用：设置硬盘
         * 每个方法都返回this，使得可以链式调用
         */
        public ComputerBuilder setHardDrive(String hardDrive) {
            this.hardDrive = hardDrive;
            return this;  // 返回Builder本身，支持链式调用
        }
        
        /**
         * 链式调用：设置显卡
         */
        public ComputerBuilder setGpu(String gpu) {
            this.gpu = gpu;
            return this;
        }
        
        /**
         * 链式调用：设置电源
         */
        public ComputerBuilder setPowerSupply(String powerSupply) {
            this.powerSupply = powerSupply;
            return this;
        }
        
        /**
         * 链式调用：设置Wi-Fi
         */
        public ComputerBuilder setWifi(boolean hasWifi) {
            this.hasWifi = hasWifi;
            return this;
        }
        
        /**
         * 链式调用：设置蓝牙
         */
        public ComputerBuilder setBlutooth(boolean hasBlutooth) {
            this.hasBlutooth = hasBlutooth;
            return this;
        }
        
        /**
         * build()方法：构建并返回Computer对象
         * 这是建造者模式中最后一步
         */
        public Computer build() {
            // 验证必须的属性
            if (cpu == null || motherboard == null || memory == null) {
                throw new IllegalArgumentException("CPU、主板和内存是必须的");
            }
            
            System.out.println("Builder正在构建Computer对象...");
            // 返回新的Computer实例，将此Builder的所有属性传递给它
            return new Computer(this);
        }
    }
}

// ==================== 演示程序 ====================

public class BuilderPattern {
    
    public static void main(String[] args) {
        System.out.println("========== 建造者模式演示 ==========\n");
        
        // 场景1：构建一台办公电脑（配置较低）
        System.out.println("场景1：构建办公电脑");
        System.out.println("─────────────────────");
        Computer officePC = new Computer.ComputerBuilder(
                "Intel i5-10400",
                "H410主板",
                "8GB DDR4"
        )
        .setHardDrive("512GB SSD")
        .setGpu("Intel UHD Graphics")
        .setPowerSupply("400W")
        .build();
        
        officePC.displayConfig();
        
        System.out.println("\n\n场景2：构建高性能游戏电脑");
        System.out.println("─────────────────────");
        Computer gamingPC = new Computer.ComputerBuilder(
                "Intel i9-11900K",
                "Z590主板",
                "32GB DDR4"
        )
        .setHardDrive("1TB NVMe SSD")
        .setGpu("RTX 3080 Ti")
        .setPowerSupply("1000W")
        .setWifi(true)
        .setBlutooth(true)
        .build();
        
        gamingPC.displayConfig();
        
        System.out.println("\n\n场景3：构建服务器配置");
        System.out.println("─────────────────────");
        Computer server = new Computer.ComputerBuilder(
                "AMD EPYC 7542",
                "服务器主板",
                "256GB DDR4"
        )
        .setHardDrive("4TB RAID SSD")
        .setGpu("无")
        .setPowerSupply("2000W双电源")
        .build();
        
        server.displayConfig();
        
        System.out.println("\n\n建造者模式优势：");
        System.out.println("1. 清晰的构建过程 - 逐步设置属性");
        System.out.println("2. 灵活的参数组合 - 可选属性可以省略");
        System.out.println("3. 易读的代码 - 链式调用使代码更易理解");
        System.out.println("4. 避免过多构造函数 - 无需为不同组合创建多个构造函数");
        System.out.println("5. 强制必须属性 - Builder构造函数确保必须参数被设置");
        System.out.println("6. 不可变对象 - 建完后的Computer对象是不可变的");
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

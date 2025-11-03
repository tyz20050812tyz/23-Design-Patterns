/**
 * 8. 外观模式（Facade Pattern）
 * 主要用途：提供一个统一的高层接口，隐藏子系统的复杂性
 * 核心思想：通过外观类来封装多个子系统，对外提供简化的接口
 * 适用场景：简化复杂系统的使用、解耦客户端与子系统
 */

// 子系统类：电影票订购系统
class MovieTicketSubsystem {
    public void checkSeats(String movieName) {
        System.out.println("检查《" + movieName + "》的座位信息");
    }
    
    public void selectSeat(String seatNo) {
        System.out.println("选择座位：" + seatNo);
    }
}

// 子系统类：支付系统
class PaymentSubsystem {
    public void processPayment(double amount) {
        System.out.println("处理支付：" + amount + "元");
    }
    
    public void generateReceipt(String orderId) {
        System.out.println("生成收据，订单号：" + orderId);
    }
}

// 子系统类：通知系统
class NotificationSubsystem {
    public void sendConfirmationEmail(String email) {
        System.out.println("发送确认邮件到：" + email);
    }
    
    public void sendTicketSMS(String phone) {
        System.out.println("发送电子票到手机：" + phone);
    }
}

// 外观类：统一处理电影票订购的所有步骤
class MovieTicketFacade {
    
    private MovieTicketSubsystem ticketSubsystem;
    private PaymentSubsystem paymentSubsystem;
    private NotificationSubsystem notificationSubsystem;
    
    public MovieTicketFacade() {
        this.ticketSubsystem = new MovieTicketSubsystem();
        this.paymentSubsystem = new PaymentSubsystem();
        this.notificationSubsystem = new NotificationSubsystem();
    }
    
    /**
     * 外观方法：完整的电影票订购流程
     * 客户端只需调用这一个方法，而不需要知道内部的子系统细节
     */
    public void bookMovieTicket(String movieName, String seatNo, 
                                 double price, String email, String phone) {
        System.out.println("\n开始订购电影票...");
        
        // 调用各个子系统完成订购流程
        ticketSubsystem.checkSeats(movieName);
        ticketSubsystem.selectSeat(seatNo);
        
        paymentSubsystem.processPayment(price);
        paymentSubsystem.generateReceipt("ORDER-" + System.currentTimeMillis());
        
        notificationSubsystem.sendConfirmationEmail(email);
        notificationSubsystem.sendTicketSMS(phone);
        
        System.out.println("订购完成！✓");
    }
}

// 演示程序
public class FacadePattern {
    public static void main(String[] args) {
        System.out.println("========== 外观模式演示 ==========\n");
        
        System.out.println("场景：使用外观模式简化电影票订购流程");
        System.out.println("─────────────────────────────");
        
        // 创建外观对象
        MovieTicketFacade facade = new MovieTicketFacade();
        
        // 客户端只需调用一个方法，完成整个订购流程
        facade.bookMovieTicket("复仇者联盟4", "A6", 68.0, 
                              "user@example.com", "13800138000");
        
        System.out.println("\n\n外观模式的优势：");
        System.out.println("1. 简化接口 - 复杂流程变成一个简单的方法调用");
        System.out.println("2. 解耦客户端 - 客户端不需要知道子系统的细节");
        System.out.println("3. 易于维护 - 子系统变化不影响客户端");
        System.out.println("4. 分层设计 - 清晰的系统架构");
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

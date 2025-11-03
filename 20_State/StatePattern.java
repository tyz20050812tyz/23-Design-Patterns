/**
 * 20. 状态模式（State Pattern）
 * 主要用途：允许对象在其内部状态改变时改变其行为
 * 核心思想：将对象的行为与状态分离，通过状态对象来改变行为
 * 适用场景：状态转移复杂、避免大量if-else语句
 */

interface State {
    void handle(Context context);
}

class StateA implements State {
    @Override
    public void handle(Context context) {
        System.out.println("处理状态A，转移到状态B");
        context.setState(new StateB());
    }
}

class StateB implements State {
    @Override
    public void handle(Context context) {
        System.out.println("处理状态B，转移到状态A");
        context.setState(new StateA());
    }
}

class Context {
    private State state;
    
    public Context(State initialState) {
        this.state = initialState;
    }
    
    public void setState(State state) {
        this.state = state;
    }
    
    public void request() {
        state.handle(this);
    }
}

public class StatePattern {
    public static void main(String[] args) {
        System.out.println("========== 状态模式演示 ==========\n");
        
        Context context = new Context(new StateA());
        
        System.out.println("第1次请求：");
        context.request();
        
        System.out.println("\n第2次请求：");
        context.request();
        
        System.out.println("\n第3次请求：");
        context.request();
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

/**
 * 14. 命令模式（Command Pattern）
 * 主要用途：将请求封装为一个对象，支持参数化、排队、撤销
 * 核心思想：将命令作为一个对象传递
 * 适用场景：undo/redo操作、事务处理、任务队列
 */

import java.util.*;

interface Command {
    void execute();
    void undo();
}

class Light {
    public void on() {
        System.out.println("灯已打开");
    }
    
    public void off() {
        System.out.println("灯已关闭");
    }
}

class LightOnCommand implements Command {
    private Light light;
    
    public LightOnCommand(Light light) {
        this.light = light;
    }
    
    @Override
    public void execute() {
        light.on();
    }
    
    @Override
    public void undo() {
        light.off();
    }
}

class LightOffCommand implements Command {
    private Light light;
    
    public LightOffCommand(Light light) {
        this.light = light;
    }
    
    @Override
    public void execute() {
        light.off();
    }
    
    @Override
    public void undo() {
        light.on();
    }
}

class RemoteControl {
    private Stack<Command> commandHistory = new Stack<>();
    
    public void pressButton(Command command) {
        command.execute();
        commandHistory.push(command);
    }
    
    public void undo() {
        if (!commandHistory.isEmpty()) {
            Command lastCommand = commandHistory.pop();
            lastCommand.undo();
        }
    }
}

public class CommandPattern {
    public static void main(String[] args) {
        System.out.println("========== 命令模式演示 ==========\n");
        
        Light light = new Light();
        RemoteControl remote = new RemoteControl();
        
        System.out.println("第1步：打开灯");
        remote.pressButton(new LightOnCommand(light));
        
        System.out.println("\n第2步：关闭灯");
        remote.pressButton(new LightOffCommand(light));
        
        System.out.println("\n第3步：撤销（打开灯）");
        remote.undo();
        
        System.out.println("\n第4步：撤销（关闭灯）");
        remote.undo();
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

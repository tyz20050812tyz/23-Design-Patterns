/**
 * 9. 享元模式（Flyweight Pattern）
 * 主要用途：共享细粒度对象，减少内存占用
 * 核心思想：将对象的状态分为内部状态和外部状态，共享内部状态
 * 适用场景：创建大量相似对象、需要优化内存使用
 */

import java.util.*;

// 享元对象：字符
class Character {
    private char value;           // 内部状态：字符值（共享）
    private String fontName;      // 内部状态：字体（共享）
    private int fontSize;         // 内部状态：字体大小（共享）
    
    public Character(char value, String fontName, int fontSize) {
        this.value = value;
        this.fontName = fontName;
        this.fontSize = fontSize;
    }
    
    /**
     * 外部状态：位置（由客户端传入）
     * 位置不属于享元对象，而是由使用者指定
     */
    public void display(int row, int column) {
        System.out.println("字符'" + value + "' 在位置(" + row + "," + column + 
                          ")，字体:" + fontName + " 大小:" + fontSize);
    }
}

// 享元工厂：创建和管理享元对象
class CharacterFactory {
    
    // 享元池：存储已创建的享元对象
    private static Map<String, Character> characters = new HashMap<>();
    
    /**
     * 获取或创建享元对象
     * 如果对象存在，直接返回；不存在则创建新的
     */
    public static Character getCharacter(char value, String fontName, int fontSize) {
        String key = value + "-" + fontName + "-" + fontSize;
        
        if (!characters.containsKey(key)) {
            // 创建新的享元对象
            Character character = new Character(value, fontName, fontSize);
            characters.put(key, character);
            System.out.println("创建新的享元对象：" + key);
        } else {
            System.out.println("重用已有的享元对象：" + key);
        }
        
        return characters.get(key);
    }
    
    public static int getCharacterCount() {
        return characters.size();
    }
}

// 演示程序
public class FlyweightPattern {
    public static void main(String[] args) {
        System.out.println("========== 享元模式演示 ==========\n");
        
        System.out.println("场景：使用享元模式显示文本\n");
        
        // 显示同一个字符多次，利用享元模式减少对象创建
        System.out.println("创建1000个字符对象（含重复）：");
        System.out.println("─────────────────────");
        
        long startTime = System.currentTimeMillis();
        
        // 模拟文本处理：创建多个相同的字符
        for (int i = 0; i < 100; i++) {
            // 字符'A'在不同位置重复使用
            Character charA = CharacterFactory.getCharacter('A', "Arial", 12);
            if (i < 3) {  // 只显示前3个
                charA.display(0, i);
            }
            
            // 字符'B'在不同位置重复使用
            Character charB = CharacterFactory.getCharacter('B', "Arial", 12);
            if (i < 3) {
                charB.display(1, i);
            }
            
            // 字符'C'不同字体和大小
            Character charC = CharacterFactory.getCharacter('C', "Times", 14);
            if (i < 3) {
                charC.display(2, i);
            }
        }
        
        long endTime = System.currentTimeMillis();
        
        System.out.println("\n创建结束，总耗时：" + (endTime - startTime) + "ms");
        System.out.println("实际创建的享元对象数量：" + CharacterFactory.getCharacterCount());
        System.out.println("如果不使用享元模式，需要创建的对象数量：300");
        System.out.println("对象节省率：" + 
                          String.format("%.1f%%", 
                          (1 - (float)CharacterFactory.getCharacterCount()/300)*100));
        
        System.out.println("\n\n享元模式的优势：");
        System.out.println("1. 大幅减少对象数量 - 从300个减少到3个");
        System.out.println("2. 节省内存 - 共享相同的内部状态");
        System.out.println("3. 提高性能 - 减少对象创建和垃圾回收开销");
        System.out.println("4. 灵活性 - 外部状态由客户端管理");
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

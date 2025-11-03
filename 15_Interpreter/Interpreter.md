# 解释器模式（Interpreter Pattern）

## 📋 模式概述

| 属性 | 描述 |
|------|------|
| **模式名称** | Interpreter Pattern |
| **模式分类** | 行为模式（Behavioral Pattern） |
| **主要用途** | 为语言定义语法并解释 |
| **核心思想** | 为语法树中的每种语法定义解释器 |
| **适用场景** | SQL解析、表达式求值、DSL |

## 📐 UML类图

```mermaid
classDiagram
    class Expression {
        <<interface>>
        +interpret(Context) Object
    }
    
    class TerminalExpression {
        -value: String
        +interpret(Context) Object
    }
    
    class NonTerminalExpression {
        -left: Expression
        -right: Expression
        +interpret(Context) Object
    }
    
    Expression <|.. TerminalExpression
    Expression <|.. NonTerminalExpression
    NonTerminalExpression --> Expression
```

## 💻 核心实现

```java
interface Expression {
    Object interpret(Context context);
}

class TerminalExpression implements Expression {
    private String value;
    
    public TerminalExpression(String value) {
        this.value = value;
    }
    
    @Override
    public Object interpret(Context context) {
        return context.getValue(value);
    }
}

class OrExpression implements Expression {
    private Expression expr1;
    private Expression expr2;
    
    public OrExpression(Expression expr1, Expression expr2) {
        this.expr1 = expr1;
        this.expr2 = expr2;
    }
    
    @Override
    public Object interpret(Context context) {
        return (Boolean)expr1.interpret(context) || 
               (Boolean)expr2.interpret(context);
    }
}

class AndExpression implements Expression {
    private Expression expr1;
    private Expression expr2;
    
    public AndExpression(Expression expr1, Expression expr2) {
        this.expr1 = expr1;
        this.expr2 = expr2;
    }
    
    @Override
    public Object interpret(Context context) {
        return (Boolean)expr1.interpret(context) && 
               (Boolean)expr2.interpret(context);
    }
}

class Context {
    private Map<String, Boolean> values = new HashMap<>();
    
    public void setValue(String key, Boolean value) {
        values.put(key, value);
    }
    
    public Boolean getValue(String key) {
        return values.get(key);
    }
}
```

## ✅ 优点

| 优点 | 说明 |
|------|------|
| 🎯 易于扩展 | 易于添加新的语法规则 |
| 📝 清晰结构 | 语法树结构清晰 |
| 🔄 灵活 | 支持多种解释方式 |

## ❌ 缺点

| 缺点 | 说明 |
|------|------|
| 📚 类增多 | 每种语法需要一个类 |
| ⚡ 性能低 | 递归解析效率低 |
| 🔀 复杂 | 复杂语法难以实现 |

## 🔄 应用场景

```
┌──────────────────────────────────┐
│   解释器的实际应用                │
├──────────────────────────────────┤
│ ✓ SQL解析                        │
│ ✓ 表达式求值                     │
│ ✓ 配置文件解析                   │
│ ✓ 模板引擎                       │
│ ✓ 规则引擎                       │
│ ✓ 正则表达式                     │
└──────────────────────────────────┘
```

## 🎓 总结

解释器模式用于定义一个语言的语法并为该语言定义解释器。它适用于需要解析和执行特定语言或规则的场景。

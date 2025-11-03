/**
 * 15. 解释器模式（Interpreter Pattern）
 * 主要用途：定义一个语言的语法，为该语言定义解释器
 * 核心思想：为语言中的每种语法定义一个解释器类
 * 适用场景：SQL解析、表达式求值、DSL解析
 */

interface Expression {
    boolean interpret(String context);
}

class TerminalExpression implements Expression {
    private String literal;
    
    public TerminalExpression(String literal) {
        this.literal = literal;
    }
    
    @Override
    public boolean interpret(String context) {
        return context.contains(literal);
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
    public boolean interpret(String context) {
        return expr1.interpret(context) || expr2.interpret(context);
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
    public boolean interpret(String context) {
        return expr1.interpret(context) && expr2.interpret(context);
    }
}

public class InterpreterPattern {
    public static void main(String[] args) {
        System.out.println("========== 解释器模式演示 ==========\n");
        
        Expression java_expr = new TerminalExpression("Java");
        Expression python_expr = new TerminalExpression("Python");
        Expression cpp_expr = new TerminalExpression("C++");
        
        Expression orExpr = new OrExpression(java_expr, python_expr);
        Expression andExpr = new AndExpression(java_expr, python_expr);
        
        System.out.println("场景1：或表达式 (Java或Python)");
        System.out.println("  'Java' 匹配：" + orExpr.interpret("Java"));
        System.out.println("  'Python' 匹配：" + orExpr.interpret("Python"));
        System.out.println("  'C++' 匹配：" + orExpr.interpret("C++"));
        
        System.out.println("\n场景2：与表达式 (Java且Python)");
        System.out.println("  'Java' 匹配：" + andExpr.interpret("Java"));
        System.out.println("  'JavaPython' 匹配：" + andExpr.interpret("JavaPython"));
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

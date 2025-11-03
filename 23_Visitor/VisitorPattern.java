/**
 * 23. 访问者模式（Visitor Pattern）
 * 主要用途：在不改变对象结构的前提下，为对象添加新的操作
 * 核心思想：通过访问者接口来为不同类型的对象添加不同的操作
 * 适用场景：编译器、报表生成、数据处理、遍历复杂对象结构
 */

interface Element {
    void accept(Visitor visitor);
}

class ElementA implements Element {
    @Override
    public void accept(Visitor visitor) {
        visitor.visitElementA(this);
    }
    
    public String operationA() {
        return "元素A的操作";
    }
}

class ElementB implements Element {
    @Override
    public void accept(Visitor visitor) {
        visitor.visitElementB(this);
    }
    
    public String operationB() {
        return "元素B的操作";
    }
}

interface Visitor {
    void visitElementA(ElementA elementA);
    void visitElementB(ElementB elementB);
}

class ConcreteVisitorA implements Visitor {
    @Override
    public void visitElementA(ElementA elementA) {
        System.out.println("访问者A访问 -> " + elementA.operationA());
    }
    
    @Override
    public void visitElementB(ElementB elementB) {
        System.out.println("访问者A访问 -> " + elementB.operationB());
    }
}

class ConcreteVisitorB implements Visitor {
    @Override
    public void visitElementA(ElementA elementA) {
        System.out.println("访问者B访问 -> " + elementA.operationA());
    }
    
    @Override
    public void visitElementB(ElementB elementB) {
        System.out.println("访问者B访问 -> " + elementB.operationB());
    }
}

class ObjectStructure {
    private java.util.List<Element> elements = new java.util.ArrayList<>();
    
    public void addElement(Element element) {
        elements.add(element);
    }
    
    public void accept(Visitor visitor) {
        for (Element element : elements) {
            element.accept(visitor);
        }
    }
}

public class VisitorPattern {
    public static void main(String[] args) {
        System.out.println("========== 访问者模式演示 ==========\n");
        
        ObjectStructure structure = new ObjectStructure();
        structure.addElement(new ElementA());
        structure.addElement(new ElementB());
        structure.addElement(new ElementA());
        
        Visitor visitorA = new ConcreteVisitorA();
        Visitor visitorB = new ConcreteVisitorB();
        
        System.out.println("使用访问者A访问对象结构：");
        structure.accept(visitorA);
        
        System.out.println("\n使用访问者B访问对象结构：");
        structure.accept(visitorB);
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

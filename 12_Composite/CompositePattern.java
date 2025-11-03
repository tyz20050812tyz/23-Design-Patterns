/**
 * 12. 组合模式（Composite Pattern）
 * 主要用途：将对象组合成树形结构表示整体-部分的层次结构
 * 核心思想：统一处理单个对象和组合对象，使用递归结构
 * 适用场景：树形结构、文件系统、GUI组件树、组织结构
 */

import java.util.*;

// 组件接口
abstract class TreeComponent {
    protected String name;
    
    public TreeComponent(String name) {
        this.name = name;
    }
    
    public abstract void operation();
}

// 叶子节点
class Leaf extends TreeComponent {
    
    public Leaf(String name) {
        super(name);
    }
    
    @Override
    public void operation() {
        System.out.println("叶子节点: " + name);
    }
}

// 组合节点
class Composite extends TreeComponent {
    
    private List<TreeComponent> children = new ArrayList<>();
    
    public Composite(String name) {
        super(name);
    }
    
    public void addChild(TreeComponent component) {
        children.add(component);
        System.out.println("添加子组件：" + component.getClass().getSimpleName());
    }
    
    public void removeChild(TreeComponent component) {
        children.remove(component);
    }
    
    @Override
    public void operation() {
        System.out.println("组合节点: " + name);
        // 递归调用所有子组件的operation方法
        for (TreeComponent child : children) {
            child.operation();
        }
    }
}

// ==================== 实际应用：文件系统 ====================

abstract class FileSystemNode {
    protected String name;
    protected long size;
    
    public FileSystemNode(String name, long size) {
        this.name = name;
        this.size = size;
    }
    
    public abstract void display(int indent);
    public abstract long getSize();
}

// 文件
class File extends FileSystemNode {
    
    public File(String name, long size) {
        super(name, size);
    }
    
    @Override
    public void display(int indent) {
        System.out.println(getIndent(indent) + "📄 " + name + " (" + size + " bytes)");
    }
    
    @Override
    public long getSize() {
        return size;
    }
    
    private String getIndent(int indent) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < indent; i++) {
            sb.append("  ");
        }
        return sb.toString();
    }
}

// 目录
class Directory extends FileSystemNode {
    
    private List<FileSystemNode> children = new ArrayList<>();
    
    public Directory(String name) {
        super(name, 0);
    }
    
    public void addNode(FileSystemNode node) {
        children.add(node);
    }
    
    @Override
    public void display(int indent) {
        System.out.println(getIndent(indent) + "📁 " + name + "/");
        for (FileSystemNode child : children) {
            child.display(indent + 1);
        }
    }
    
    @Override
    public long getSize() {
        long totalSize = 0;
        for (FileSystemNode child : children) {
            totalSize += child.getSize();
        }
        return totalSize;
    }
    
    private String getIndent(int indent) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < indent; i++) {
            sb.append("  ");
        }
        return sb.toString();
    }
}

// 演示程序
public class CompositePattern {
    public static void main(String[] args) {
        System.out.println("========== 组合模式演示 ==========\n");
        
        // 场景1：基础树形结构
        System.out.println("场景1：基础树形结构");
        System.out.println("─────────────────────");
        
        Composite root = new Composite("根节点");
        
        Composite branch1 = new Composite("分支1");
        Leaf leaf1 = new Leaf("叶子1");
        Leaf leaf2 = new Leaf("叶子2");
        branch1.addChild(leaf1);
        branch1.addChild(leaf2);
        
        Composite branch2 = new Composite("分支2");
        Leaf leaf3 = new Leaf("叶子3");
        branch2.addChild(leaf3);
        
        root.addChild(branch1);
        root.addChild(branch2);
        
        root.operation();
        
        // 场景2：文件系统
        System.out.println("\n\n场景2：文件系统示例");
        System.out.println("─────────────────────");
        
        Directory root_dir = new Directory("项目");
        
        Directory src = new Directory("src");
        src.addNode(new File("Main.java", 2048));
        src.addNode(new File("Utils.java", 1024));
        
        Directory lib = new Directory("lib");
        lib.addNode(new File("commons.jar", 102400));
        lib.addNode(new File("logging.jar", 51200));
        
        Directory docs = new Directory("docs");
        docs.addNode(new File("README.md", 4096));
        docs.addNode(new File("API.md", 8192));
        
        root_dir.addNode(src);
        root_dir.addNode(lib);
        root_dir.addNode(docs);
        root_dir.addNode(new File("build.xml", 2048));
        
        System.out.println("文件系统结构：");
        root_dir.display(0);
        
        System.out.println("\n总大小：" + root_dir.getSize() + " bytes");
        
        System.out.println("\n\n组合模式的优势：");
        System.out.println("1. 清晰的树形结构 - 易于理解和维护");
        System.out.println("2. 统一的处理方式 - 叶子和组合对象有相同接口");
        System.out.println("3. 递归结构 - 自然适合树形处理");
        System.out.println("4. 灵活扩展 - 易于添加新的组件类型");
        System.out.println("5. 符合OOP原则 - 体现了多态和继承");
        
        System.out.println("\n========== 演示完成 ==========");
    }
}

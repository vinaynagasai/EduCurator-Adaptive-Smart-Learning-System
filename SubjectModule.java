// File: SubjectModule.java
import javax.swing.*;
import java.awt.*;

public class SubjectModule extends JPanel {
    private JDesktopPane desktop;
    private JInternalFrame parent;
    private String subject;

    private static final Font CONTENT_TITLE = new Font("Segoe UI", Font.BOLD, 26);
    private static final Font CONTENT_HEADING = new Font("Segoe UI", Font.BOLD, 22);
    private static final Font CONTENT_BODY = new Font("Segoe UI", Font.PLAIN, 24);
    private static final Font CODE_FONT = new Font("Consolas", Font.PLAIN, 20);

    public SubjectModule(JDesktopPane d, JInternalFrame p, String subject) {
        this.desktop = d;
        this.parent = p;
        this.subject = subject;
        setLayout(new BorderLayout());
        init();
    }

    private void init() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Theme.BG);
        header.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        JLabel title = new JLabel(subject);
        title.setFont(CONTENT_TITLE);
        header.add(title, BorderLayout.WEST);

        JLabel subtitle = new JLabel("Concepts • Examples • Quick notes");
        subtitle.setFont(new Font("Segoe UI", Font.ITALIC, 16));
        header.add(subtitle, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("Segoe UI", Font.BOLD, 20));

        tabs.addTab("Basic", createConceptTab(getBasic(subject)));
        tabs.addTab("Medium", createConceptTab(getMedium(subject)));
        tabs.addTab("Difficult", createConceptTab(getDifficult(subject)));
        tabs.addTab("Examples", createExamplesTab(subject));

        add(tabs, BorderLayout.CENTER);

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton close = new JButton("Close");
        close.setFont(new Font("Segoe UI", Font.BOLD, 18));
        close.addActionListener(e -> parent.doDefaultCloseAction());
        footer.add(close);
        add(footer, BorderLayout.SOUTH);
    }

    private JScrollPane createConceptTab(String htmlContent) {
        JEditorPane pane = new JEditorPane("text/html", htmlContent);
        pane.setEditable(false);
        pane.setFont(CONTENT_BODY);
        pane.putClientProperty(JEditorPane.HONOR_DISPLAY_PROPERTIES, Boolean.TRUE);
        JScrollPane sp = new JScrollPane(pane);
        sp.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        return sp;
    }

    private JPanel createExamplesTab(String subject) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));

        JTextArea code = new JTextArea();
        code.setFont(CODE_FONT);
        code.setEditable(false);

        if ("OOP in Java".equals(subject)) {
            code.setText(
                    "// Inheritance example\n" +
                    "class Animal { void speak() { System.out.println("..."); } }\n" +
                    "class Dog extends Animal { @Override void speak() { System.out.println("Woof"); } }\n\n" +
                    "// Encapsulation example\n" +
                    "class Student {\n" +
                    "  private int age;\n" +
                    "  public void setAge(int a) { this.age = a; }\n" +
                    "  public int getAge() { return age; }\n" +
                    "}\n\n" +
                    "// Polymorphism example\n" +
                    "Animal a = new Dog();\n" +
                    "a.speak(); // calls Dog.speak()\n"
            );
        } else {
            code.setText("// Examples for " + subject + "\n\n/* Add short examples or pseudocode relevant to the subject here. */\n");
        }

        p.add(new JScrollPane(code), BorderLayout.CENTER);
        return p;
    }

    private String getBasic(String subject) {
        if ("OOP in Java".equals(subject)) {
            return wrapHtml("Basic Concepts", new String[] {
                "<b>1. What is a Class?</b><br/>A class is a template describing attributes and behaviors. Example: class Student { String name; int id; }",
                "<b>2. What is an Object?</b><br/>An object is an instance of a class carrying state and behavior.",
                "<b>3. Attributes / Fields</b><br/>Variables inside a class that hold object state.",
                "<b>4. Methods</b><br/>Functions inside a class that define behavior.",
                "<b>5. Constructor</b><br/>Special method to initialize new objects (same name as class).",
                "<b>6. Encapsulation</b><br/>Hide internal state using private fields and expose via getters/setters.",
                "<b>7. Abstraction</b><br/>Show only necessary features and hide implementation details.",
                "<b>8. Inheritance (is-a)</b><br/>A class can extend another class and reuse code.",
                "<b>9. Polymorphism</b><br/>Use a single interface to represent many implementations (overloading/overriding).",
                "<b>10. this & super</b><br/>this refers to current object; super accesses parent members."
            });
        } else {
            return wrapHtml(subject + " — Basic Concepts", new String[] {
                "<b>1.</b> Overview of the subject and its purpose.",
                "<b>2.</b> Key terminology and definitions.",
                "<b>3.</b> Fundamental components or layers.",
                "<b>4.</b> Core operations or functions.",
                "<b>5.</b> Important simple example.",
                "<b>6.</b> Common use-cases.",
                "<b>7.</b> Typical tools/technologies used.",
                "<b>8.</b> Basic pitfalls to avoid.",
                "<b>9.</b> How it connects to other subjects.",
                "<b>10.</b> Short practice exercise to try."
            });
        }
    }

    private String getMedium(String subject) {
        if ("OOP in Java".equals(subject)) {
            return wrapHtml("Medium Concepts", new String[] {
                "<b>1. Method Overloading</b><br/>Same method name with different parameter lists—compile-time polymorphism.",
                "<b>2. Method Overriding</b><br/>Child provides specific implementation for parent method—runtime polymorphism.",
                "<b>3. Abstract Classes</b><br/>Contain abstract methods, cannot be instantiated, used as base classes.",
                "<b>4. Interfaces</b><br/>Contracts that classes implement; Java 8+ supports default and static methods.",
                "<b>5. Static Members</b><br/>Belong to class; shared across all instances.",
                "<b>6. final Keyword</b><br/>Prevent modification (variables), overriding (methods), or extension (classes).",
                "<b>7. Composition vs Aggregation</b><br/>Composition: strong ownership; Aggregation: weaker relationship.",
                "<b>8. Nested & Inner Classes</b><br/>Types defined inside other classes to group related code.",
                "<b>9. Enum Types</b><br/>Define a fixed set of constants with type-safety.",
                "<b>10. Object Methods</b><br/>toString(), equals(), hashCode() and their significance."
            });
        } else {
            return wrapHtml(subject + " — Medium Concepts", new String[] {
                "<b>1.</b> Deeper architectural ideas or layers.",
                "<b>2.</b> Important algorithms or workflows.",
                "<b>3.</b> Design considerations and trade-offs.",
                "<b>4.</b> Key APIs or standards.",
                "<b>5.</b> Typical examples showing intermediate complexity.",
                "<b>6.</b> How to test and validate concepts.",
                "<b>7.</b> Common patterns used in the subject.",
                "<b>8.</b> Performance or scaling considerations.",
                "<b>9.</b> Integration points with other systems.",
                "<b>10.</b> Short practical exercise or mini-project idea."
            });
        }
    }

    private String getDifficult(String subject) {
        if ("OOP in Java".equals(subject)) {
            return wrapHtml("Difficult / Advanced Concepts", new String[] {
                "<b>1. SOLID Principles</b><br/>Single Responsibility, Open/Closed, Liskov Substitution, Interface Segregation, Dependency Inversion.",
                "<b>2. Design Patterns</b><br/>Factory, Singleton, Observer, Strategy — when & how to use them.",
                "<b>3. Dependency Injection</b><br/>Decouple component creation from usage; improves testability.",
                "<b>4. Reflection & Annotations</b><br/>Inspect classes/methods at runtime and use metadata.",
                "<b>5. Generics</b><br/>Type-safe collections & APIs; bounded & wildcard types.",
                "<b>6. Multithreading Basics</b><br/>Threads, synchronization, volatile, and avoiding race conditions.",
                "<b>7. Immutability</b><br/>Design immutable objects to avoid shared-state bugs.",
                "<b>8. Serialization</b><br/>Convert objects to byte streams and back (Serializable).",
                "<b>9. JVM Internals</b><br/>Class loading, JIT compilation, memory model (heap/stack), GC basics.",
                "<b>10. Testing & Tools</b><br/>Unit testing with JUnit, debugging strategies, profiling and memory analysis."
            });
        } else {
            return wrapHtml(subject + " — Advanced Concepts", new String[] {
                "<b>1.</b> Advanced architectures & design principles.",
                "<b>2.</b> Optimization and performance tuning.",
                "<b>3.</b> Advanced algorithms or protocols.",
                "<b>4.</b> Security considerations.",
                "<b>5.</b> Consistency and reliability patterns.",
                "<b>6.</b> Scalability strategies.",
                "<b>7.</b> Advanced tooling and automation.",
                "<b>8.</b> Research topics or trends.",
                "<b>9.</b> Large-scale integration patterns.",
                "<b>10.</b> Capstone project idea."
            });
        }
    }

    private String wrapHtml(String heading, String[] points) {
        StringBuilder sb = new StringBuilder();
        sb.append("<html><body style='font-family: Segoe UI; font-size: 16pt; color: #222;'>");
        sb.append("<h2 style='font-size:20pt;'>").append(heading).append("</h2>");
        sb.append("<ol>");
        for (String p : points) {
            sb.append("<li style='margin-bottom:12px;'>").append(p).append("</li>");
        }
        sb.append("</ol>");
        sb.append("</body></html>");
        return sb.toString();
    }
}

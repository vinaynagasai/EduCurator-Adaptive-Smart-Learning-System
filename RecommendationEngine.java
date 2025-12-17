import javax.swing.*;
import java.awt.*;
import java.util.*;

public class RecommendationEngine extends JPanel {
    public RecommendationEngine() {
        setLayout(new BorderLayout());
        JLabel header = new JLabel("Personalized Recommendations"); header.setFont(Theme.HEADER);
        add(header, BorderLayout.NORTH);

        java.util.List<String> weak = Database.getWeakTopics();
        JPanel center = new JPanel(new BorderLayout());
        center.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        if (weak.isEmpty()) {
            JLabel ok = new JLabel("No weak topics detected yet. Take a quiz to get tailored recommendations.", SwingConstants.CENTER);
            ok.setFont(Theme.BODY);
            center.add(ok, BorderLayout.CENTER);
        } else {
            JPanel list = new JPanel(new GridLayout(weak.size(),1,8,8));
            for (String topic: weak) {
                JPanel card = new JPanel(new BorderLayout());
                card.setBorder(BorderFactory.createLineBorder(Theme.SECONDARY,2,true));
                card.setBackground(Color.WHITE);
                JLabel t = new JLabel(topic); t.setFont(Theme.BODY);
                JTextArea desc = new JTextArea(getRecommendationFor(topic));
                desc.setFont(new Font("Consolas", Font.PLAIN, 16));
                desc.setEditable(false);
                desc.setLineWrap(true); desc.setWrapStyleWord(true);
                card.add(t, BorderLayout.NORTH);
                card.add(new JScrollPane(desc), BorderLayout.CENTER);
                list.add(card);
            }
            center.add(new JScrollPane(list), BorderLayout.CENTER);
        }
        add(center, BorderLayout.CENTER);
    }

    private String getRecommendationFor(String topic){
        switch(topic) {
            case "Encapsulation": return "Review encapsulation: private fields, getters/setters, and why encapsulation matters. Try exercises to make classes immutable.";
            case "Inheritance": return "Review inheritance: extends keyword, super(), method overriding, and Liskov Substitution examples.";
            case "OOP Basics": return "Review the four pillars: Encapsulation, Inheritance, Polymorphism, Abstraction. Do quick quizzes on each.";
            default: return "Review concept: " + topic + ". Read the module's examples and try small programs.";
        }
    }
}

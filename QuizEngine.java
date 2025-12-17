import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.awt.event.*;

public class QuizEngine extends JPanel {
    private JDesktopPane desktop; private JInternalFrame parent;
    private java.util.List<Question> questions;
    private int index = 0;
    private JLabel timerLabel;
    private javax.swing.Timer swingTimer;
    private int remainingSeconds = 300;
    private ButtonGroup group;
    private JPanel optionsPanel;

    public QuizEngine(JDesktopPane d, JInternalFrame p) {
        this.desktop = d; this.parent = p;
        setLayout(new BorderLayout());
        loadSampleQuestions();
        initUI();
    }

    private void loadSampleQuestions() {
        questions = new ArrayList<>();
        questions.add(new Question("What is encapsulation?", new String[]{"A way to hide data","Inheritance type","Overloading technique","None"},0, "Encapsulation"));
        questions.add(new Question("Keyword to inherit in Java?", new String[]{"implements","extends","inherits","super"},1, "Inheritance"));
        questions.add(new Question("Which is NOT a pillar of OOP?", new String[]{"Encapsulation","Abstraction","Compilation","Polymorphism"},2, "OOP Basics"));
    }

    private void initUI() {
        JPanel top = new JPanel(new BorderLayout());
        JLabel title = new JLabel("Quiz — OOP Basics"); title.setFont(Theme.HEADER);
        top.add(title, BorderLayout.WEST);

        timerLabel = new JLabel("Time left: 05:00"); timerLabel.setFont(Theme.BODY);
        top.add(timerLabel, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout());
        center.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JLabel qLabel = new JLabel(); qLabel.setFont(Theme.BODY);
        center.add(qLabel, BorderLayout.NORTH);

        optionsPanel = new JPanel(); optionsPanel.setLayout(new GridLayout(4,1,5,5));
        center.add(optionsPanel, BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton prev = new JButton("Previous"); JButton next = new JButton("Next"); JButton submit = new JButton("Submit");
        prev.addActionListener(e -> { saveAnswer(); if (index>0) index--; refresh(qLabel); });
        next.addActionListener(e -> { saveAnswer(); if (index<questions.size()-1) index++; refresh(qLabel); });
        submit.addActionListener(e -> { saveAnswer(); finish(); });
        bottom.add(prev); bottom.add(next); bottom.add(submit);
        add(bottom, BorderLayout.SOUTH);

        swingTimer = new javax.swing.Timer(1000, e -> {
            remainingSeconds--; updateTimer();
            if (remainingSeconds<=0) { swingTimer.stop(); finish(); }
        });
        swingTimer.start();

        refresh(qLabel);
    }

    private void updateTimer() {
        int m = remainingSeconds/60; int s = remainingSeconds%60;
        timerLabel.setText(String.format("Time left: %02d:%02d", m, s));
        if (remainingSeconds<=30) timerLabel.setForeground(Theme.ACCENT);
    }

    private void refresh(JLabel qLabel) {
        Question q = questions.get(index);
        qLabel.setText((index+1)+". " + q.text);
        optionsPanel.removeAll();
        group = new ButtonGroup();
        for (int i=0;i<q.options.length;i++){
            JRadioButton r = new JRadioButton(q.options[i]);
            r.setFont(Theme.BODY);
            group.add(r);
            optionsPanel.add(r);
            if (q.selected==i) r.setSelected(true);
        }
        revalidate(); repaint();
    }

    private void saveAnswer() {
        if (group==null) return;
        Enumeration<AbstractButton> en = group.getElements();
        int i=0; int selectedIndex=-1;
        while (en.hasMoreElements()){
            AbstractButton b = en.nextElement();
            if (b.isSelected()) selectedIndex = i;
            i++;
        }
        questions.get(index).selected = selectedIndex;
    }

    private void finish() {
        saveAnswer();
        int score=0; int total=questions.size();
        for (Question q: questions) if (q.selected==q.correct) score++;
        JOptionPane.showMessageDialog(this, "Score: "+score+" / "+total);
        for (Question q: questions) {
            if (q.selected != q.correct) {
                Database.recordWeakTopic(q.topic);
            }
        }
        Database.recordAttempt(score, total);
        parent.doDefaultCloseAction();
    }

    static class Question { String text; String[] options; int correct; int selected=-1; String topic; Question(String t,String[]o,int c, String topic){text=t;options=o;correct=c;this.topic=topic;} }
}

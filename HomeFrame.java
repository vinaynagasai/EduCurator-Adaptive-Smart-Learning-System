// File generated: HomeFrame.java
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class HomeFrame extends JFrame {
    private JDesktopPane desktop;
    private JPanel sideBar;
    private Map<String, JButton> navButtons = new LinkedHashMap<>();
    private java.util.List<String> subjects = Arrays.asList(
            "OOP in Java",
            "Computer Networks",
            "Database Management",
            "Operating Systems",
            "Software Engineering",
            "AI/ML Basics",
            "Computer Architecture"
    );

    public HomeFrame(){
        setTitle("EduCurator - Dashboard");
        setSize(1280,820);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        initUI();
        setVisible(true);
    }

    private void initUI(){
        setLayout(new BorderLayout());

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Theme.PRIMARY);
        header.setPreferredSize(new Dimension(0,100));
        JLabel title = new JLabel("EduCurator — Smart Learning");
        title.setFont(new Font("Segoe UI", Font.BOLD, 34));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(18,30,18,18));
        header.add(title, BorderLayout.WEST);

        JLabel subtitle = new JLabel("Choose a subject on the left to open its module");
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        subtitle.setForeground(Color.WHITE);
        subtitle.setBorder(BorderFactory.createEmptyBorder(0,0,0,30));
        header.add(subtitle, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        // Sidebar (Subjects + Navigation)
        sideBar = new JPanel(new BorderLayout());
        sideBar.setPreferredSize(new Dimension(300,0));
        sideBar.setBackground(Theme.CARD);

        // Top: quick user card
        JPanel userCard = new JPanel(new BorderLayout());
        userCard.setBackground(Theme.CARD);
        userCard.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        JLabel userLabel = new JLabel("<html><b>Welcome</b><br/><span style='font-size:10pt'>Learner</span></html>");
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        userCard.add(userLabel, BorderLayout.WEST);
        sideBar.add(userCard, BorderLayout.NORTH);

        // Center: subjects list (tree-style look)
        JPanel subjectsPanel = new JPanel(new GridBagLayout());
        subjectsPanel.setBackground(Theme.CARD);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,12,8,12);
        gbc.gridx = 0; gbc.fill = GridBagConstraints.HORIZONTAL; gbc.weightx = 1;

        JLabel subHeader = new JLabel("Subjects");
        subHeader.setFont(new Font("Segoe UI", Font.BOLD, 20));
        subHeader.setBorder(BorderFactory.createEmptyBorder(6,6,6,6));
        gbc.gridy = 0;
        subjectsPanel.add(subHeader, gbc);

        int y = 1;
        for (String subj : subjects) {
            JButton b = new JButton(subj);
            b.setFont(new Font("Segoe UI", Font.PLAIN, 18));
            b.setBackground(Color.WHITE);
            b.setFocusPainted(false);
            b.setHorizontalAlignment(SwingConstants.LEFT);
            b.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Theme.SECONDARY, 1, true),
                    BorderFactory.createEmptyBorder(8,12,8,12)));
            gbc.gridy = y++;
            subjectsPanel.add(b, gbc);
            navButtons.put(subj, b);
        }

        JScrollPane scroll = new JScrollPane(subjectsPanel,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        sideBar.add(scroll, BorderLayout.CENTER);

        // Bottom: quick links (Quiz, Progress, Recommendations, Mentor)
        JPanel quickPanel = new JPanel(new GridLayout(4,1,8,8));
        quickPanel.setBackground(Theme.CARD);
        quickPanel.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        String[] quick = {"Dashboard", "Quiz", "Progress", "Recommendations"};
        for (String q : quick) {
            JButton qb = new JButton(q);
            qb.setFont(new Font("Segoe UI", Font.PLAIN, 18));
            qb.setBackground(Color.WHITE);
            qb.setFocusPainted(false);
            qb.setBorder(BorderFactory.createLineBorder(Theme.SECONDARY, 1,true));
            quickPanel.add(qb);
            navButtons.put(q, qb);
        }
        sideBar.add(quickPanel, BorderLayout.SOUTH);

        add(sideBar, BorderLayout.WEST);

        // Desktop area
        desktop = new JDesktopPane();
        desktop.setBackground(Theme.BG);
        add(desktop, BorderLayout.CENTER);

        // Default: open dashboard center panel as internal frame
        openDashboard();

        // Attach actions
        for (Map.Entry<String, JButton> e : navButtons.entrySet()) {
            String key = e.getKey();
            JButton btn = e.getValue();
            btn.addActionListener(ev -> navigateTo(key));
        }
    }

    private void navigateTo(String key) {
        switch (key) {
            case "Dashboard": openDashboard(); break;
            case "Quiz": openQuiz(); break;
            case "Progress": openProgress(); break;
            case "Recommendations": openRecommendations(); break;
            default:
                openSubjectModule(key);
                break;
        }
    }

    private void bringToFront(JInternalFrame f){
        try{ f.setSelected(true); f.moveToFront(); }catch(Exception ignored){}
    }

    private void openDashboard(){
        for(JInternalFrame f: desktop.getAllFrames()) if(f.getTitle().equals("Dashboard")){ bringToFront(f); return; }
        JInternalFrame f = InternalFrameFactory.create("Dashboard", 940, 680);
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        JLabel h = new JLabel("Welcome to EduCurator"); h.setFont(new Font("Segoe UI", Font.BOLD, 28));
        p.add(h, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(2,3,14,14));
        grid.setBorder(BorderFactory.createEmptyBorder(24,0,0,0));
        grid.setBackground(Theme.BG);

        for (String s : subjects) {
            JButton card = new JButton("<html><b>"+s+"</b><br/><span style='font-size:10pt'>Open subject module</span></html>");
            card.setFont(new Font("Segoe UI", Font.PLAIN, 18));
            card.setBackground(Color.WHITE);
            card.setFocusPainted(false);
            card.setBorder(BorderFactory.createLineBorder(Theme.SECONDARY,2,true));
            card.addActionListener(e -> openSubjectModule(s));
            grid.add(card);
        }

        p.add(grid, BorderLayout.CENTER);
        f.add(p);
        desktop.add(f);
        bringToFront(f);
    }

    private void openSubjectModule(String subjectName) {
        String title = "Subject - " + subjectName;
        for (JInternalFrame fr : desktop.getAllFrames()) if (title.equals(fr.getTitle())) { bringToFront(fr); return; }
        JInternalFrame f = InternalFrameFactory.create(title, 1000, 720);
        SubjectModule module = new SubjectModule(desktop, f, subjectName);
        f.add(module);
        desktop.add(f);
        bringToFront(f);
    }

    private void openQuiz(){
        for (JInternalFrame fr : desktop.getAllFrames()) if ("Quiz".equals(fr.getTitle())){ bringToFront(fr); return; }
        JInternalFrame f = InternalFrameFactory.create("Quiz", 900, 600);
        QuizEngine q = new QuizEngine(desktop, f);
        f.add(q);
        desktop.add(f);
        bringToFront(f);
    }

    private void openProgress(){
        for (JInternalFrame fr : desktop.getAllFrames()) if ("Progress Tracker".equals(fr.getTitle())){ bringToFront(fr); return; }
        JInternalFrame f = InternalFrameFactory.create("Progress Tracker", 900, 500);
        ProgressTracker pt = new ProgressTracker();
        f.add(pt);
        desktop.add(f);
        bringToFront(f);
    }

    private void openRecommendations(){
        for (JInternalFrame fr : desktop.getAllFrames()) if ("Recommendations".equals(fr.getTitle())){ bringToFront(fr); return; }
        JInternalFrame f = InternalFrameFactory.create("Recommendations", 900, 560);
        RecommendationEngine re = new RecommendationEngine();
        f.add(re);
        desktop.add(f);
        bringToFront(f);
    }
}

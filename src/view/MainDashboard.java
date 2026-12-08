
package view;

import dao.CandidateDAO;
import model.Candidate;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainDashboard extends JFrame {

    private final CandidateDAO dao = new CandidateDAO();
    private JPanel mainPanel;

    public MainDashboard() {

        setTitle("Digital Voting System");
        setSize(700, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header
        JLabel title = new JLabel(
                "DIGITAL VOTING SYSTEM",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(new Color(160, 103, 55));

        title.setBorder(
                BorderFactory.createEmptyBorder(20, 10, 20, 10)
        );

        add(title, BorderLayout.NORTH);

        // Candidate panel
        mainPanel = new JPanel(new GridLayout(0, 1, 15, 15));

        mainPanel.setBackground(new Color(160, 103, 55));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 40, 20, 40)
        );

        JScrollPane scrollPane = new JScrollPane(mainPanel);

        scrollPane.setBorder(null);

        add(scrollPane, BorderLayout.CENTER);

        loadCandidates();

        setVisible(true);
    }

    private void loadCandidates() {

        mainPanel.removeAll();

        List<Candidate> candidates = dao.getAllCandidates();

        if (candidates.isEmpty()) {

            JLabel emptyLabel = new JLabel(
                    "No candidates available.",
                    SwingConstants.CENTER
            );

            emptyLabel.setForeground(Color.WHITE);
            emptyLabel.setFont(new Font("Arial", Font.BOLD, 18));

            mainPanel.add(emptyLabel);

        } else {

            for (Candidate c : candidates) {

                JPanel card = new JPanel(new BorderLayout());

                card.setBackground(new Color(121, 93, 70));

                card.setBorder(
                        BorderFactory.createEmptyBorder(15, 20, 15, 20)
                );

                JLabel name = new JLabel(c.getName());

                name.setFont(
                        new Font("Segoe UI", Font.BOLD, 18)
                );

                name.setForeground(Color.WHITE);

                JButton voteBtn = new JButton("Vote");

                voteBtn.setFocusPainted(false);

                voteBtn.setFont(
                        new Font("Segoe UI", Font.BOLD, 14)
                );

                voteBtn.setBackground(new Color(69, 43, 22));
                voteBtn.setForeground(Color.WHITE);

                voteBtn.setPreferredSize(new Dimension(100, 35));

                voteBtn.addActionListener(e -> {

                    new VotingForm(
                            c.getId(),
                            () -> loadCandidates()
                    );

                });

                card.add(name, BorderLayout.WEST);
                card.add(voteBtn, BorderLayout.EAST);

                mainPanel.add(card);
            }
        }

        mainPanel.revalidate();
        mainPanel.repaint();
    }
}

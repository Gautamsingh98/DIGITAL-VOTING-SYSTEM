
package view;

import controller.VotingController;

import javax.swing.*;
import java.awt.*;

public class VotingForm extends JFrame {

    public VotingForm(int candidateId, Runnable onSuccess) {

        setTitle("Voter Authentication");
        setSize(400, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        VotingController controller = new VotingController();

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 15));

        panel.setBackground(new Color(30, 30, 45));

        panel.setBorder(
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();

        JButton submit = new JButton("Submit");

        JLabel idLabel = new JLabel("Voter ID");
        JLabel nameLabel = new JLabel("Voter Name");

        idLabel.setForeground(Color.WHITE);
        nameLabel.setForeground(Color.WHITE);

        idLabel.setFont(new Font("Arial", Font.BOLD, 14));
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));

        submit.setBackground(new Color(160, 103, 55));
        submit.setForeground(Color.WHITE);
        submit.setFocusPainted(false);

        submit.addActionListener(e -> {

            boolean success = controller.submitVote(
                    idField.getText(),
                    nameField.getText(),
                    candidateId
            );

            if (success) {

                dispose();

                onSuccess.run();
            }
        });

        panel.add(idLabel);
        panel.add(idField);

        panel.add(nameLabel);
        panel.add(nameField);

        panel.add(new JLabel(""));
        panel.add(submit);

        add(panel, BorderLayout.CENTER);

        setVisible(true);
    }
}

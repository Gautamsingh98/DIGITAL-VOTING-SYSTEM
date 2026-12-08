
package controller;

import dao.VoterDAO;
import javax.swing.JOptionPane;

public class VotingController {

    private final VoterDAO voterDAO = new VoterDAO();

    public boolean submitVote(String voterId, String voterName, int candidateId) {

        if (voterId.isBlank() || voterName.isBlank()) {

            JOptionPane.showMessageDialog(
                    null,
                    "Fields cannot be empty!"
            );

            return false;
        }

        String result = voterDAO.castVote(
                voterId.trim(),
                voterName.trim(),
                candidateId
        );

        switch (result) {

            case "SUCCESS":

                JOptionPane.showMessageDialog(
                        null,
                        "Vote Submitted Successfully!"
                );

                return true;

            case "NOT_FOUND":

                JOptionPane.showMessageDialog(
                        null,
                        "Voter Not Found!"
                );

                break;

            case "ALREADY_VOTED":

                JOptionPane.showMessageDialog(
                        null,
                        "You have already voted!"
                );

                break;

            case "CANDIDATE_NOT_FOUND":

                JOptionPane.showMessageDialog(
                        null,
                        "Selected candidate does not exist!"
                );

                break;

            default:

                JOptionPane.showMessageDialog(
                        null,
                        "Voting failed. Please check database connection."
                );
        }

        return false;
    }
}

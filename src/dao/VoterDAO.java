
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class VoterDAO {

    public String castVote(String voterId, String voterName, int candidateId) {

        String voterQuery =
                "SELECT has_voted FROM voter_list " +
                "WHERE voter_id=? AND voter_name=? FOR UPDATE";

        String candidateQuery =
                "SELECT candidate_id FROM candidate_list WHERE candidate_id=?";

        String updateVoter =
                "UPDATE voter_list SET has_voted=TRUE " +
                "WHERE voter_id=? AND has_voted=FALSE";

        String updateCandidate =
                "UPDATE candidate_list SET total_votes=total_votes+1 " +
                "WHERE candidate_id=?";

        try (Connection con = DatabaseConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                // Verify voter
                try (PreparedStatement ps = con.prepareStatement(voterQuery)) {

                    ps.setString(1, voterId);
                    ps.setString(2, voterName);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            con.rollback();
                            return "NOT_FOUND";
                        }

                        if (rs.getBoolean("has_voted")) {
                            con.rollback();
                            return "ALREADY_VOTED";
                        }
                    }
                }

                // Verify candidate
                try (PreparedStatement ps = con.prepareStatement(candidateQuery)) {

                    ps.setInt(1, candidateId);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (!rs.next()) {
                            con.rollback();
                            return "CANDIDATE_NOT_FOUND";
                        }
                    }
                }

                // Update voter status
                try (PreparedStatement ps = con.prepareStatement(updateVoter)) {

                    ps.setString(1, voterId);

                    if (ps.executeUpdate() != 1) {
                        con.rollback();
                        return "ALREADY_VOTED";
                    }
                }

                // Increase candidate votes
                try (PreparedStatement ps = con.prepareStatement(updateCandidate)) {

                    ps.setInt(1, candidateId);

                    if (ps.executeUpdate() != 1) {
                        con.rollback();
                        return "FAILED";
                    }
                }

                con.commit();

                return "SUCCESS";

            } catch (SQLException e) {

                con.rollback();
                throw e;

            } finally {

                con.setAutoCommit(true);
            }

        } catch (SQLException e) {

            e.printStackTrace();
            return "ERROR";
        }
    }
}


package dao;

import model.Candidate;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CandidateDAO {

    public List<Candidate> getAllCandidates() {

        List<Candidate> list = new ArrayList<>();

        String sql = "SELECT * FROM candidate_list";

        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                list.add(new Candidate(
                        rs.getInt("candidate_id"),
                        rs.getString("candidate_name"),
                        rs.getInt("total_votes")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}

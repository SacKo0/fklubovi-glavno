package dao;

import db.DatabaseConnection;
import model.Stadion;
import java.sql.*;

public class StadionDAO {

    public Stadion getStadionByID(int stadionID) {
        String sql = "SELECT * FROM Stadion WHERE StadionID = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, stadionID);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Stadion(
                    rs.getInt("StadionID"),
                    rs.getString("Naziv"),
                    rs.getString("Adresa"),
                    rs.getInt("Kapacitet"),
                    rs.getInt("BrojUlaza"),
                    rs.getInt("GradID")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
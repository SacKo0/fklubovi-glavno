package dao;

import db.DatabaseConnection;
import model.Klub;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KlubDAO {

    public List<Klub> getKluboviByGrad(int gradID) {
        List<Klub> klubovi = new ArrayList<>();
        String sql = "SELECT * FROM Klub WHERE GradID = ? ORDER BY NazivKluba";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, gradID);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                klubovi.add(new Klub(
                    rs.getInt("KlubID"),
                    rs.getString("NazivKluba"),
                    rs.getInt("StadionID"),
                    rs.getString("Email"),
                    rs.getString("Sajt"),
                    rs.getString("ZiroRacun"),
                    rs.getString("Amblem"),
                    rs.getInt("GradID")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return klubovi;
    }

    public Klub getKlubByID(int klubID) {
        String sql = "SELECT * FROM Klub WHERE KlubID = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, klubID);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Klub(
                    rs.getInt("KlubID"),
                    rs.getString("NazivKluba"),
                    rs.getInt("StadionID"),
                    rs.getString("Email"),
                    rs.getString("Sajt"),
                    rs.getString("ZiroRacun"),
                    rs.getString("Amblem"),
                    rs.getInt("GradID")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
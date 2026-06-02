package dao;

import db.DatabaseConnection;
import model.Grad;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GradDAO {

    public List<Grad> getGradoviByDrzava(int drzavaID) {
        List<Grad> gradovi = new ArrayList<>();
        String sql = "SELECT * FROM Grad WHERE DrzavaID = ? ORDER BY Grad";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, drzavaID);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                gradovi.add(new Grad(rs.getInt("GradID"), rs.getString("Grad"), rs.getInt("DrzavaID")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return gradovi;
    }

    public Grad getGradByID(int gradID) {
        String sql = "SELECT * FROM Grad WHERE GradID = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, gradID);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Grad(rs.getInt("GradID"), rs.getString("Grad"), rs.getInt("DrzavaID"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
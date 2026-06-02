package dao;

import db.DatabaseConnection;
import model.Drzava;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DrzavaDAO {

    public List<Drzava> getAllDrzave() {
        List<Drzava> drzave = new ArrayList<>();
        String sql = "SELECT * FROM Drzava ORDER BY Naziv";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                drzave.add(new Drzava(rs.getInt("DrzavaID"), rs.getString("Naziv")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return drzave;
    }
}
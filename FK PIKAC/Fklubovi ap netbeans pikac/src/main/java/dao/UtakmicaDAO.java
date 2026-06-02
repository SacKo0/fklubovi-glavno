package dao;

import db.DatabaseConnection;
import model.Utakmica;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UtakmicaDAO {

    public List<Utakmica> getUtakmiceByDatum(Date datum) {
        List<Utakmica> utakmice = new ArrayList<>();
        String sql = "SELECT u.UtakmicaID, u.DatumIgranja, u.VremeIgranja, " +
                     "st.Naziv as NazivStadiona, " +
                     "k1.NazivKluba as Domacin, u.GolovaDomacin, " +
                     "u.GolovaGost, k2.NazivKluba as Gost " +
                     "FROM Utakmica u " +
                     "JOIN Klub k1 ON u.DomacinID = k1.KlubID " +
                     "JOIN Klub k2 ON u.GostID = k2.KlubID " +
                     "JOIN Stadion st ON k1.StadionID = st.StadionID " +
                     "WHERE u.DatumIgranja = ? " +
                     "ORDER BY u.VremeIgranja";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDate(1, datum);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                utakmice.add(new Utakmica(
                    rs.getInt("UtakmicaID"),
                    rs.getDate("DatumIgranja"),
                    rs.getTime("VremeIgranja"),
                    rs.getString("NazivStadiona"),
                    rs.getString("Domacin"),
                    rs.getInt("GolovaDomacin"),
                    rs.getInt("GolovaGost"),
                    rs.getString("Gost")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return utakmice;
    }
}
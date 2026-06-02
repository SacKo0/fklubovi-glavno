package model;

import java.sql.Date;
import java.sql.Time;

public class Utakmica {
    private int utakmicaID;
    private Date datumIgranja;
    private Time vremeIgranja;
    private String nazivStadiona;
    private String domacaEkipa;
    private int golovaDomacin;
    private int golovaGost;
    private String gostujucaEkipa;

    public Utakmica(int utakmicaID, Date datumIgranja, Time vremeIgranja,
                    String nazivStadiona, String domacaEkipa, int golovaDomacin,
                    int golovaGost, String gostujucaEkipa) {
        this.utakmicaID = utakmicaID;
        this.datumIgranja = datumIgranja;
        this.vremeIgranja = vremeIgranja;
        this.nazivStadiona = nazivStadiona;
        this.domacaEkipa = domacaEkipa;
        this.golovaDomacin = golovaDomacin;
        this.golovaGost = golovaGost;
        this.gostujucaEkipa = gostujucaEkipa;
    }

    public int getUtakmicaID() { return utakmicaID; }
    public Date getDatumIgranja() { return datumIgranja; }
    public Time getVremeIgranja() { return vremeIgranja; }
    public String getNazivStadiona() { return nazivStadiona; }
    public String getDomacaEkipa() { return domacaEkipa; }
    public int getGolovaDomacin() { return golovaDomacin; }
    public int getGolovaGost() { return golovaGost; }
    public String getGostujucaEkipa() { return gostujucaEkipa; }
}
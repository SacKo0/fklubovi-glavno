package model;

public class Klub {
    private int klubID;
    private String nazivKluba;
    private int stadionID;
    private String email;
    private String sajt;
    private String ziroRacun;
    private String amblem;
    private int gradID;

    public Klub(int klubID, String nazivKluba, int stadionID, String email, 
                String sajt, String ziroRacun, String amblem, int gradID) {
        this.klubID = klubID;
        this.nazivKluba = nazivKluba;
        this.stadionID = stadionID;
        this.email = email;
        this.sajt = sajt;
        this.ziroRacun = ziroRacun;
        this.amblem = amblem;
        this.gradID = gradID;
    }

    public int getKlubID() { return klubID; }
    public String getNazivKluba() { return nazivKluba; }
    public int getStadionID() { return stadionID; }
    public String getEmail() { return email; }
    public String getSajt() { return sajt; }
    public String getZiroRacun() { return ziroRacun; }
    public String getAmblem() { return amblem; }
    public int getGradID() { return gradID; }

    @Override
    public String toString() { return nazivKluba; }
}
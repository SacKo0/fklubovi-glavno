package model;

public class Stadion {
    private int stadionID;
    private String naziv;
    private String adresa;
    private int kapacitet;
    private int brojUlaza;
    private int gradID;

    public Stadion(int stadionID, String naziv, String adresa, int kapacitet, 
                   int brojUlaza, int gradID) {
        this.stadionID = stadionID;
        this.naziv = naziv;
        this.adresa = adresa;
        this.kapacitet = kapacitet;
        this.brojUlaza = brojUlaza;
        this.gradID = gradID;
    }

    public int getStadionID() { return stadionID; }
    public String getNaziv() { return naziv; }
    public String getAdresa() { return adresa; }
    public int getKapacitet() { return kapacitet; }
    public int getBrojUlaza() { return brojUlaza; }
    public int getGradID() { return gradID; }
}
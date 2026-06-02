package model;

public class Drzava {
    private int drzavaID;
    private String naziv;

    public Drzava(int drzavaID, String naziv) {
        this.drzavaID = drzavaID;
        this.naziv = naziv;
    }

    public int getDrzavaID() { return drzavaID; }
    public void setDrzavaID(int drzavaID) { this.drzavaID = drzavaID; }
    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }

    @Override
    public String toString() { return naziv; }
}
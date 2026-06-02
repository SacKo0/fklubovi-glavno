package model;

public class Grad {
    private int gradID;
    private String grad;
    private int drzavaID;

    public Grad(int gradID, String grad, int drzavaID) {
        this.gradID = gradID;
        this.grad = grad;
        this.drzavaID = drzavaID;
    }

    public int getGradID() { return gradID; }
    public String getGrad() { return grad; }
    public int getDrzavaID() { return drzavaID; }

    @Override
    public String toString() { return grad; }
}
package org.example;

public class Carte {
    private int id;
    private String titlu;
    private String autor;
    private double pret;

    public Carte(int id, String titlu, String autor, double pret) {
        this.id = id;
        this.titlu = titlu;
        this.autor = autor;
        this.pret = pret;
    }

    public int getId() {
        return id;
    }

    public double getPret() {
        return pret;
    }

    public String getAutor() {
        return autor;
    }

    public String getTitlu() {
        return titlu;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setTitlu(String titlu) {
        this.titlu = titlu;
    }
}

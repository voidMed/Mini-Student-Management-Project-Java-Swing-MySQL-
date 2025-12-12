package com.example;

public class Etudiant {
    private int id;
    private String nom;
    private String prenom;
    private double note1;
    private double note2;
    private double note3;
    private double note4;
    private double moyenne;

    public Etudiant(String nom, String prenom, double note1, double note2, double note3, double note4) {
        this.nom = nom;
        this.prenom = prenom;
        this.note1 = note1;
        this.note2 = note2;
        this.note3 = note3;
        this.note4 = note4;
        calculerMoyenne();
    }

    public void calculerMoyenne() {
        this.moyenne = (note1 + note2 + note3 + note4) / 4;
    }

    // Getters et setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public double getNote1() { return note1; }
    public void setNote1(double note1) { this.note1 = note1; calculerMoyenne(); }
    public double getNote2() { return note2; }
    public void setNote2(double note2) { this.note2 = note2; calculerMoyenne(); }
    public double getNote3() { return note3; }
    public void setNote3(double note3) { this.note3 = note3; calculerMoyenne(); }
    public double getNote4() { return note4; }
    public void setNote4(double note4) { this.note4 = note4; calculerMoyenne(); }
    public double getMoyenne() { return moyenne; }
}

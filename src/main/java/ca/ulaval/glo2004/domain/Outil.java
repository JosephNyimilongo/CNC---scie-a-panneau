package ca.ulaval.glo2004.domain;

public class Outil {
    private String nom;
    private float diametre;
    private float profondeur;

    // Constructor
    public Outil(String nom, float diametre, float profondeur) {
        this.nom = nom;
        this.diametre = diametre;
        this.profondeur = profondeur;
    }

    // Getters and Setters
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public float getDiametre() {
        return diametre;
    }

    public void setDiametre(float diametre) {
        this.diametre = diametre;
    }

    public float getProfondeur() {
        return profondeur;
    }

    public void setProfondeur(float profondeur) {
        this.profondeur = profondeur;
    }

    // Additional utility method example
    public void afficherDetails() {
        System.out.println("Outil: " + nom + ", Diametre: " + diametre + " mm, Profondeur: " + profondeur + " mm");
    }
}

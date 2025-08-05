package ca.ulaval.glo2004.DTO;

public class OutilDTO {
    private String nom;
    private float diametre;
    private float profondeur;

    // Constructor
    public OutilDTO(String nom, float diametre, float profondeur) {
        this.nom = nom;
        this.diametre = diametre;
        this.profondeur = profondeur;
    }

    // Getters only, as DTOs are typically immutable
    public String getNom() {
        return nom;
    }

    public float getDiametre() {
        return diametre;
    }

    public float getProfondeur() {
        return profondeur;
    }
}

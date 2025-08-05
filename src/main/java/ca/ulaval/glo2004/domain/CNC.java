package ca.ulaval.glo2004.domain;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CNC {

    // Attributs de la CNC
    private Panneau panneau;
    private List<Float> dimensionMax;
    private List<Outil> outils;
    private List<ZoneInterdite> zonesInterdites;
    private List<Coupe> coupes;
    private int dernierOutil;

    // Constructeurs (Un constructeur complet et un constructeur vide)
    public CNC(List<Float> dimensionMax, List<Outil> outils, List<ZoneInterdite> zonesInterdites) {
        this.dimensionMax = new ArrayList<>(dimensionMax);
        this.outils = outils;
        this.zonesInterdites = zonesInterdites;
        this.coupes = new ArrayList<>();
        this.dernierOutil = -1;
    }
    public CNC() {
        this(Arrays.asList(3048.0f, 1524.0f), new ArrayList<>(), new ArrayList<>()); // La table de découpe du lab-Usine fait 10 pieds de long par 5 pieds de large
    }

    // Méthodes de la CNC
/*
    public void ajouterOutil(float diametre, String name, float profondeur) {
        Outil nouvelOutil = new Coupe(diametre,name,profondeur);
        outils.add(nouvelOutil);
    }
    public void modifierOutil(OutilDTO p_outil) {

    }

    public void supprimerOutil(int oid) {

    }

    public void ajouterPanneau(List<Float> dimensions) {
        panneau = new Panneau(dimensions);
    }

    public void ajouterZoneInterdite(Polygon forme, Point coordonnee) {
        ZoneInterdite nouvelleZone = new ZoneInterdite(forme,coordonnee);
        zonesInterdites.add(nouvelleZone);
    }

    public void supprimerZoneInterdite(Point coordinate) {

    }

    public void ajouterCoupe(ParametresCoupe para_coupe) {
        Coupe nouvelleCoupe = new Coupe(para_coupe);
        coupes.add(nouvelleCoupe);
    }

    public void supprimerCoupe(int cid) {

        }
    }

    public void modifierCoupe(CoupeDTO coupe) {

    }

    public void modifierOrdreCoupe(int cid1, int cid2) {

    }

    public int identifyElement(Point point) {

    }*/
}

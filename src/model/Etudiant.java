package model;

import java.util.ArrayList;

public class Etudiant {
    public String nom;
    public float moyenne;
    public String avis;
    private ArrayList<Notation> notations;

    public String getNom() {
        return nom;
    }

    public float getMoyenne() {
        return moyenne;
    }

    public String getAvis() {
        return avis;
    }

    public ArrayList<Notation> getNotations() {
        return notations;
    }

    public Etudiant(String nom) {
        this.nom = nom;
        this.moyenne = 0;
        this.notations = new ArrayList<Notation>();


    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setMoyenne(float moyenne) {
        this.moyenne = moyenne;
    }

    public void setAvis(String avis) {
        this.avis = avis;
    }


    public float calculerMoyenne() {
        var sumCoef=0;
        var sumCoefxNote=0;
        for (Notation n : notations) {
            sumCoef+= n.getCoef(); //somme des coeff
            sumCoefxNote +=n.getCoef() * n.getNote();
        }
        this.moyenne = sumCoef/sumCoefxNote;
        return 0;
    }

    public void genererAvis(){
        this.avis = moyenne >= 10? "Passe en classe supérieure" : "Autorisé à redoubler";
    }

    public void ajouterNotation(Notation n) {
        notations.add(n);
    }
}


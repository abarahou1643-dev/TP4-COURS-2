package com.example.model.tableperclass;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "electroniques")
public class Electronique extends Produit {

    private String marque;
    private String modele;
    private Integer garantieMois;
    private String caracteristiques;

    public Electronique() {}

    public Electronique(String nom, Double prix, String description, String marque,
                        String modele, Integer garantieMois, String caracteristiques) {
        super(nom, prix, description);
        this.marque = marque;
        this.modele = modele;
        this.garantieMois = garantieMois;
        this.caracteristiques = caracteristiques;
    }

    public String getMarque() { return marque; }
    public void setMarque(String marque) { this.marque = marque; }
    public String getModele() { return modele; }
    public void setModele(String modele) { this.modele = modele; }
    public Integer getGarantieMois() { return garantieMois; }
    public void setGarantieMois(Integer garantieMois) { this.garantieMois = garantieMois; }
    public String getCaracteristiques() { return caracteristiques; }
    public void setCaracteristiques(String caracteristiques) { this.caracteristiques = caracteristiques; }

    @Override
    public String toString() {
        return "Electronique{id=" + getId() + ", nom='" + getNom() + "', prix=" + getPrix() +
                ", description='" + getDescription() + "', dateCreation=" + getDateCreation() +
                ", marque='" + marque + "', modele='" + modele + "', garantieMois=" + garantieMois +
                ", caracteristiques='" + caracteristiques + "'}";
    }
}
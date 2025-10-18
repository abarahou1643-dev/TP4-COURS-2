package com.example.model.singletable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import java.time.LocalDate;

@Entity
@DiscriminatorValue("VOITURE")
public class Voiture extends Vehicule {

    private Integer nombrePortes;
    private Boolean climatisation;
    private String typeCarburant;

    public Voiture() {}

    public Voiture(String marque, String modele, LocalDate anneeFabrication, Double prix,
                   Integer nombrePortes, Boolean climatisation, String typeCarburant) {
        super(marque, modele, anneeFabrication, prix);
        this.nombrePortes = nombrePortes;
        this.climatisation = climatisation;
        this.typeCarburant = typeCarburant;
    }

    public Integer getNombrePortes() { return nombrePortes; }
    public void setNombrePortes(Integer nombrePortes) { this.nombrePortes = nombrePortes; }
    public Boolean getClimatisation() { return climatisation; }
    public void setClimatisation(Boolean climatisation) { this.climatisation = climatisation; }
    public String getTypeCarburant() { return typeCarburant; }
    public void setTypeCarburant(String typeCarburant) { this.typeCarburant = typeCarburant; }

    @Override
    public String toString() {
        return "Voiture{id=" + getId() + ", marque='" + getMarque() + "', modele='" + getModele() +
                "', anneeFabrication=" + getAnneeFabrication() + ", prix=" + getPrix() +
                ", nombrePortes=" + nombrePortes + ", climatisation=" + climatisation +
                ", typeCarburant='" + typeCarburant + "'}";
    }
}
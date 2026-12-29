package com.ilyas.banque_api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;

@Entity

public class Compte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String compteNom;
    private BigDecimal solde;

    public Compte() { }

    public Compte(String compteNom, BigDecimal solde) {
        this.compteNom = compteNom;
        this.solde = solde;
    }

    public Long getId() {
        return id;
    }

    public String getCompteNom() {
        return compteNom;
    }

    public BigDecimal getSolde() {
        return solde;
    }

    public void setCompteNom(String compteNom) {
        this.compteNom = compteNom;
    }

    public void setSolde(BigDecimal solde) {
        this.solde = solde;
    }

}



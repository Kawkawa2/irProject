package com.kawkaw.irproject.bean;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

@Entity
public class Salarie {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long  id;
    private  String cin;
    private  String email;
    private  String nom;
    private  String prenom;
    private BigInteger tele;
    private BigDecimal revenuAnnuel;
    @OneToMany(mappedBy = "salarie", cascade = CascadeType.ALL)
    private List<IrDetails> ir_details;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCin() {
        return cin;
    }

    public void setCin(String cin) {
        this.cin = cin;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public BigInteger getTele() {
        return tele;
    }

    public void setTele(BigInteger tele) {
        this.tele = tele;
    }
    public BigDecimal getRevenuAnnuel() {
        return revenuAnnuel;
    }

    public void setRevenuAnnuel(BigDecimal revenuAnnuel) {
        this.revenuAnnuel = revenuAnnuel;
    }

    public List<IrDetails> getIr_details() {
        return ir_details;
    }

    public void setIr_details(List<IrDetails> ir_details) {
        this.ir_details = ir_details;
    }
}

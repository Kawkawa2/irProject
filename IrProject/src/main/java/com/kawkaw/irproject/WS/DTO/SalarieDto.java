package com.kawkaw.irproject.WS.DTO;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

public class SalarieDto {
    private  Long  id;
    private  String cin;
    private  String email;
    private  String nom;
    private  String prenom;
    private BigInteger tele;
    private BigDecimal revenuAnnuel;
    private List<IrDetailsDto> ir_details;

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

    public List<IrDetailsDto> getIr_details() {
        return ir_details;
    }

    public void setIr_details(List<IrDetailsDto> ir_details) {
        this.ir_details = ir_details;
    }
}

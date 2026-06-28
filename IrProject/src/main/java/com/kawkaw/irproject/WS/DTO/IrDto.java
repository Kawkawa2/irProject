package com.kawkaw.irproject.WS.DTO;

import java.math.BigDecimal;
import java.util.List;

public class IrDto {
    private Long id ;
    private String libelle ;
    private String code ;
    private enum redevable {personne_physique ,personne_morale} ;
    private int annee ;
    private int mois ;
    private BigDecimal totalIr;
    private BigDecimal totalSalaires;
    private List<IrDetailsDto> ir_details;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public int getAnnee() {
        return annee;
    }

    public void setAnnee(int annee) {
        this.annee = annee;
    }

    public int getMois() {
        return mois;
    }

    public void setMois(int mois) {
        this.mois = mois;
    }

    public BigDecimal getTotalIr() {
        return totalIr;
    }

    public void setTotalIr(BigDecimal totalIr) {
        this.totalIr = totalIr;
    }

    public BigDecimal getTotalSalaires() {
        return totalSalaires;
    }

    public void setTotalSalaires(BigDecimal totalSalaires) {
        this.totalSalaires = totalSalaires;
    }

    public List<IrDetailsDto> getIr_details() {
        return ir_details;
    }

    public void setIr_details(List<IrDetailsDto> ir_details) {
        this.ir_details = ir_details;
    }
}

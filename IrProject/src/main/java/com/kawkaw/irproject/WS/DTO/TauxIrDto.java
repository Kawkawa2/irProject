package com.kawkaw.irproject.WS.DTO;

import java.math.BigDecimal;
import java.util.List;
public class TauxIrDto {
    private Long id;
    private BigDecimal limiteInferieure;
    private BigDecimal limiteSuperieure;
    private int annee ; //pour connaitre l'anne du barem utilise
    private int taux;
    private List<IrDetailsDto> ir_details;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getLimiteInferieure() {
        return limiteInferieure;
    }

    public void setLimiteInferieure(BigDecimal limiteInferieure) {
        this.limiteInferieure = limiteInferieure;
    }

    public BigDecimal getLimiteSuperieure() {
        return limiteSuperieure;
    }

    public void setLimiteSuperieure(BigDecimal limiteSuperieure) {
        this.limiteSuperieure = limiteSuperieure;
    }

    public int getTaux() {
        return taux;
    }

    public void setTaux(int taux) {
        this.taux = taux;
    }

    public List<IrDetailsDto> getIr_details() {
        return ir_details;
    }

    public void setIr_details(List<IrDetailsDto> ir_details) {
        this.ir_details = ir_details;
    }

    public int getAnnee() {
        return annee;
    }

    public void setAnnee(int annee) {
        this.annee = annee;
    }
}

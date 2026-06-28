package com.kawkaw.irproject.WS.DTO;
import java.math.BigDecimal;

public class IrDetailsDto {
    private int id;
    private BigDecimal salaireBase;// Salaire de base à cette période
    private BigDecimal heuresSupplementaires; // Montant des heures supplémentaires pour cette période
    private BigDecimal primes; // Montant des primes pour cette période
    private BigDecimal Indemnites ; // Montant des Indemnités comme transport...
    private BigDecimal salaireBrut; // Montant total du revenu (salaire base + primes + heures supp)
    private BigDecimal montantImpose; // Montant de l'impôt calculé pour cette période
    private BigDecimal salaireNet;  // Salaire net après impôt pour cette période

    //les relations entre les entites:
    private SalarieDto salarieDto;// Le salarié lié à ce détail
    private IrDto irDto;; // Calcul IR global auquel appartient ce détail
    private TauxIrDto tauxIrDto; // Taux appliqué pour ce revenu

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public BigDecimal getSalaireBase() {
        return salaireBase;
    }

    public void setSalaireBase(BigDecimal salaireBase) {
        this.salaireBase = salaireBase;
    }

    public BigDecimal getHeuresSupplementaires() {
        return heuresSupplementaires;
    }

    public void setHeuresSupplementaires(BigDecimal heuresSupplementaires) {
        this.heuresSupplementaires = heuresSupplementaires;
    }

    public BigDecimal getPrimes() {
        return primes;
    }

    public void setPrimes(BigDecimal primes) {
        this.primes = primes;
    }

    public BigDecimal getSalaireBrut() {
        return salaireBrut;
    }

    public void setSalaireBrut(BigDecimal salaireBrut) {
        this.salaireBrut = salaireBrut;
    }

    public BigDecimal getMontantImpose() {
        return montantImpose;
    }

    public void setMontantImpose(BigDecimal montantImpose) {
        this.montantImpose = montantImpose;
    }

    public BigDecimal getSalaireNet() {
        return salaireNet;
    }

    public void setSalaireNet(BigDecimal salaireNet) {
        this.salaireNet = salaireNet;
    }

    public SalarieDto getSalarie() {
        return salarieDto;
    }

    public void setSalarie(SalarieDto salarieDto) {
        this.salarieDto = salarieDto;
    }

    public IrDto getIr() {
        return irDto;
    }

    public void setIr(IrDto irDto) {
        this.irDto = irDto;
    }

    public TauxIrDto getTauxIr() {
        return tauxIrDto;
    }

    public void setTauxIr(TauxIrDto tauxIrDto) {
        this.tauxIrDto = tauxIrDto;
    }


    public BigDecimal getIndemnites() {
        return Indemnites;
    }

    public void setIndemnites(BigDecimal indemnites) {
        Indemnites = indemnites;
    }
}

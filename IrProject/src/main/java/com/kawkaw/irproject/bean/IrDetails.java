package com.kawkaw.irproject.bean;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class IrDetails {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private BigDecimal salaireBase;// Salaire de base à cette période
    private BigDecimal heuresSupplementaires; // Montant des heures supplémentaires pour cette période
    private BigDecimal primes; // Montant des primes pour cette période
    private BigDecimal indemnites; // Montant des Indemnités comme transport...
    private BigDecimal salaireBrut; // Montant total du revenu (salaire base + primes + heures supp)
    private BigDecimal montantImpose; // Montant de l'impôt calculé pour cette période
    private BigDecimal salaireNet;  // Salaire net après impôt pour cette période

    //les relations entre les entites:
    @ManyToOne
    @JoinColumn(name = "salarie_id",nullable = false)
    private Salarie salarie;// Le salarié lié à ce détail

    @ManyToOne
    @JoinColumn(name = "ir_id", nullable = false)
    private Ir ir;; // Calcul IR global auquel appartient ce détail

    @ManyToOne
    @JoinColumn(name = "taux_ir_id", nullable = false)
    private TauxIr tauxIr; // Taux appliqué pour ce revenu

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

    public Salarie getSalarie() {
        return salarie;
    }

    public void setSalarie(Salarie salarie) {
        this.salarie = salarie;
    }

    public Ir getIr() {
        return ir;
    }

    public void setIr(Ir ir) {
        this.ir = ir;
    }

    public TauxIr getTauxIr() {
        return tauxIr;
    }

    public void setTauxIr(TauxIr tauxIr) {
        this.tauxIr = tauxIr;
    }


    public BigDecimal getIndemnites() {
        return indemnites;
    }

    public void setIndemnites(BigDecimal indemnites) {
        this.indemnites = indemnites;
    }
}

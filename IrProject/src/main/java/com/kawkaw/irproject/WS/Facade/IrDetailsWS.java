package com.kawkaw.irproject.WS.Facade;

import com.kawkaw.irproject.bean.IrDetails;
import com.kawkaw.irproject.service.IrDetailsService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
@RestController
@RequestMapping("/api/irdetails")
public class IrDetailsWS {

    @Autowired
    private IrDetailsService irDetailsService;

    // Find by Salarie ID
    @GetMapping("/salarie/{id}")
    public List<IrDetails> findBySalarie_id(@PathVariable long id) {
        return irDetailsService.findBySalarie_id(id);
    }

    // Find by Salaire Brut Greater Than
    @GetMapping("/salaireBrut/greaterThan/{salaire_brut}")
    public List<IrDetails> findBySalaire_brutGreaterThan(@PathVariable BigDecimal salaire_brut) {
        return irDetailsService.findBySalaire_brutGreaterThan(salaire_brut);
    }

    // Find by IR ID
    @GetMapping("/ir/{id}")
    public List<IrDetails> findByIr_id(@PathVariable long id) {
        return irDetailsService.findByIr_id(id);
    }

    // Find by Taux IR ID
    @GetMapping("/tauxIr/{id}")
    public List<IrDetails> findByTaux_ir_id(@PathVariable long id) {
        return irDetailsService.findByTaux_ir_id(id);
    }

    // Find by Salaire Base Less Than
    @GetMapping("/salaireBase/lessThan/{salaire_base}")
    public List<IrDetails> findBySalaire_baseLessThan(@PathVariable BigDecimal salaire_base) {
        return irDetailsService.findBySalaire_baseLessThan(salaire_base);
    }

    // Save a new IR Details
    @PostMapping
    @Transactional
    public int save(@RequestBody IrDetails irDetails) {
        return irDetailsService.save(irDetails);
    }

    // Calculate Montant Imposé
    @PostMapping("/calculateMontantImpose")
    public BigDecimal calculateMontantImpose(@RequestBody IrDetails irDetails) {
        return irDetailsService.calculateMontantImpose(irDetails);
    }

    // Find by Heures Supplementaires Greater Than
    @GetMapping("/heuresSupplementaires/greaterThan/{heures_supplementaires}")
    public List<IrDetails> findByHeures_supplementairesGreaterThan(@PathVariable BigDecimal heures_supplementaires) {
        return irDetailsService.findByHeures_supplementairesGreaterThan(heures_supplementaires);
    }

    // Delete by ID
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        irDetailsService.deleteById(id);
    }

    // Find All
    @GetMapping
    public List<IrDetails> findAll() {
        return irDetailsService.findAll();
    }

    // Find by Salaire Base Greater Than
    @GetMapping("/salaireBase/greaterThan/{salaire_base}")
    public List<IrDetails> findBySalaire_baseGreaterThan(@PathVariable BigDecimal salaire_base) {
        return irDetailsService.findBySalaire_baseGreaterThan(salaire_base);
    }

    // Find by Salaire Brut Less Than
    @GetMapping("/salaireBrut/lessThan/{salaire_brut}")
    public List<IrDetails> findBySalaire_brutLessThan(@PathVariable BigDecimal salaire_brut) {
        return irDetailsService.findBySalaire_brutLessThan(salaire_brut);
    }

    // Find by Montant Imposé Less Than
    @GetMapping("/montantImpose/lessThan/{montant_impose}")
    public List<IrDetails> findByMontant_imposeLessThan(@PathVariable BigDecimal montant_impose) {
        return irDetailsService.findByMontant_imposeLessThan(montant_impose);
    }

    // Find by Indemnites Less Than
    @GetMapping("/indemnites/lessThan/{indemnites}")
    public List<IrDetails> findByIndemnitesLessThan(@PathVariable BigDecimal indemnites) {
        return irDetailsService.findByIndemnitesLessThan(indemnites);
    }

    // Calculate Salaire Brut
    @PostMapping("/calculateSalaireBrut")
    public BigDecimal calculateSalaireBrut(@RequestBody IrDetails irDetails) {
        return irDetailsService.calculateSalaireBrut(irDetails);
    }

    // Update Lists
    @PutMapping("/updateLists")
    public void updateLists(@RequestBody IrDetails irDetails) {
        irDetailsService.updateLists(irDetails);
    }

    // Find by Montant Imposé Greater Than
    @GetMapping("/montantImpose/greaterThan/{montant_impose}")
    public List<IrDetails> findByMontant_imposeGreaterThan(@PathVariable BigDecimal montant_impose) {
        return irDetailsService.findByMontant_imposeGreaterThan(montant_impose);
    }

    // Find by Primes Less Than
    @GetMapping("/primes/lessThan/{prime}")
    public List<IrDetails> findByPrimesLessThan(@PathVariable BigDecimal prime) {
        return irDetailsService.findByPrimesLessThan(prime);
    }

    // Delete by IR Code
    @DeleteMapping("/irCode/{irCode}")
    public void deleteByIrCode(@PathVariable String irCode) {
        irDetailsService.deleteByIrCode(irCode);
    }

    // Find by Indemnites Greater Than
    @GetMapping("/indemnites/greaterThan/{indemnites}")
    public List<IrDetails> findByIndemnitesGreaterThan(@PathVariable BigDecimal indemnites) {
        return irDetailsService.findByIndemnitesGreaterThan(indemnites);
    }

    // Find by Heures Supplementaires Less Than
    @GetMapping("/heuresSupplementaires/lessThan/{heures_supplementaires}")
    public List<IrDetails> findByHeures_supplementairesLessThan(@PathVariable BigDecimal heures_supplementaires) {
        return irDetailsService.findByHeures_supplementairesLessThan(heures_supplementaires);
    }

    // Find by Primes Greater Than
    @GetMapping("/primes/greaterThan/{prime}")
    public List<IrDetails> findByPrimesGreaterThan(@PathVariable BigDecimal prime) {
        return irDetailsService.findByPrimesGreaterThan(prime);
    }

    // Find by IR Code
    @GetMapping("/irCode/{irCode}")
    public List<IrDetails> findByIrCode(@PathVariable String irCode) {
        return irDetailsService.findByIrCode(irCode);
    }
}

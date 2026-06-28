package com.kawkaw.irproject.WS.Facade;

import com.kawkaw.irproject.bean.TauxIr;
import com.kawkaw.irproject.service.TauxIrService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
@RestController
@RequestMapping("/api/tauxir")
public class TauxIrWS {

    @Autowired
    private TauxIrService tauxIrService;

    // Find TauxIr by Taux
    @GetMapping("/taux/{taux}")
    public List<TauxIr> findByTaux(@PathVariable int taux) {
        return tauxIrService.findByTaux(taux);
    }

    // Find TauxIr with Limite Inferieure Less Than
    @GetMapping("/limiteInferieureLT/{limite_inferieure}")
    public List<TauxIr> findByLimite_inferieureLessThan(@PathVariable int limite_inferieure) {
        return tauxIrService.findByLimite_inferieureLessThan(limite_inferieure);
    }

    // Find TauxIr by Taux Ordered by Taux Descending
    @GetMapping("/tauxDesc/{taux}")
    public List<TauxIr> findByTauxOrderByTauxDesc(@PathVariable int taux) {
        return tauxIrService.findByTauxOrderByTauxDesc(taux);
    }

    // Find TauxIr with Limite Inferieure Greater Than
    @GetMapping("/limiteInferieureGT/{limite_inferieure}")
    public List<TauxIr> findByLimite_inferieureGreaterThan(@PathVariable int limite_inferieure) {
        return tauxIrService.findByLimite_inferieureGreaterThan(limite_inferieure);
    }

    // Find TauxIr with Limite Superieure Less Than
    @GetMapping("/limiteSuperieureLT/{limite_superieure}")
    public List<TauxIr> findByLimite_superieureLessThan(@PathVariable int limite_superieure) {
        return tauxIrService.findByLimite_superieureLessThan(limite_superieure);
    }

    // Find TauxIr with Limite Superieure Greater Than
    @GetMapping("/limiteSuperieureGT/{limite_superieure}")
    public List<TauxIr> findByLimite_superieureGreaterThan(@PathVariable int limite_superieure) {
        return tauxIrService.findByLimite_superieureGreaterThan(limite_superieure);
    }

    // Find TauxIr by Value and Year
    @GetMapping("/range/{value}/{annee}")
    public List<TauxIr> findByLimite_inferieureLessThanEqualAndLimite_superieureGreaterThanEqualAndAnnee(
            @PathVariable BigDecimal value,
            @PathVariable int annee) {
        return tauxIrService.findByLimite_inferieureLessThanEqualAndLimite_superieureGreaterThanEqualAndAnnee(value, annee);
    }

    // Check if TauxIr Exists by Limite Inferieure and Limite Superieure
    @GetMapping("/exists/{limite_inferieure}/{limite_superieure}")
    public boolean existsByLimite_inferieureAndLimite_superieure(
            @PathVariable BigDecimal limite_inferieure,
            @PathVariable BigDecimal limite_superieure) {
        return tauxIrService.existsByLimite_inferieureAAndLimite_superieure(limite_inferieure, limite_superieure);
    }

    // Find All TauxIr
    @GetMapping
    public List<TauxIr> findAll() {
        return tauxIrService.findAll();
    }

    // Save a New TauxIr
    @PostMapping
    public int save(@RequestBody TauxIr tauxIr) {
        return tauxIrService.save(tauxIr);
    }

    // Delete TauxIr by ID
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        tauxIrService.deleteById(id);
    }

    // Find TauxIr by Year
    @GetMapping("/annee/{annee}")
    public List<TauxIr> findByAnnee(@PathVariable int annee) {
        return tauxIrService.findByAnnee(annee);
    }
}

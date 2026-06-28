package com.kawkaw.irproject.WS.Facade;

import com.kawkaw.irproject.bean.Ir;
import com.kawkaw.irproject.bean.IrDetails;
import com.kawkaw.irproject.service.IrService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
@RestController
@RequestMapping("/api/ir")
public class IrWS {

    @Autowired
    private IrService irService;

    @GetMapping("/all")
    public List<Ir> findAllByOrderByIdDesc() {
        return irService.findAllByOrderByIdDesc();
    }

    @GetMapping("/year/{annee}")
    public List<Ir> findByAnnee(@PathVariable int annee) {
        return irService.findByAnnee(annee);
    }

    @DeleteMapping("/id/{id}")
    @Transactional
    public void deleteById(@PathVariable Long id) {
        irService.deleteById(id);
    }

    @DeleteMapping("/code/{code}")
    @Transactional
    public int deleteByCode(@PathVariable String code) {
        return irService.deleteByCode(code);
    }

    @GetMapping("/month/{mois}")
    public List<Ir> findByMois(@PathVariable int mois) {
        return irService.findByMois(mois);
    }

    @PostMapping("/calculate-total-salaries")
    public BigDecimal calculateTotalSalaries(@RequestBody List<IrDetails> irDetailsList) {
        return irService.calculateTotalSalaries(irDetailsList);
    }

    @GetMapping("/code/{code}")
    public Ir findByCode(@PathVariable String code) {
        return irService.findByCode(code);
    }

    @GetMapping("/label/{libelle}")
    public Ir findByLibelle(@PathVariable String libelle) {
        return irService.findByLibelle(libelle);
    }

    @PostMapping("/calculate-total-ir")
    public BigDecimal calculateTotalIR(@RequestBody List<IrDetails> irDetailsList) {
        return irService.calculateTotalIR(irDetailsList);
    }

    @GetMapping("/redevable/{redevable}")
    public List<Ir> findByRedevable(@PathVariable String redevable) {
        return irService.findByRedevable(redevable);
    }

    @GetMapping("/total-ir/less-than/{totalIr}")
    public List<Ir> findByTotal_irLessThan(@PathVariable int totalIr) {
        return irService.findByTotal_irLessThan(totalIr);
    }

    @GetMapping("/total-ir/greater-than/{totalIr}")
    public List<Ir> findByTotal_irGreaterThan(@PathVariable int totalIr) {
        return irService.findByTotal_irGreaterThan(totalIr);
    }

    @GetMapping("/total-salaries/less-than/{totalSalaires}")
    public List<Ir> findByTotal_salairesLessThan(@PathVariable int totalSalaires) {
        return irService.findByTotal_salairesLessThan(totalSalaires);
    }

    @GetMapping("/total-salaries/greater-than/{totalSalaires}")
    public List<Ir> findByTotal_salairesGreaterThan(@PathVariable int totalSalaires) {
        return irService.findByTotal_salairesGreaterThan(totalSalaires);
    }

    @GetMapping("/all")
    public List<Ir> findAll() {
        return irService.findAll();
    }

    @PostMapping("/save")
    public int save(@RequestBody Ir ir) {
        return irService.save(ir);
    }
}

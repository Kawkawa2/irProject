package com.kawkaw.irproject.WS.Facade;

import com.kawkaw.irproject.bean.Salarie;
import com.kawkaw.irproject.service.SalarieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
@RestController
@RequestMapping("/api/salarie")
public class SalarieWS {

    @Autowired
    private SalarieService salarieService;

    // Find Salarie by CIN
    @GetMapping("/cin/{cin}")
    public Salarie findByCin(@PathVariable String cin) {
        return salarieService.findByCin(cin);
    }

    // Find Salarie by Email
    @GetMapping("/email/{email}")
    public Salarie findByEmail(@PathVariable String email) {
        return salarieService.findByEmail(email);
    }

    // Find Salarie by Nom
    @GetMapping("/nom/{nom}")
    public List<Salarie> findByNom(@PathVariable String nom) {
        return salarieService.findByNom(nom);
    }

    // Find Salarie by Prenom
    @GetMapping("/prenom/{prenom}")
    public List<Salarie> findByPrenom(@PathVariable String prenom) {
        return salarieService.findByPrenom(prenom);
    }

    // Find Salarie by Telephone
    @GetMapping("/tele/{tele}")
    public Salarie findByTele(@PathVariable String tele) {
        return salarieService.findByTele(tele);
    }

    // Find Salarie with Revenu Annuel Less Than
    @GetMapping("/revenuAnnuelLT/{revenu_annuel}")
    public List<Salarie> findByRevenu_annuelLessThan(@PathVariable BigDecimal revenu_annuel) {
        return salarieService.findByRevenu_annuelLessThan(revenu_annuel);
    }

    // Find Salarie with Revenu Annuel Greater Than
    @GetMapping("/revenuAnnuelGT/{revenu_annuel}")
    public List<Salarie> findByRevenu_annuelGreaterThan(@PathVariable BigDecimal revenu_annuel) {
        return salarieService.findByRevenu_annuelGreaterThan(revenu_annuel);
    }

    // Find All Salaries
    @GetMapping
    public List<Salarie> findAll() {
        return salarieService.findAll();
    }

    // Save a new Salarie
    @PostMapping
    public int save(@RequestBody Salarie s) {
        return salarieService.save(s);
    }

    // Calculate Revenu Annuel for a specific Salarie and Year
    @GetMapping("/revenuAnnuel/{idSalarie}/{annee}")
    public BigDecimal calculateRevenuAnnuel(@PathVariable Long idSalarie, @PathVariable int annee) {
        return salarieService.calculateRevenuAnnuel(idSalarie, annee);
    }

    // Delete Salarie by ID
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        salarieService.deleteById(id);
    }
}

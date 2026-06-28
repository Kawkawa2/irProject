package com.kawkaw.irproject.dao;

import com.kawkaw.irproject.bean.Salarie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface SalarieDao extends JpaRepository<Salarie, Long> {
    Salarie findByCin(String cin);
    Salarie findByEmail(String email);
    List<Salarie> findByNom(String nom);
    List<Salarie> findByPrenom(String prenom);
    Salarie findByTele(String tele);
    List<Salarie> findByRevenuAnnuelLessThan(BigDecimal revenu_annuel);
    List<Salarie> findByRevenuAnnuelGreaterThan(BigDecimal revenu_annuel);
}

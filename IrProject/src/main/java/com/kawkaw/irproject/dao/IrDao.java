package com.kawkaw.irproject.dao;

import com.kawkaw.irproject.bean.Ir;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IrDao  extends JpaRepository<Ir, Long> {
    List<Ir> findAllByOrderByIdDesc();
    List<Ir> findByAnnee(int annee);
    List<Ir> findByMois(int mois);
    Ir findByCode(String code);
    Ir findByLibelle(String libelle);
    List<Ir> findByRedevable(String redevable);
    List<Ir> findByTotal_irLessThan(int totalIr);
    List<Ir> findByTotalIrGreaterThan(int totalIr);
    List<Ir> findByTotalSalairesLessThan(int totalSalaires);
    List<Ir> findByTotalSalairesGreaterThan(int totalSalaires);
    void deleteByCode(String code);
}

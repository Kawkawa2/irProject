package com.kawkaw.irproject.dao;

import com.kawkaw.irproject.bean.TauxIr;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface TauxIrDao extends JpaRepository<TauxIr, Long> {
    List<TauxIr> findByTaux(int taux);
    List<TauxIr> findByAnnee(int annee);
    List<TauxIr> findByTauxOrderByTauxDesc(int taux);
    List<TauxIr> findByLimiteInferieureLessThan(int limite_inferieure);
    List<TauxIr> findByLimiteInferieureGreaterThan(int limite_inferieure);
    List<TauxIr> findByLimiteSuperieureLessThan(int limite_superieure);
    List<TauxIr> findByLimiteSuperieureGreaterThan(int limite_superieure);
    List<TauxIr> findByLimiteInferieureLessThanEqualAndLimiteSuperieureGreaterThanEqualAndAnnee(BigDecimal value, int annee);
    boolean existsByLimiteInferieureAAndLimiteSuperieure(BigDecimal limite_inferieure, BigDecimal limite_superieure);
}

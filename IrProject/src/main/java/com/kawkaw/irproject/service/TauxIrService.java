package com.kawkaw.irproject.service;

import com.kawkaw.irproject.bean.TauxIr;
import com.kawkaw.irproject.dao.TauxIrDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class TauxIrService {
    public List<TauxIr> findByTaux(int taux) {
        return tauxIrDao.findByTaux(taux);
    }

    public List<TauxIr> findByTauxOrderByTauxDesc(int taux) {
        return tauxIrDao.findByTauxOrderByTauxDesc(taux);
    }

    public List<TauxIr> findByLimite_inferieureLessThan(int limite_inferieure) {
        return tauxIrDao.findByLimiteInferieureLessThan(limite_inferieure);
    }

    public List<TauxIr> findByLimite_inferieureGreaterThan(int limite_inferieure) {
        return tauxIrDao.findByLimiteInferieureGreaterThan(limite_inferieure);
    }

    public List<TauxIr> findByLimite_superieureLessThan(int limite_superieure) {
        return tauxIrDao.findByLimiteSuperieureLessThan(limite_superieure);
    }

    public List<TauxIr> findByLimite_superieureGreaterThan(int limite_superieure) {
        return tauxIrDao.findByLimiteSuperieureGreaterThan(limite_superieure);
    }


    public List<TauxIr> findByLimite_inferieureLessThanEqualAndLimite_superieureGreaterThanEqualAndAnnee(BigDecimal value, int annee) {
        return tauxIrDao.findByLimiteInferieureLessThanEqualAndLimiteSuperieureGreaterThanEqualAndAnnee(value, annee);
    }

    public boolean existsByLimite_inferieureAAndLimite_superieure(BigDecimal limite_inferieure, BigDecimal limite_superieure) {
        return tauxIrDao.existsByLimiteInferieureAAndLimiteSuperieure(limite_inferieure, limite_superieure);
    }

    public List<TauxIr> findAll() {
        return tauxIrDao.findAll();
    }

    public int save(TauxIr tauxIr) {
        // Validation: Check if a similar TauxIrDto record already exists
        if (tauxIrDao.existsByLimiteInferieureAAndLimiteSuperieure(tauxIr.getLimiteInferieure(), tauxIr.getLimiteSuperieure())) {
            return -1;
        }
        if (tauxIr.getLimiteInferieure().compareTo(tauxIr.getLimiteSuperieure())>=0) {
            return -2; // Invalid range: Lower limit must be less than the upper limit
        }
        if (tauxIr.getTaux()<0 || tauxIr.getTaux()>100) {
            return -3; // Invalid tax rate: Must be between 0 and 100
        }
        tauxIrDao.save(tauxIr);
        return 1;
    }

    public void deleteById(Long aLong) {
        tauxIrDao.deleteById(aLong);
    }

    public List<TauxIr> findByAnnee(int annee) {
        return tauxIrDao.findByAnnee(annee);
    }

    @Autowired
    private TauxIrDao tauxIrDao;
}

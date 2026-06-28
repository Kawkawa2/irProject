package com.kawkaw.irproject.service;

import com.kawkaw.irproject.bean.Ir;
import com.kawkaw.irproject.bean.IrDetails;
import com.kawkaw.irproject.dao.IrDao;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class IrService {

    public List<Ir> findAllByOrderByIdDesc() {
        return irDao.findAllByOrderByIdDesc();
    }

    public List<Ir> findByAnnee(int annee) {
        return irDao.findByAnnee(annee);
    }

    public List<Ir> findByMois(int mois) {
        return irDao.findByMois(mois);
    }

    public Ir findByCode(String code) {
        return irDao.findByCode(code);
    }

    public Ir findByLibelle(String libelle) {
        return irDao.findByLibelle(libelle);
    }

    public List<Ir> findByRedevable(String redevable) {
        return irDao.findByRedevable(redevable);
    }

    public List<Ir> findByTotal_irLessThan(int totalIr) {
        return irDao.findByTotal_irLessThan(totalIr);
    }

    public List<Ir> findByTotal_irGreaterThan(int totalIr) {
        return irDao.findByTotalIrGreaterThan(totalIr);
    }

    public List<Ir> findByTotal_salairesLessThan(int totalSalaires) {
        return irDao.findByTotalSalairesLessThan(totalSalaires);
    }

    public List<Ir> findByTotal_salairesGreaterThan(int totalSalaires) {
        return irDao.findByTotalSalairesGreaterThan(totalSalaires);
    }

    public List<Ir> findAll() {
        return irDao.findAll();
    }

    public int save(Ir ir) {
        if (irDao.findByCode(ir.getCode()) != null) {
            return -1;
        } else {

            BigDecimal totalIr = calculateTotalIR(ir.getIr_details());
            BigDecimal totalSalaire = calculateTotalSalaries(ir.getIr_details());
            ir.setTotalIr(totalIr);
            ir.setTotalSalaires(totalSalaire);
            irDao.save(ir);
            return 1;
        }
    }

    public BigDecimal calculateTotalIR(List<IrDetails> irDetailsList) {
        // Méthode pour calculer l'IR total pour une période spécifique
        BigDecimal totalIr = BigDecimal.ZERO;

        for (IrDetails item : irDetailsList) {
            totalIr = totalIr.add(item.getMontantImpose());
        }
        return totalIr;

    }

    public BigDecimal calculateTotalSalaries(List<IrDetails> irDetailsList) {
        BigDecimal totalSalaries = BigDecimal.ZERO;

        for (IrDetails item : irDetailsList) {
            totalSalaries = totalSalaries.add(item.getSalaireBrut());
        }
        return totalSalaries;


    }


    @Transactional
    public void deleteById(Long aLong) {
        irDao.deleteById(aLong);
    }

    @Transactional
    public int deleteByCode(String code) {
        Ir byCode = irDao.findByCode(code);
        if (byCode == null) {
            return -1;
        } else {
            if (irDetailsService.findByIrCode(code) == null) {
                return -2;
            } else {
                irDetailsService.deleteByIrCode(code);
                irDao.deleteByCode(code);
                return 1;
            }
        }
    }

    @Autowired
    private IrDao irDao;
    @Autowired
    private IrDetailsService irDetailsService;

}

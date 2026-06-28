package com.kawkaw.irproject.service;

import com.kawkaw.irproject.bean.Ir;
import com.kawkaw.irproject.bean.IrDetails;
import com.kawkaw.irproject.bean.Salarie;
import com.kawkaw.irproject.bean.TauxIr;
import com.kawkaw.irproject.dao.IrDetailsDao;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class IrDetailsService {
    public List<IrDetails> findBySalarie_id(long id) {
        return irDetailsDao.findBySalarieId(id);
    }

    public List<IrDetails> findByIr_id(long id) {
        return irDetailsDao.findByIrId(id);
    }

    public List<IrDetails> findByTaux_ir_id(long id) {
        return irDetailsDao.findByTauxIrId(id);
    }

    public List<IrDetails> findBySalaire_baseLessThan(BigDecimal salaire_base) {
        return irDetailsDao.findBySalaireBaseLessThan(salaire_base);
    }

    public List<IrDetails> findBySalaire_baseGreaterThan(BigDecimal salaire_base) {
        return irDetailsDao.findBySalaireBaseGreaterThan(salaire_base);
    }

    public List<IrDetails> findBySalaire_brutLessThan(BigDecimal salaire_brut) {
        return irDetailsDao.findBySalaireBrutLessThan(salaire_brut);
    }

    public List<IrDetails> findBySalaire_brutGreaterThan(BigDecimal salaire_brut) {
        return irDetailsDao.findBySalaireBrutGreaterThan(salaire_brut);
    }

    public List<IrDetails> findByMontant_imposeLessThan(BigDecimal montant_impose) {
        return irDetailsDao.findByMontantImposeLessThan(montant_impose);
    }

    public List<IrDetails> findByMontant_imposeGreaterThan(BigDecimal montant_impose) {
        return irDetailsDao.findByMontantImposeGreaterThan(montant_impose);
    }

    public List<IrDetails> findByPrimesLessThan(BigDecimal prime) {
        return irDetailsDao.findByPrimesLessThan(prime);
    }

    public List<IrDetails> findByPrimesGreaterThan(BigDecimal prime) {
        return irDetailsDao.findByPrimesGreaterThan(prime);
    }

    public List<IrDetails> findByHeures_supplementairesLessThan(BigDecimal heures_supplementaires) {
        return irDetailsDao.findByHeuresSupplementairesLessThan(heures_supplementaires);
    }

    public List<IrDetails> findByHeures_supplementairesGreaterThan(BigDecimal heures_supplementaires) {
        return irDetailsDao.findByHeuresSupplementairesGreaterThan(heures_supplementaires);
    }

    public List<IrDetails> findAll() {
        return irDetailsDao.findAll();
    }
    @Transactional
    public int save(IrDetails irDetails) {
        irDetails.setSalaireBrut(calculateSalaireBrut(irDetails));
        irDetails.setMontantImpose(calculateMontantImpose(irDetails));
        // Calculate the salaire net
        BigDecimal salaireNet  = irDetails.getSalaireBrut().subtract(irDetails.getMontantImpose());
        irDetails.setSalaireNet(salaireNet );
        irDetailsDao.save(irDetails);
        // update the lists in the related entities (Ir, SalarieDto, and TauxIrDto)
        updateLists(irDetails);
        return 1;
    }
    //    calculate salaire brut
    public BigDecimal calculateSalaireBrut(IrDetails irDetails) {
        BigDecimal salaireBase  = irDetails.getSalaireBase() != null ? irDetails.getSalaireBase() : BigDecimal.ZERO;
        BigDecimal heuresSupplementaires  = irDetails.getHeuresSupplementaires() != null ? irDetails.getHeuresSupplementaires() : BigDecimal.ZERO;
        BigDecimal primes  = irDetails.getPrimes() != null ? irDetails.getPrimes() : BigDecimal.ZERO;
        BigDecimal indemnites = irDetails.getIndemnites() != null ? irDetails.getIndemnites() : BigDecimal.ZERO;
        return salaireBase.add(primes).add(heuresSupplementaires).add(indemnites);
    }
    //    calculate salaire montant impose

    public BigDecimal calculateMontantImpose(IrDetails irDetails){
        BigDecimal montantImpose = BigDecimal.ZERO;
        List<TauxIr> tauxIrList  = tauxIrService.findByLimite_inferieureLessThanEqualAndLimite_superieureGreaterThanEqualAndAnnee(irDetails.getSalaireBrut(),irDetails.getIr().getAnnee());
        if (!tauxIrList.isEmpty()) {
            TauxIr item = tauxIrList.get(0);
            BigDecimal taux = new BigDecimal(item.getTaux()).divide(new BigDecimal(100));
            montantImpose = irDetails.getSalaireBrut().multiply(taux);
        }
        return montantImpose;
    }
    public void updateLists(IrDetails irDetails) {
        // Update the list in the Ir entity
        Ir ir = irDetails.getIr();
        if (ir != null) {
            ir.getIr_details().add(irDetails);
            irService.save(ir);
        }
        // Update the list in the SalarieDto entity
        Salarie salarie = irDetails.getSalarie();
        if (salarie != null) {
            salarie.getIr_details().add(irDetails);
            salarieService.save(salarie);
        }
        // Update the list in the TauxIrDto entity
        TauxIr tauxIr = irDetails.getTauxIr();
        if (tauxIr != null) {
            tauxIr.getIr_details().add(irDetails);
            tauxIrService.save(tauxIr);
        }

    }


    public void deleteById(Long aLong) {
        irDetailsDao.deleteById(aLong);
    }

    public List<IrDetails> findByIrCode(String irCode) {
        return irDetailsDao.findByIrCode(irCode);
    }

    public void deleteByIrCode(String irCode) {
        irDetailsDao.deleteByIrCode(irCode);
    }


    public List<IrDetails> findByIndemnitesLessThan(BigDecimal indemnites) {
        return irDetailsDao.findByIndemnitesLessThan(indemnites);
    }

    public List<IrDetails> findByIndemnitesGreaterThan(BigDecimal indemnites) {
        return irDetailsDao.findByIndemnitesGreaterThan(indemnites);
    }

    @Autowired
    private IrDetailsDao irDetailsDao;
    @Autowired
    private  TauxIrService tauxIrService;
    @Autowired
    private IrService irService;
    @Autowired
    private  SalarieService salarieService;
}


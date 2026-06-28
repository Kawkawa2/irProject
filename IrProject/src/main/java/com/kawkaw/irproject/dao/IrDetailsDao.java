package com.kawkaw.irproject.dao;

import com.kawkaw.irproject.bean.IrDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface IrDetailsDao extends JpaRepository<IrDetails, Long> {
    List<IrDetails> findBySalarieId(long id);
    List<IrDetails> findByIrId(long id);
    List<IrDetails> findByIrCode(String irCode);
    List<IrDetails> findByTauxIrId(long id);
    List<IrDetails> findBySalaireBaseLessThan(BigDecimal salaire_base);
    List<IrDetails> findBySalaireBaseGreaterThan(BigDecimal salaire_base);
    List<IrDetails> findBySalaireBrutLessThan(BigDecimal salaire_brut);
    List<IrDetails> findBySalaireBrutGreaterThan(BigDecimal salaire_brut);
    List<IrDetails> findByMontantImposeLessThan(BigDecimal montant_impose);
    List<IrDetails> findByMontantImposeGreaterThan(BigDecimal montant_impose);
    List<IrDetails> findByPrimesLessThan(BigDecimal prime);
    List<IrDetails> findByPrimesGreaterThan(BigDecimal prime);
    List<IrDetails> findByHeuresSupplementairesLessThan(BigDecimal heures_supplementaires);
    List<IrDetails> findByHeuresSupplementairesGreaterThan(BigDecimal heures_supplementaires);
    List<IrDetails> findByIndemnitesLessThan(BigDecimal indemnites);
    List<IrDetails> findByIndemnitesGreaterThan(BigDecimal indemnites);
    void deleteByIrCode(String irCode);
}

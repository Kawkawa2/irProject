package com.kawkaw.irproject.service;

import com.kawkaw.irproject.bean.IrDetails;
import com.kawkaw.irproject.bean.Salarie;
import com.kawkaw.irproject.dao.SalarieDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class SalarieService {
    public Salarie findByCin(String cin) {
        return salarieDao.findByCin(cin);
    }

    public Salarie findByEmail(String email) {
        return salarieDao.findByEmail(email);
    }

    public List<Salarie> findByNom(String nom) {
        return salarieDao.findByNom(nom);
    }

    public List<Salarie> findByPrenom(String prenom) {
        return salarieDao.findByPrenom(prenom);
    }

    public Salarie findByTele(String tele) {
        return salarieDao.findByTele(tele);
    }

    public List<Salarie> findByRevenu_annuelLessThan(BigDecimal revenu_annuel) {
        return salarieDao.findByRevenuAnnuelLessThan(revenu_annuel);
    }

    public List<Salarie> findByRevenu_annuelGreaterThan(BigDecimal revenu_annuel) {
        return salarieDao.findByRevenuAnnuelGreaterThan(revenu_annuel);
    }

    public List<Salarie> findAll() {
        return salarieDao.findAll();
    }

    public int  save(Salarie s) {
        if (salarieDao.findByCin(s.getCin()) != null) {
            return -1;
        }else{
            int currentYear = LocalDate.now().getYear();
            BigDecimal revenueAnnuel = calculateRevenuAnnuel(s.getId(), currentYear);
            s.setRevenuAnnuel(revenueAnnuel);
            salarieDao.save(s);
            return 1;
        }
    }
    public BigDecimal calculateRevenuAnnuel (Long idSalarie, int annee) {
        BigDecimal revenu_annuel = BigDecimal.ZERO;
        // Fetch all IrDetailsDto for the given salarie ID
        List<IrDetails> irDetailsList  = irDetailsService.findBySalarie_id(idSalarie);
        for (IrDetails item : irDetailsList) {
            if (item.getIr().getAnnee()==annee) {
                revenu_annuel = revenu_annuel.add(item.getSalaireBrut());
            }
        }
        return revenu_annuel;
    }

    public void deleteById(Long aLong) {
        salarieDao.deleteById(aLong);
    }

    @Autowired
    private SalarieDao salarieDao;
    @Autowired
    private IrDetailsService irDetailsService;
}

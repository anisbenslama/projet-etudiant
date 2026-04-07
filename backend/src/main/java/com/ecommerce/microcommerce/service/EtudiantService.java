package com.ecommerce.microcommerce.service;

import com.ecommerce.microcommerce.model.Etudiant;
import com.ecommerce.microcommerce.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EtudiantService {

    @Autowired
    private EtudiantRepository etudiantRepository;

    public List<Etudiant> getAllEtudiants() {
        return etudiantRepository.findAll();
    }

    public Etudiant getEtudiantById(Long id) {
        return etudiantRepository.findById(id).orElse(null);
    }

    public Etudiant getEtudiantByCin(String cin) {
        return etudiantRepository.findByCin(cin).orElse(null);
    }

    public Etudiant createEtudiant(Etudiant etudiant) {
        if (etudiantRepository.existsByCin(etudiant.getCin())) {
            throw new RuntimeException("Un étudiant avec ce CIN existe déjà");
        }
        return etudiantRepository.save(etudiant);
    }

    public Etudiant updateEtudiant(Long id, Etudiant etudiantDetails) {
        Etudiant etudiant = etudiantRepository.findById(id).orElse(null);
        if (etudiant != null) {
            etudiant.setCin(etudiantDetails.getCin());
            etudiant.setNom(etudiantDetails.getNom());
            etudiant.setDateNaissance(etudiantDetails.getDateNaissance());
            return etudiantRepository.save(etudiant);
        }
        return null;
    }

    public boolean deleteEtudiant(Long id) {
        if (etudiantRepository.existsById(id)) {
            etudiantRepository.deleteById(id);
            return true;
        }
        return false;
    }
}

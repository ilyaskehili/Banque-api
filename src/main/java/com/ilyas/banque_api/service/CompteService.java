package com.ilyas.banque_api.service;

import com.ilyas.banque_api.model.Compte;
import com.ilyas.banque_api.repository.CompteRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CompteService {
    private final CompteRepository compteRepository;

    public CompteService(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    public List<Compte> tousLesComptes() {
        return compteRepository.findAll();
    }
    public Compte trouverCompte(Long id) {
        return compteRepository.findById(id).orElse(null);
    }

    public Compte creerCompte(Compte compte){
        return compteRepository.save(compte);
    }

    public void supprimerCompte(Long id) {
        compteRepository.deleteById(id);
    }

    public Compte modifierCompte(Long id,Compte compte) {
        Compte compteModifier = compteRepository.findById(id).orElse(null);
        compteModifier.setCompteNom(compte.getCompteNom());
        compteModifier.setSolde(compte.getSolde());
        return compteRepository.save(compteModifier);
    }

    public Compte deposerCompte(Long id, BigDecimal montant) {
        Compte deposeCompte = compteRepository.findById(id).orElse(null);
        BigDecimal total = deposeCompte.getSolde().add(montant);
        deposeCompte.setSolde(total);
        return compteRepository.save(deposeCompte);
    }
}

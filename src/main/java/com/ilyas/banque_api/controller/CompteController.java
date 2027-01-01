package com.ilyas.banque_api.controller;

import com.ilyas.banque_api.model.Compte;
import com.ilyas.banque_api.repository.CompteRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CompteController {
    private final CompteRepository compteRepository;

    public CompteController(CompteRepository compteRepository) {
        this.compteRepository = compteRepository;
    }

    @GetMapping("/comptes")
    public List<Compte> tousLesComptes() {
        return compteRepository.findAll();
    }

    @GetMapping("/comptes/{id}")
    public Compte trouverCompte(@PathVariable Long id) {
        return compteRepository.findById(id).orElse(null);
    }

    @PostMapping("/comptes")
    public Compte creerCompte(@RequestBody Compte compte) {
        return compteRepository.save(compte);
    }

    @DeleteMapping("/comptes/{id}")
    public void supprimerCompte(@PathVariable Long id) {
        compteRepository.deleteById(id);
    }

    @PutMapping("/comptes/{id}")
    public Compte modifierCompte(@PathVariable Long id,@RequestBody Compte compte) {
        Compte compteModifier = compteRepository.findById(id).orElse(null);
        compteModifier.setCompteNom(compte.getCompteNom());
        compteModifier.setSolde(compte.getSolde());
        return compteRepository.save(compteModifier);
    }
}



package com.ilyas.banque_api.controller;

import com.ilyas.banque_api.dto.MontantRequest;
import com.ilyas.banque_api.model.Compte;
import com.ilyas.banque_api.service.CompteService;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

import java.math.BigDecimal;
import java.util.List;

@RestController
public class CompteController {
    private final CompteService compteService;

    public CompteController(CompteService compteService ) {
        this.compteService = compteService;
    }

    @GetMapping("/comptes")
    public List<Compte> tousLesComptes() {
        return compteService.tousLesComptes();
    }

    @GetMapping("/comptes/{id}")
    public Compte trouverCompte(@PathVariable Long id) {
        return compteService.trouverCompte(id);
    }

    @PostMapping("/comptes")
    public Compte creerCompte(@Valid@RequestBody Compte compte) {
        return compteService.creerCompte(compte);
    }

    @DeleteMapping("/comptes/{id}")
    public void supprimerCompte(@PathVariable Long id) {
        compteService.supprimerCompte(id);
    }

    @PutMapping("/comptes/{id}")
    public Compte modifierCompte(@PathVariable Long id,@Valid @RequestBody Compte compte) {
        return compteService.modifierCompte(id, compte);
    }

    @PostMapping("/comptes/{id}/depot")
    public Compte deposerCompte(@PathVariable Long id, @Valid @RequestBody MontantRequest request) {
        return compteService.deposerCompte(id, request.montant());
    }

}



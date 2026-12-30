package com.ilyas.banque_api.repository;

import com.ilyas.banque_api.model.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CompteRepository extends JpaRepository<Compte, Long> {
    List<Compte> id(Long id);
}

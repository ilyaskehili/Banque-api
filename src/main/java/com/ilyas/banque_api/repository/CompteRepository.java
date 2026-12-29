package com.ilyas.banque_api.repository;

import com.ilyas.banque_api.model.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte, Long> {
}

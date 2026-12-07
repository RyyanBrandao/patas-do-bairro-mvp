package com.patasdobairro.mvp.repository;

import com.patasdobairro.mvp.model.Pet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PetRepository extends JpaRepository<Pet, Long> {
}
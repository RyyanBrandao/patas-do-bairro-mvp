package com.patasdobairro.mvp.repository;

import com.patasdobairro.mvp.model.Insumo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsumoRepository extends JpaRepository<Insumo, Long> {
}
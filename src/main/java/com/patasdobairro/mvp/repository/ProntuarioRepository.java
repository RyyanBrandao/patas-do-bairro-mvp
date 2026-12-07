package com.patasdobairro.mvp.repository;

import com.patasdobairro.mvp.model.Prontuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProntuarioRepository extends JpaRepository<Prontuario, Long> {
    List<Prontuario> findByPetIdOrderByDataAtendimentoDesc(Long petId);
    long countByInsumoUtilizadoIsNotNull();
}
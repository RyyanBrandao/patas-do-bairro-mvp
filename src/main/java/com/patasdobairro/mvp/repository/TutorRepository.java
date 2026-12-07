package com.patasdobairro.mvp.repository;

import com.patasdobairro.mvp.model.Tutor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TutorRepository extends JpaRepository<Tutor, Long> {
    Optional<Tutor> findByTelefoneWhatsapp(String telefoneWhatsapp);
    List<Tutor> findByTelefoneWhatsappContainingOrNomeCompletoContainingIgnoreCase(String telefone, String nome);
}
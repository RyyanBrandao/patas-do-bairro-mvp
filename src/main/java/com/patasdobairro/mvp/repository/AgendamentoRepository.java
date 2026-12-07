package com.patasdobairro.mvp.repository;

import com.patasdobairro.mvp.model.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
    boolean existsByDataHoraInicioAndStatusNot(LocalDateTime dataHoraInicio, String status);
    List<Agendamento> findByDataHoraInicioBetweenOrderByDataHoraInicioAsc(LocalDateTime inicio, LocalDateTime fim);
}
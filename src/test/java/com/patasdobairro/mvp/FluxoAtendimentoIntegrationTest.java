package com.patasdobairro.mvp;

import com.patasdobairro.mvp.model.Agendamento;
import com.patasdobairro.mvp.model.Insumo;
import com.patasdobairro.mvp.repository.AgendamentoRepository;
import com.patasdobairro.mvp.repository.InsumoRepository;
import com.patasdobairro.mvp.service.ClinicaService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class FluxoAtendimentoIntegrationTest {

    @Autowired private ClinicaService clinicaService;
    @Autowired private InsumoRepository insumoRepository;
    @Autowired private AgendamentoRepository agendamentoRepository;

    @Test
    void deveRegistrarProntuarioBaixarEstoqueEAtualizarStatusParaAtendido() {
        Insumo vacina = new Insumo();
        vacina.setNomeItem("Vacina Teste Integracao");
        vacina.setCategoria("Vacina");
        vacina.setQuantidadeAtual(10);
        vacina.setEstoqueMinimo(3);
        vacina.setLoteValidade("Lote-T1");
        vacina = insumoRepository.save(vacina);

        Agendamento ag = clinicaService.criarAgendamento(
                "Mariana Alves", "11 99999-0000", "Rex",
                "Cão", "Macho", "Nenhuma",
                LocalDateTime.of(2026, 12, 20, 14, 0), "Vacinação"
        );

        clinicaService.registrarAtendimento(ag.getId(), 15.5, vacina.getId(),
                "Aplicação de reforço vacinal", "Manter observação por 24h");

        Insumo insumoAtualizado = insumoRepository.findById(vacina.getId()).orElseThrow();
        Agendamento agendamentoAtualizado = agendamentoRepository.findById(ag.getId()).orElseThrow();

        assertEquals(9, insumoAtualizado.getQuantidadeAtual());
        assertEquals("ATENDIDO", agendamentoAtualizado.getStatus());
    }
}
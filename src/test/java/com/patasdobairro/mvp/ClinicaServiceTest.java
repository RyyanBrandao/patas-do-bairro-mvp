package com.patasdobairro.mvp;

import com.patasdobairro.mvp.model.Insumo;
import com.patasdobairro.mvp.repository.*;
import com.patasdobairro.mvp.service.ClinicaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClinicaServiceTest {

    @Mock private TutorRepository tutorRepository;
    @Mock private PetRepository petRepository;
    @Mock private AgendamentoRepository agendamentoRepository;
    @Mock private ProntuarioRepository prontuarioRepository;
    @Mock private InsumoRepository insumoRepository;

    @InjectMocks
    private ClinicaService clinicaService;

    private LocalDateTime horarioTeste;

    @BeforeEach
    void setUp() {
        horarioTeste = LocalDateTime.of(2026, 12, 10, 9, 0);
    }

    @Test
    void deveBloquearAgendamentoQuandoHorarioJaEstiverOcupado() {
        when(agendamentoRepository.existsByDataHoraInicioAndStatusNot(horarioTeste, "FALTOU")).thenReturn(true);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () ->
                clinicaService.criarAgendamento("Carlos Silva", "11 98765-4321", "Mel",
                        "Cão", "Fêmea", null, horarioTeste, "Consulta")
        );

        assertEquals("Já existe um agendamento ativo para este dia e horário.", ex.getMessage());
        verify(agendamentoRepository, never()).save(any());
    }

    @Test
    void deveIdentificarEstoqueCriticoQuandoSaldoMenorOuIgualAoMinimo() {
        Insumo vacina = new Insumo();
        vacina.setNomeItem("Vacina V10");
        vacina.setQuantidadeAtual(2);
        vacina.setEstoqueMinimo(5);

        assertTrue(vacina.isEstoqueCritico());
    }

    @Test
    void deveImpedirReposicaoComQuantidadeNegativaOuZero() {
        assertThrows(IllegalArgumentException.class, () -> clinicaService.reporEstoque(1L, 0));
        verify(insumoRepository, never()).save(any());
    }
}
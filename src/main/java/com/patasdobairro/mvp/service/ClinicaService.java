package com.patasdobairro.mvp.service;

import com.patasdobairro.mvp.model.*;
import com.patasdobairro.mvp.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class ClinicaService {

    private final TutorRepository tutorRepository;
    private final PetRepository petRepository;
    private final AgendamentoRepository agendamentoRepository;
    private final ProntuarioRepository prontuarioRepository;
    private final InsumoRepository insumoRepository;

    public ClinicaService(TutorRepository tutorRepository, PetRepository petRepository,
                          AgendamentoRepository agendamentoRepository, ProntuarioRepository prontuarioRepository,
                          InsumoRepository insumoRepository) {
        this.tutorRepository = tutorRepository;
        this.petRepository = petRepository;
        this.agendamentoRepository = agendamentoRepository;
        this.prontuarioRepository = prontuarioRepository;
        this.insumoRepository = insumoRepository;
    }

    // RF-01: Agendamento sem sobreposição de horário e status inicial AGENDADO
    @Transactional
    public Agendamento criarAgendamento(String nomeTutor, String telefone, String nomePet,
                                        String especie, String sexo, String alergias,
                                        LocalDateTime dataHora, String tipoAtendimento) {
        if (agendamentoRepository.existsByDataHoraInicioAndStatusNot(dataHora, "FALTOU")) {
            throw new IllegalArgumentException("Já existe um agendamento ativo para este dia e horário.");
        }

        Tutor tutor = tutorRepository.findByTelefoneWhatsapp(telefone)
                .orElseGet(() -> {
                    Tutor novo = new Tutor();
                    novo.setNomeCompleto(nomeTutor);
                    novo.setTelefoneWhatsapp(telefone);
                    return tutorRepository.save(novo);
                });

        Pet pet = new Pet();
        pet.setTutor(tutor);
        pet.setNomePet(nomePet);
        pet.setEspecie(especie);
        pet.setSexo(sexo);
        pet.setAlergiasObservacoes(alergias);
        pet = petRepository.save(pet);

        Agendamento agendamento = new Agendamento();
        agendamento.setPet(pet);
        agendamento.setDataHoraInicio(dataHora);
        agendamento.setTipoAtendimento(tipoAtendimento);
        agendamento.setStatus("AGENDADO");
        return agendamentoRepository.save(agendamento);
    }

    // RF-04: Alteração rápida de status na agenda
    @Transactional
    public void atualizarStatusAgendamento(Long id, String novoStatus) {
        Agendamento ag = agendamentoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Agendamento não encontrado."));
        ag.setStatus(novoStatus);
        agendamentoRepository.save(ag);
    }

    public List<Agendamento> listarAgendaPorDataEBusca(LocalDate data, String busca) {
        LocalDateTime inicio = data.atStartOfDay();
        LocalDateTime fim = data.atTime(LocalTime.MAX);
        List<Agendamento> lista = agendamentoRepository.findByDataHoraInicioBetweenOrderByDataHoraInicioAsc(inicio, fim);

        if (busca == null || busca.isBlank()) {
            return lista;
        }
        String termo = busca.toLowerCase().trim();
        String termoLimpo = termo.replaceAll("[^0-9a-z]", ""); // remove hífens, parênteses e espaços para busca flexível

        return lista.stream()
                .filter(a -> {
                    String telBanco = a.getPet().getTutor().getTelefoneWhatsapp().toLowerCase();
                    String telLimpo = telBanco.replaceAll("[^0-9a-z]", "");
                    String nomeTutor = a.getPet().getTutor().getNomeCompleto().toLowerCase();
                    
                    return telBanco.contains(termo) || telLimpo.contains(termoLimpo) || nomeTutor.contains(termo);
                })
                .toList();
    }

    // RF-02 e RF-03: Salvar prontuário permanente + baixa atômica de insumo + marcar como ATENDIDO
    @Transactional
    public Prontuario registrarAtendimento(Long agendamentoId, Double pesoAtual, Long insumoId,
                                           String diagnosticoConduta, String prescricao) {
        Agendamento agendamento = agendamentoRepository.findById(agendamentoId)
                .orElseThrow(() -> new IllegalArgumentException("Agendamento não encontrado."));
        Pet pet = agendamento.getPet();

        if (pesoAtual != null && pesoAtual > 0) {
            pet.setPesoAtualKg(pesoAtual);
            petRepository.save(pet);
        }

        Insumo insumo = null;
        if (insumoId != null) {
            insumo = insumoRepository.findById(insumoId)
                    .orElseThrow(() -> new IllegalArgumentException("Insumo não encontrado."));
            if (insumo.getQuantidadeAtual() <= 0) {
                throw new IllegalStateException("Estoque zerado para o insumo selecionado: " + insumo.getNomeItem());
            }
            insumo.setQuantidadeAtual(insumo.getQuantidadeAtual() - 1);
            insumoRepository.save(insumo);
        }

        Prontuario prontuario = new Prontuario();
        prontuario.setPet(pet);
        prontuario.setAgendamento(agendamento);
        prontuario.setInsumoUtilizado(insumo);
        prontuario.setDiagnosticoConduta(diagnosticoConduta);
        prontuario.setPrescricao(prescricao);

        agendamento.setStatus("ATENDIDO");
        agendamentoRepository.save(agendamento);

        return prontuarioRepository.save(prontuario);
    }

    @Transactional
    public void reporEstoque(Long insumoId, int quantidadeAdicionar) {
        if (quantidadeAdicionar <= 0) {
            throw new IllegalArgumentException("Quantidade de reposição deve ser positiva.");
        }
        Insumo insumo = insumoRepository.findById(insumoId)
                .orElseThrow(() -> new IllegalArgumentException("Insumo não encontrado."));
        insumo.setQuantidadeAtual(insumo.getQuantidadeAtual() + quantidadeAdicionar);
        insumoRepository.save(insumo);
    }

    public List<Insumo> listarInsumos() {
        return insumoRepository.findAll();
    }

    public long contarItensCriticos() {
        return insumoRepository.findAll().stream().filter(Insumo::isEstoqueCritico).count();
    }

    public long contarAtendimentosRealizados() {
        return prontuarioRepository.count();
    }

    public long contarVacinasAplicadas() {
        return prontuarioRepository.countByInsumoUtilizadoIsNotNull();
    }

    public Agendamento buscarAgendamento(Long id) {
        return agendamentoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Agendamento não encontrado."));
    }

    public List<Prontuario> listarHistoricoPet(Long petId) {
        return prontuarioRepository.findByPetIdOrderByDataAtendimentoDesc(petId);
    }
}
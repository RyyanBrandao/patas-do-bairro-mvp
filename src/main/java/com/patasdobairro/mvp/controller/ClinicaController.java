package com.patasdobairro.mvp.controller;

import com.patasdobairro.mvp.model.Agendamento;
import com.patasdobairro.mvp.service.ClinicaService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Controller
public class ClinicaController {

    private final ClinicaService service;

    public ClinicaController(ClinicaService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/agenda";
    }

    // TELA 1: Agenda Diária e Busca Rápida
    @GetMapping("/agenda")
    public String agenda(@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data,
                         @RequestParam(required = false) String busca,
                         Model model) {
        LocalDate dataFiltro = (data != null) ? data : LocalDate.now();
        model.addAttribute("dataSelecionada", dataFiltro);
        model.addAttribute("busca", busca != null ? busca : "");
        model.addAttribute("agendamentos", service.listarAgendaPorDataEBusca(dataFiltro, busca));
        return "agenda";
    }

    @PostMapping("/agenda/novo")
    public String novoAgendamento(@RequestParam String nomeTutor,
                                  @RequestParam String telefone,
                                  @RequestParam String nomePet,
                                  @RequestParam String especie,
                                  @RequestParam String sexo,
                                  @RequestParam(required = false) String alergias,
                                  @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataHora,
                                  @RequestParam String tipoAtendimento,
                                  RedirectAttributes redirect) {
        try {
            service.criarAgendamento(nomeTutor, telefone, nomePet, especie, sexo, alergias, dataHora, tipoAtendimento);
            redirect.addFlashAttribute("sucesso", "Agendamento registrado com sucesso!");
        } catch (Exception e) {
            redirect.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/agenda?data=" + dataHora.toLocalDate();
    }

    @PostMapping("/agenda/{id}/status")
    public String alterarStatus(@PathVariable Long id,
                                @RequestParam String status,
                                @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data,
                                RedirectAttributes redirect) {
        service.atualizarStatusAgendamento(id, status);
        redirect.addFlashAttribute("sucesso", "Status atualizado para " + status + ".");
        return "redirect:/agenda?data=" + data;
    }

    // TELA 2: Prontuário Clínico
    @GetMapping("/prontuario/{agendamentoId}")
    public String telaProntuario(@PathVariable Long agendamentoId, Model model) {
        Agendamento ag = service.buscarAgendamento(agendamentoId);
        model.addAttribute("agendamento", ag);
        model.addAttribute("pet", ag.getPet());
        model.addAttribute("historico", service.listarHistoricoPet(ag.getPet().getId()));
        model.addAttribute("insumos", service.listarInsumos());
        return "prontuario";
    }

    @PostMapping("/prontuario/{agendamentoId}/salvar")
    public String salvarAtendimento(@PathVariable Long agendamentoId,
                                    @RequestParam(required = false) Double pesoAtual,
                                    @RequestParam(required = false) Long insumoId,
                                    @RequestParam String diagnosticoConduta,
                                    @RequestParam(required = false) String prescricao,
                                    RedirectAttributes redirect) {
        try {
            service.registrarAtendimento(agendamentoId, pesoAtual, insumoId, diagnosticoConduta, prescricao);
            redirect.addFlashAttribute("sucesso", "Atendimento registrado no prontuário e estoque atualizado!");
            return "redirect:/agenda";
        } catch (Exception e) {
            redirect.addFlashAttribute("erro", e.getMessage());
            return "redirect:/prontuario/" + agendamentoId;
        }
    }

    // TELA 3: Painel de Controle de Estoque e Indicadores
    @GetMapping("/estoque")
    public String telaEstoque(Model model) {
        model.addAttribute("insumos", service.listarInsumos());
        model.addAttribute("itensCriticos", service.contarItensCriticos());
        model.addAttribute("totalAtendimentos", service.contarAtendimentosRealizados());
        model.addAttribute("totalVacinas", service.contarVacinasAplicadas());
        return "estoque";
    }

    @PostMapping("/estoque/{id}/repor")
    public String reporEstoque(@PathVariable Long id,
                               @RequestParam int quantidade,
                               RedirectAttributes redirect) {
        try {
            service.reporEstoque(id, quantidade);
            redirect.addFlashAttribute("sucesso", "Reposição de estoque registrada!");
        } catch (Exception e) {
            redirect.addFlashAttribute("erro", e.getMessage());
        }
        return "redirect:/estoque";
    }
}
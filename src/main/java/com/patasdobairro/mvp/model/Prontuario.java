package com.patasdobairro.mvp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Entity
@Table(name = "prontuario")
public class Prontuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_pet", nullable = false)
    private Pet pet;

    @OneToOne
    @JoinColumn(name = "id_agendamento")
    private Agendamento agendamento;

    @ManyToOne
    @JoinColumn(name = "id_insumo_utilizado")
    private Insumo insumoUtilizado;

    @Column(name = "data_atendimento", nullable = false)
    private LocalDateTime dataAtendimento = LocalDateTime.now();

    @NotBlank(message = "O diagnóstico/conduta é obrigatório")
    @Column(name = "diagnostico_conduta", nullable = false)
    private String diagnosticoConduta;

    private String prescricao;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Pet getPet() { return pet; }
    public void setPet(Pet pet) { this.pet = pet; }
    public Agendamento getAgendamento() { return agendamento; }
    public void setAgendamento(Agendamento agendamento) { this.agendamento = agendamento; }
    public Insumo getInsumoUtilizado() { return insumoUtilizado; }
    public void setInsumoUtilizado(Insumo insumoUtilizado) { this.insumoUtilizado = insumoUtilizado; }
    public LocalDateTime getDataAtendimento() { return dataAtendimento; }
    public void setDataAtendimento(LocalDateTime dataAtendimento) { this.dataAtendimento = dataAtendimento; }
    public String getDiagnosticoConduta() { return diagnosticoConduta; }
    public void setDiagnosticoConduta(String diagnosticoConduta) { this.diagnosticoConduta = diagnosticoConduta; }
    public String getPrescricao() { return prescricao; }
    public void setPrescricao(String prescricao) { this.prescricao = prescricao; }
}
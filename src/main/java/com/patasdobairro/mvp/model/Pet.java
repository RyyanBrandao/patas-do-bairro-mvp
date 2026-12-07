package com.patasdobairro.mvp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "pet")
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_tutor", nullable = false)
    private Tutor tutor;

    @NotBlank(message = "O nome do pet é obrigatório")
    @Column(name = "nome_pet", nullable = false)
    private String nomePet;

    @NotBlank
    @Column(nullable = false)
    private String especie; // Cão ou Gato

    @NotBlank
    @Column(nullable = false)
    private String sexo; // Macho ou Fêmea

    @Column(name = "peso_atual_kg")
    private Double pesoAtualKg;

    @Column(name = "alergias_observacoes")
    private String alergiasObservacoes;

    @Column(nullable = false)
    private boolean castrado = false;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Tutor getTutor() { return tutor; }
    public void setTutor(Tutor tutor) { this.tutor = tutor; }
    public String getNomePet() { return nomePet; }
    public void setNomePet(String nomePet) { this.nomePet = nomePet; }
    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }
    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    public Double getPesoAtualKg() { return pesoAtualKg; }
    public void setPesoAtualKg(Double pesoAtualKg) { this.pesoAtualKg = pesoAtualKg; }
    public String getAlergiasObservacoes() { return alergiasObservacoes; }
    public void setAlergiasObservacoes(String alergiasObservacoes) { this.alergiasObservacoes = alergiasObservacoes; }
    public boolean isCastrado() { return castrado; }
    public void setCastrado(boolean castrado) { this.castrado = castrado; }
}
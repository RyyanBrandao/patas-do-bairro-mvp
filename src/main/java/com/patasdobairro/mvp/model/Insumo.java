package com.patasdobairro.mvp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "insumo")
public class Insumo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(name = "nome_item", nullable = false, unique = true)
    private String nomeItem;

    @NotBlank
    @Column(nullable = false)
    private String categoria; // Vacina, Medicamento, Material

    @Min(value = 0, message = "A quantidade não pode ser negativa")
    @Column(name = "quantidade_atual", nullable = false)
    private Integer quantidadeAtual;

    @Min(value = 0)
    @Column(name = "estoque_minimo", nullable = false)
    private Integer estoqueMinimo;

    @Column(name = "lote_validade")
    private String loteValidade;

    public boolean isEstoqueCritico() {
        return quantidadeAtual != null && estoqueMinimo != null && quantidadeAtual <= estoqueMinimo;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNomeItem() { return nomeItem; }
    public void setNomeItem(String nomeItem) { this.nomeItem = nomeItem; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public Integer getQuantidadeAtual() { return quantidadeAtual; }
    public void setQuantidadeAtual(Integer quantidadeAtual) { this.quantidadeAtual = quantidadeAtual; }
    public Integer getEstoqueMinimo() { return estoqueMinimo; }
    public void setEstoqueMinimo(Integer estoqueMinimo) { this.estoqueMinimo = estoqueMinimo; }
    public String getLoteValidade() { return loteValidade; }
    public void setLoteValidade(String loteValidade) { this.loteValidade = loteValidade; }
}
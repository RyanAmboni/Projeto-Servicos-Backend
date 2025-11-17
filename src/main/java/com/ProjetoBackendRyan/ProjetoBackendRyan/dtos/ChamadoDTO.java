package com.ProjetoBackendRyan.ProjetoBackendRyan.dtos;

import com.ProjetoBackendRyan.ProjetoBackendRyan.domain.Chamado;
import com.ProjetoBackendRyan.ProjetoBackendRyan.domain.enums.Prioridade;
import com.ProjetoBackendRyan.ProjetoBackendRyan.domain.enums.Status;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDate;

public class ChamadoDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate dataAbertura = LocalDate.now();
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate dataFechamento;
    private String nomeTecnico;
    private String nomeCliente;

    @NotNull(message = "O campo PRIORIDADE é obrigatório")
    private Integer prioridade;

    @NotNull(message = "O campo STATUS é obrigatório")
    private Integer status;

    @NotNull(message = "O campo TÍTULO é obrigatório")
    private String titulo;

    @NotNull(message = "O campo OBSERVAÇÕES é obrigatório")
    private String observacoes;

    @NotNull(message = "O campo TÉCNICO é obrigatório")
    private Long tecnico;

    @NotNull(message = "O campo CLIENTE é obrigatório")
    private Long cliente;

    public ChamadoDTO() {
        super();
    }

    public ChamadoDTO(Chamado obj) {
        this.id = obj.getId();
        this.dataAbertura = obj.getDataAbertura();
        this.dataFechamento = obj.getDataFechamento();
        this.prioridade = obj.getPrioridade().getCodigo();
        this.status = obj.getStatus().getCodigo();
        this.titulo = obj.getTitulo();
        this.observacoes = obj.getObservacoes();
        this.tecnico = obj.getTecnico().getId();
        this.cliente = obj.getCliente().getId();
        this.nomeTecnico = obj.getTecnico().getNome();
        this.nomeCliente = obj.getCliente().getNome();
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDate getDataAbertura() { return dataAbertura; }
    public void setDataAbertura(LocalDate dataAbertura) { this.dataAbertura = dataAbertura; }
    public LocalDate getDataFechamento() { return dataFechamento; }
    public void setDataFechamento(LocalDate dataFechamento) { this.dataFechamento = dataFechamento; }


    public Prioridade getPrioridade() { return Prioridade.toEnum(this.prioridade); }
    public void setPrioridade(Integer prioridade) { this.prioridade = prioridade; }


    public Status getStatus() { return Status.toEnum(this.status); }
    public void setStatus(Integer status) { this.status = status; }


    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }
    public Long getTecnico() { return tecnico; }
    public void setTecnico(Long tecnico) { this.tecnico = tecnico; }
    public Long getCliente() { return cliente; }
    public void setCliente(Long cliente) { this.cliente = cliente; }
    public String getNomeTecnico() { return nomeTecnico; }
    public void setNomeTecnico(String nomeTecnico) { this.nomeTecnico = nomeTecnico; }
    public String getNomeCliente() { return nomeCliente; }
    public void setNomeCliente(String nomeCliente) { this.nomeCliente = nomeCliente; }
}
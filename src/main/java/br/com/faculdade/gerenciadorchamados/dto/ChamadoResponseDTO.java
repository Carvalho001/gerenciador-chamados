
package br.com.faculdade.gerenciadorchamados.dto;

import br.com.faculdade.gerenciadorchamados.model.Prioridade;
import br.com.faculdade.gerenciadorchamados.model.StatusChamado;

public class ChamadoResponseDTO {

    private Long id;
    private String titulo;
    private String solicitante;
    private String setor;
    private Prioridade prioridade;
    private StatusChamado status;

    public ChamadoResponseDTO() {
    }

    public ChamadoResponseDTO(Long id, String titulo,
                              String solicitante, String setor,
                              Prioridade prioridade, StatusChamado status) {
        this.id = id;
        this.titulo = titulo;
        this.solicitante = solicitante;
        this.setor = setor;
        this.prioridade = prioridade;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(String solicitante) {
        this.solicitante = solicitante;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }

    public StatusChamado getStatus() {
        return status;
    }

    public void setStatus(StatusChamado status) {
        this.status = status;
    }
}

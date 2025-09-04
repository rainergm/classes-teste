package br.gov.mctic.sepin.batch.model.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

@Getter
@Setter
@Entity
@Table(name = "TBAnexoOutrasInformacoes", schema = "SEPIN")
public class AnexoOutrasInformacoes {

    @Id
    @Column(name = "IDAnexoOutrasInformacoes", nullable = false, columnDefinition = "int")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDPleito", nullable = false, updatable = false)
    private Pleito pleito;

    @NotNull
    @Column(name = "NOAnexoOutrasInformacoes", nullable = false, columnDefinition = "varchar(100)")
    private String nome;

    @NotNull
    @Column(name = "DSAnexoOutrasInformacoes", nullable = false, columnDefinition = "varchar(100)")
    private String descricao;

    @NotNull
    @Column(name = "DSCaminhoArquivo", nullable = false, columnDefinition = "varchar(500)")
    private String caminhoArquivo;
}

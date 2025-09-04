package br.gov.mctic.sepin.batch.model.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "TBGrupoPortaria", schema = "SEPIN")
public class GrupoPortaria {

    @Id
    @Column(name = "IDGrupoPortaria", columnDefinition = "int")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idGrupoPortaria;

    @NotNull
    @Column(name = "NOGrupo", columnDefinition = "varchar(100)")
    private String nomeGrupo;

    @NotNull
    @Column(name = "NUMeta", columnDefinition = "int")
    private Integer nuMeta;

    @NotNull
    @Column(name = "NUMaxPontos", columnDefinition = "int")
    private Integer nuMaxPontos;

}

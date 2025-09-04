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
import javax.persistence.Transient;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDate;


@Getter
@Setter
@Entity
@Table(name = "TBPortaria", schema = "SEPIN")
public class Portaria {

    @Id
    @Column(name = "IDPortaria", nullable = false, columnDefinition = "int")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDTipoPortaria", nullable = false, columnDefinition = "int")
    private TipoPortaria tipoPortaria;

    @NotNull
    @Column(name = "NRPortaria", nullable = false, columnDefinition = "int")
    private Integer numero;

    @NotNull
    @Column(name = "DTPortaria", nullable = false, columnDefinition = "date")
    private LocalDate data;

    @NotNull
    @Column(name = "DTDOUPortaria", nullable = false, columnDefinition = "date")
    private LocalDate dataDou;

    @NotEmpty
    @Size(max = 500)
    @Column(name = "DSPortaria", nullable = false, columnDefinition = "varchar(500)")
    private String descricao;

    @NotNull
    @Transient
//    @Column(name = "ICAtivo", nullable = false, columnDefinition = "bit")
    private Boolean ativo;

}

package br.gov.mctic.sepin.batch.model.entity;

import lombok.Getter;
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
@Entity
@Table(name = "TBTipoFaturamentoInvestimentos", schema = "SEPIN")
public class TipoFaturamentoInvestimentos {

    @Id
    @Column(name = "CDTipoFaturamentoInvestimentos", nullable = false, columnDefinition = "int")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @Column(name = "NOTipoFaturamentoInvestimentos", nullable = false, columnDefinition = "varchar(200)")
    private String tipo;

    @NotNull
    @Column(name = "TPDado", nullable = false, columnDefinition = "smallint(2)")
    private Integer tpDado;

    @NotNull
    @Column(name = "NRBloco", nullable = false, columnDefinition = "smallint(2)")
    private Integer nrBloco;

}

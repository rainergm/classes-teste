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
import javax.validation.constraints.Size;

@Getter
@Setter
@Entity
@Table(name = "TBTipoDadoEconomicoProduto", schema = "SEPIN")
@NoArgsConstructor
public class TipoDadoEconomicoProduto {

    @Id
    @Column(name = "CDTipoDadoEconomicoProduto", nullable = false, columnDefinition = "int")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Short codigo;

    @NotNull
    @Size(max = 100)
    @Column(name = "NOTipoDadoEconomicoProduto", nullable = false, columnDefinition = "varchar(100)")
    private String nome;

    @NotNull
    @Size(max = 100)
    @Column(name = "ICMonetario", nullable = false, columnDefinition = "bit")
    private Boolean icMonetario;

    @Column(name = "TPDado", columnDefinition = "int")
    private Integer tpDado;

}

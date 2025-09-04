package br.gov.mctic.sepin.batch.model.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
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
import javax.persistence.UniqueConstraint;
import javax.validation.constraints.Digits;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "TBFaturamentoInvestimentos",
    schema = "SEPIN",
    uniqueConstraints = {@UniqueConstraint(columnNames = {"IDPleito", "CDTipoFaturamentoInvestimentos"})})
public class FaturamentoInvestimentos {

    @Id
    @Column(name = "IDFaturamentoInvestimentos", nullable = false, columnDefinition = "int")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @Column(name = "IDPleito", nullable = false, columnDefinition = "int")
    private Integer pleito;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CDTipoFaturamentoInvestimentos", nullable = false, columnDefinition = "int")
    private TipoFaturamentoInvestimentos tipoFaturamentoInvestimentos;

    @Digits(integer = 15, fraction = 2)
    @Column(name = "NRValorAnoAnterior", columnDefinition = "numeric(15,2)")
    private BigDecimal nrValorAnoAnterior;

    @Digits(integer = 15, fraction = 2)
    @Column(name = "NRValorAnoCorrente", columnDefinition = "numeric(15,2)")
    private BigDecimal nrValorAnoCorrente;

    @Digits(integer = 15, fraction = 2)
    @Column(name = "NRValorProximoAno", columnDefinition = "numeric(15,2)")
    private BigDecimal nrValorProximoAno;

}

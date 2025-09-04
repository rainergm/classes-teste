package br.gov.mctic.sepin.batch.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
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
import javax.validation.constraints.Digits;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "TBDadoEconomicoProduto", schema = "SEPIN")
@NoArgsConstructor
@AllArgsConstructor
public class DadoEconomicoProduto {

    @Id
    @Column(name = "IDDadoEconomicoProduto", nullable = false, columnDefinition = "int")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @JsonIgnore
    @JoinColumn(name = "IDProduto", nullable = false, columnDefinition = "int")
    @ManyToOne(fetch = FetchType.LAZY)
    private DadosBasicosProduto dadosBasicosProduto;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CDTipoDadoEconomicoProduto", nullable = false, columnDefinition = "int")
    private TipoDadoEconomicoProduto tipoDadoEconomicoProduto;

    @NotNull
    @Digits(integer = 15, fraction = 2)
    @Column(name = "NRValorAnoAnterior", nullable = false, columnDefinition = "numeric(15,2)")
    private BigDecimal valorAnoAnterior;

    @NotNull
    @Digits(integer = 15, fraction = 2)
    @Column(name = "NRValorAnoCorrente", nullable = false, columnDefinition = "numeric(15,2)")
    private BigDecimal valorAnoCorrente;

    @NotNull
    @Digits(integer = 15, fraction = 2)
    @Column(name = "NRValorProximoAno", nullable = false, columnDefinition = "numeric(15,2)")
    private BigDecimal valorProximoAno;

    public DadoEconomicoProduto(DadoEconomicoProduto other) {
        this.dadosBasicosProduto = other.dadosBasicosProduto;
        this.tipoDadoEconomicoProduto = other.tipoDadoEconomicoProduto;
        this.valorAnoAnterior = other.valorAnoAnterior;
        this.valorAnoCorrente = other.valorAnoCorrente;
        this.valorProximoAno = other.valorProximoAno;
    }
}

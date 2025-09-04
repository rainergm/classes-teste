package br.gov.mctic.sepin.batch.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Getter
@Setter
@Entity
@Table(name = "TBEnquadramentoFiscalProduto", schema = "SEPIN")
@NoArgsConstructor
public class EnquadramentoFiscalProduto {

    @Id
    @Column(name = "IDEnquadramentoFiscalProduto", nullable = false, columnDefinition = "int")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDPosicaoNCM", nullable = false, columnDefinition = "int")
    private PosicaoNcm posicaoNcm;

    @NotNull
    @Size(max = 300)
    @Column(name = "NcmIndicadoEmpresa", columnDefinition = "varchar(300)", nullable = false)
    private String ncmIndicado;

    @NotNull
    @Column(name = "Descricao4", columnDefinition = "varchar(500)", nullable = false)
    private String descricao4;

    @NotNull
    @Column(name = "Descricao6", columnDefinition = "varchar(500)", nullable = false)
    private String descricao6;

    @NotNull
    @Column(name = "Descricao8", columnDefinition = "varchar(500)", nullable = false)
    private String descricao8;

    @NotNull
    @Column(name = "DSNCMIndicadaIdenticaDecreto", columnDefinition = "varchar(300)", nullable = false)
    private String ncmNivelDecreto;

    @Column(name = "NOSolucaoConsulta", columnDefinition = "varchar(300)")
    private String solucaoConsulta;

    @Column(name = "NOOutrosDocumentos", columnDefinition = "varchar(300)")
    private String outrosDocumentos;

    @OneToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    @JoinColumn(name = "IDProduto", referencedColumnName = "IDDadosBasicosProduto", updatable = false)
    private DadosBasicosProduto dadosBasicosProduto;

    public EnquadramentoFiscalProduto(EnquadramentoFiscalProduto other) {
        this.posicaoNcm = other.posicaoNcm;
        this.ncmIndicado = other.ncmIndicado;
        this.descricao4 = other.descricao4;
        this.descricao6 = other.descricao6;
        this.descricao8 = other.descricao8;
        this.ncmNivelDecreto = other.ncmNivelDecreto;
        this.solucaoConsulta = other.solucaoConsulta;
        this.outrosDocumentos = other.outrosDocumentos;
        this.dadosBasicosProduto = other.dadosBasicosProduto;
    }
}

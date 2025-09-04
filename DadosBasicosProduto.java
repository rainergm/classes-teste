package br.gov.mctic.sepin.batch.model.entity;


import br.gov.mctic.sepin.batch.model.enums.TipoOrigemEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "TBDadosBasicosProduto", schema = "SEPIN")
public class DadosBasicosProduto {

    @Id
    @Column(name = "IDDadosBasicosProduto", nullable = false, columnDefinition = "int")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "IDPleito", nullable = false, columnDefinition = "int")
    private Integer idPleito;

    @NotBlank
    @Size(max = 1000)
    @Column(name = "NOProduto", nullable = false, columnDefinition = "varchar(1000)")
    private String nome;

    @NotNull
    @Column(name = "DSCaracteristicaTecnica", nullable = false, columnDefinition = "varchar(max)")
    private String caracteristicaTecnica;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDSegmento", referencedColumnName = "IDSegmento", nullable = false)
    private SegmentoProduto segmentoProduto;

    @NotNull
    @Column(name = "ICIntermediarioIncisoIII", nullable = false, columnDefinition = "bit")
    private Boolean isIntermediarioIncisoIII;

    @Column(name = "TecnacProduto", columnDefinition = "varchar(100)")
    private String tecnacProduto;

    @NotNull
    @Column(name = "ICPatenteado", nullable = false, columnDefinition = "bit")
    private Boolean isPatenteado;

    @NotNull
    @Enumerated(EnumType.ORDINAL)
    @Column(name = "TPOrigemTecnologia", nullable = false, columnDefinition = "smallint")
    private TipoOrigemEnum origemTecnologia;

    @Column(name = "ICFabricacaoContratoManufatura", columnDefinition = "bit")
    private Boolean fabricacaoContratoManufatura;

    @Column(name = "DSMotivoIndeferimento", columnDefinition = "varchar(40)")
    private String dsMotivoIndeferimento;

    @Column(name = "DSJustificativaEnquadramento", columnDefinition = "varchar(1000)")
    private String justificativa;

    @Column(name = "DSInformacaoControladaDispositivo", columnDefinition = "varchar(255)")
    private String dsInfoDispositivo;

    @Column(name = "ICExcecao", columnDefinition = "bit", nullable = false)
    private Boolean isExcecao;

    @Size(max = 100)
    @Column(name = "NODetentorTecnologia", columnDefinition = "varchar(100)")
    private String nomeDetentorTecnologia;

    @Column(name = "IDPessoaJuridicaUnico", nullable = false, columnDefinition = "int")
    private Integer idPessoaJuridicaUnico;

    @Column(name = "DTCadastro", updatable = false, columnDefinition = "datetime")
    private LocalDateTime dataCadastro;

    @Column(name = "IDPessoa", columnDefinition = "int")
    private Integer idPessoaJuridicaMomento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDPessoa", referencedColumnName = "IDPessoa", insertable = false, updatable = false)
    private PessoaJuridicaView empresa;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CDTipoMotivoReprovacao", referencedColumnName = "CDTipoMotivoReprovacao")
    private TipoMotivoReprovacao tipoMotivoReprovacao;

    @NotNull
    @Column(name = "ICCancelado", nullable = false, columnDefinition = "bit")
    private Boolean cancelado;

    @Column(name = "ICApto", nullable = false, columnDefinition = "bit")
    private Boolean apto;

    @Column(name = "DTApto", columnDefinition = "datetime")
    private LocalDateTime dataApto;

    @Column(name = "ICProprietariaTecnologia", columnDefinition = "bit")
    private Boolean isProprietariaTecnologia;

    @Column(name = "ICInvestimentoPdiContratoAssuncao", columnDefinition = "bit")
    private Boolean isInvestimentoPdiContratoAssuncao;

    @Column(name = "ICAprovado", columnDefinition = "bit")
    private Boolean isAprovado;

    @Column(name = "ICComercializadoAcessorios", columnDefinition = "bit")
    private Boolean icComercializadoAcessorios;

    @Column(name = "DSComercializadoAcessorios", columnDefinition = "varchar(4000)")
    private String dsComercializadoAcessorios;

    @Column(name = "IDDadosBasicosProdutoPai", columnDefinition = "int")
    private Integer dadosBasicosProdutoPai;

    public DadosBasicosProduto(Integer id){
        this.id = id;
    }
}

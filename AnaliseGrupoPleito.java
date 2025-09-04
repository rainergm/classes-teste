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
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "TBAnaliseGrupoPleito", schema = "SEPIN")
public class AnaliseGrupoPleito {

    @Id
    @Column(name = "IDAnaliseGrupoPleito", nullable = false, columnDefinition = "int")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDPleito", nullable = false, columnDefinition = "int")
    private Pleito pleito;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CDTipoGrupoInformacaoProduto", nullable = false, columnDefinition = "int")
    private TipoAnaliseGrupoPleito tipoAnaliseGrupoPleito;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDAnexoOutrasInformacoes", columnDefinition = "int")
    private AnexoOutrasInformacoes anexoOutrasInformacoes;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDFaturamentoInvestimentos", columnDefinition = "int")
    private FaturamentoInvestimentos faturamentoInvestimentos;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDDeclaracaoLegal", columnDefinition = "int")
    private DeclaracaoLegal declaracaoLegal;

    @NotNull
    @Column(name = "ICAprovado", nullable = false, columnDefinition = "bit")
    private Boolean aprovado;

    @Column(name = "DSJustificativa", columnDefinition = "varchar(4000)")
    private String justificativa;

    @Column(name = "DSRespostaJustificativa", columnDefinition = "varchar(4000)")
    private String respostaJustificativa;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDSituacaoPleito", columnDefinition = "int")
    private SituacaoPleito situacaoPleito;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDSituacaoPleitoResposta", columnDefinition = "int")
    private SituacaoPleito situacaoResposta;

    @Column(name = "DTRespostaExigencia", columnDefinition = "datetime")
    private LocalDateTime dtRespostaExigencia;

    @Column(name = "DTExigencia", columnDefinition = "datetime")
    private LocalDateTime dtExigencia;

    @Column(name = "ICAnaliseFinalizada", columnDefinition = "bit")
    private Boolean icAnaliseFinalizada;
}

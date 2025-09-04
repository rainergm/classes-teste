package br.gov.mctic.sepin.batch.model.entity;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import lombok.AllArgsConstructor;
import lombok.Builder;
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
import java.time.LocalDateTime;

@Entity
@Table(name = "TBSituacaoPleitoDadosGerais", schema = "SEPIN")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SituacaoPleitoDadosGerais {

    @Id
    @Column(name = "IDSituacaoPleitoDadosGerais", nullable = false, columnDefinition = "int")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDPleito", nullable = false, columnDefinition = "int")
    private Pleito pleito;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CDTipoSituacaoPleitoDadosGeraisInterno", referencedColumnName = "CDTipoSituacaoPleito", columnDefinition = "int")
    private TipoSituacaoPleito tipoSituacaoPleitoDadosGeraisInterno;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CDTipoSituacaoPleitoDadosGeraisExterno", referencedColumnName = "CDTipoSituacaoPleito", columnDefinition = "int")
    private TipoSituacaoPleito tipoSituacaoPleitoDadosGeraisExterno;

    @Column(name = "DTInicioSituacao", nullable = false, columnDefinition = "datetime")
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    private LocalDateTime dataInicioSituacao;

    @Column(name = "DTFimSituacao", columnDefinition = "datetime")
    @JsonDeserialize(using = LocalDateTimeDeserializer.class)
    private LocalDateTime dataFimSituacao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDMomentoPessoa", columnDefinition = "int")
    private PessoaFisicaView responsavel;
}

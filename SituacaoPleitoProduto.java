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
@Table(name = "TBSituacaoPleitoProduto", schema = "SEPIN")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SituacaoPleitoProduto {

    @Id
    @Column(name = "IDSituacaoPleitoProduto", nullable = false, columnDefinition = "int")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDDadosBasicosProduto", nullable = false, columnDefinition = "int")
    private DadosBasicosProduto dadosBasicosProduto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CDTipoSituacaoPleitoProdutoInterno", columnDefinition = "int")
    private TipoSituacaoPleito tipoSituacaoPleitoProdutoInterno;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CDTipoSituacaoPleitoProdutoExterno", columnDefinition = "int")
    private TipoSituacaoPleito tipoSituacaoPleitoProdutoExterno;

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

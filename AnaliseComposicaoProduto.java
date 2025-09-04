package br.gov.mctic.sepin.batch.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "TBAnaliseComposicaoProduto", schema = "SEPIN")
public class AnaliseComposicaoProduto {

    @Id
    @Column(name = "IDAnaliseComposicaoProduto", nullable = false, columnDefinition = "int")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDProduto", nullable = false, columnDefinition = "int")
    private ModeloProduto modeloProduto;

    @NotNull
    @Column(name = "ICAprovado", nullable = false, columnDefinition = "bit")
    private Boolean aprovado;

    @Column(name = "DSJustificativaExigencia", columnDefinition = "varchar(4000)")
    private String dsJustificativaExigencia;

    @NotNull
    @Column(name = "DTCadastroExigencia", columnDefinition = "datetime", nullable = false)
    private LocalDateTime dataCadastroExigencia;

    @Column(name = "DTRespostaExigencia", columnDefinition = "datetime", nullable = false)
    private LocalDateTime dataRespostaExigencia;

    @Column(name = "DSRespostaPleiteante", columnDefinition = "varchar(4000)")
    private String dsRespostaPleiteante;

    @NotNull
    @Column(name = "TPExigencia", nullable = false, columnDefinition = "smallint")
    private Short tipoExigencia;

    @Column(name = "ICAnaliseFinalizada", columnDefinition = "bit")
    private Boolean icAnaliseFinalizada;
}

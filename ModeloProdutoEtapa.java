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

@Getter
@Setter
@Entity
@Table(name = "TBModeloProdutoEtapa", schema = "SEPIN")
@NoArgsConstructor
public class ModeloProdutoEtapa {

    @Id
    @Column(name = "IDModeloProdutoEtapa", nullable = false, columnDefinition = "int")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDModeloProduto", columnDefinition = "int", updatable = false)
    private ModeloProduto modelo;


    @Column(name = "PrevisaoQtdProduzida", columnDefinition = "int")
    private Integer previsaoQtdProduzida;

    @Column(name = "ObservacoesPPBModelo", columnDefinition = "varchar(4000)")
    private String observacao;

    public ModeloProdutoEtapa(ModeloProdutoEtapa other) {
        this.modelo = other.modelo;
        this.previsaoQtdProduzida = other.previsaoQtdProduzida;
        this.observacao = other.observacao;
    }
}

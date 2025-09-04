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
import javax.persistence.Table;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Getter
@Setter
@Entity
@Table(name = "TBModeloProduto", schema = "SEPIN")
@NoArgsConstructor
public class ModeloProduto {

    @Id
    @Column(name = "IDModeloProduto", nullable = false, columnDefinition = "int")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @JsonIgnore
    @JoinColumn(name = "IDProduto", nullable = false, columnDefinition = "int")
    @ManyToOne(fetch = FetchType.LAZY)
    private DadosBasicosProduto dadosBasicosProduto;

    @NotEmpty
    @Size(max = 100)
    @Column(name = "NOModelo", nullable = false, columnDefinition = "varchar(100)")
    private String nome;

    @Column(name =  "DSTecnica", nullable = false, columnDefinition = "varchar(4000)")
    private String descricaoTecnica;

    public ModeloProduto(ModeloProduto other) {
        this.dadosBasicosProduto = other.dadosBasicosProduto;
        this.nome = other.nome;
        this.descricaoTecnica = other.descricaoTecnica;
    }
}

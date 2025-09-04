package br.gov.mctic.sepin.batch.model.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

@Getter
@Setter
@Entity
@Table(name = "TBTipoAnaliseGrupoPleito", schema = "SEPIN")
@NoArgsConstructor
@AllArgsConstructor
public class TipoAnaliseGrupoPleito {

    @Id
    @Column(name = "CDTipoGrupoInformacaoProduto", nullable = false, columnDefinition = "int")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @Column(name = "NOTipoGrupoInformacaoProduto", nullable = false, columnDefinition = "varchar(100)")
    private String descricao;

    public TipoAnaliseGrupoPleito(Integer id) {
        this.id = id;
    }
}

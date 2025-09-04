package br.gov.mctic.sepin.batch.model.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

@Entity
@Table(name = "TBTipoMotivoReprovacao", schema = "SEPIN")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TipoMotivoReprovacao {

    @Id
    @Column(name = "CDTipoMotivoReprovacao", nullable = false, columnDefinition = "int")
    private Integer id;

    @NotNull
    @Column(name = "NOTipoMotivoReprovacao", nullable = false, columnDefinition = "varchar(200)")
    private String noTipoMotivoReprovacao;

    @NotNull
    @Column(name = "DSEnquadramento", nullable = false, columnDefinition = "varchar(200)")
    private String dsEnquadramento;

    public TipoMotivoReprovacao(Integer id) {
        this.id = id;
    }
}

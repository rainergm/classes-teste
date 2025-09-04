package br.gov.mctic.sepin.batch.model.entity;


import lombok.Getter;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.List;


@Getter
@Setter
@Entity
@Table(name = "TBPosicaoNCM", schema = "SEPIN")
public class PosicaoNcm {

    @Id
    @Column(name = "IDPosicaoNCM", nullable = false, columnDefinition = "int")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Size(max = 50)
    @Column(name = "NRPosicaoNCM", columnDefinition = "varchar(50)")
    private String numero;

    @Size(max = 1000)
    @Column(name = "DSPosicaoNCM", columnDefinition = "varchar(1000)")
    private String descricao;

    @NotNull
    @Column(name = "ICAtivo", nullable = false, columnDefinition = "bit")
    private Boolean ativo;

    @OneToMany(mappedBy = "posicaoNcm", fetch = FetchType.LAZY)
    private List<EnquadramentoFiscalProduto> enquadramento;
}

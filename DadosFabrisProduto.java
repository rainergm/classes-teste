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
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "TBDadosFabrisProduto", schema = "SEPIN")
@NoArgsConstructor
public class DadosFabrisProduto {

    @Id
    @Column(name = "IDDadosFabrisProduto", nullable = false, columnDefinition = "int")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @Column(name = "DTInicioFabricacao", nullable = false, columnDefinition = "datetime")
    private LocalDate dataInicioFabricacao;

    @NotNull
    @Column(name = "DSInstalacaoFabril", nullable = false, columnDefinition = "varchar(max)")
    private String instalacaoFabril;

    @NotNull
    @Column(name = "DSEquipamentosProducao", nullable = false, columnDefinition = "varchar(max)")
    private String dsProcessoFabril;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDGrupoPortaria", referencedColumnName = "IDGrupoPortaria")
    private GrupoPortaria grupoPortaria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDPortaria", referencedColumnName = "IDPortaria")
    private Portaria portaria;

    @OneToOne(fetch = FetchType.LAZY)
    @JsonIgnore
    @JoinColumn(name = "IDProduto", referencedColumnName = "IDDadosBasicosProduto", updatable = false)
    private DadosBasicosProduto dadosBasicosProduto;
}

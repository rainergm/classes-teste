package br.gov.mctic.sepin.batch.model.entity;

import lombok.Getter;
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
@Table(name = "TBDeclaracaoLegal", schema = "SEPIN")
public class DeclaracaoLegal {

    @Id
    @Column(name = "IDDeclaracaoLegal", nullable = false, columnDefinition = "int")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull
    @Column(name = "IDPleito", nullable = false, columnDefinition = "int")
    private Integer idPleito;

    @Column(name = "ICEnvioUltimoRDA", columnDefinition = "bit")
    private Boolean icEnvioUltimoRda;

    @Column(name = "ICCumprePPB", columnDefinition = "bit")
    private Boolean icCumprePpb;

    @Column(name = "ICCumpreInvestimentoPDI", columnDefinition = "bit")
    private Boolean icCumpreInvestimentoPDI;

    @Column(name = "ICPossuiCertidaoNegativaTributoFederal", columnDefinition = "bit")
    private Boolean icPossuiCertidaoNegativaTributoFederal;

    @Column(name = "ICPossuiCertidaoNegativaFGTS", columnDefinition = "bit")
    private Boolean icPossuiCertidaoNegativaFgts;

    @Column(name = "ICPossuiCertidaoNegativaCADIN", columnDefinition = "bit")
    private Boolean icPossuiCertidaoNegativaCadin;

    @Column(name = "ICImplantouProgramaQualidade", columnDefinition = "bit")
    private Boolean icImplantouProgramaQualidade;

    @Column(name = "ICImplantouProgramaDistribuicaoLucros", columnDefinition = "bit")
    private Boolean icImplantouProgramaDistribuicaoLucros;

    @Column(name = "ICProdudosClassificadosNCM", columnDefinition = "bit")
    private Boolean icProdudosClassificadosNCM;

    @Column(name = "ICProdudoBemIntermediario", columnDefinition = "bit")
    private Boolean icProdudoBemIntermediario;

    @Column(name = "DSObservacaoSistemaQualidade", columnDefinition = "varchar(4000)")
    private String observacaoSistemaQualidade;

    @Column(name = "DSObservacaoPPLR", columnDefinition = "varchar(4000)")
    private String observacaoPplr;

}

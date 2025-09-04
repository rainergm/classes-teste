package br.gov.mctic.sepin.batch.model.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;


@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "TBSegmentoProduto", schema = "SEPIN")
public class SegmentoProduto {

    @Id
    @Column(name = "IDSegmento", nullable = false, columnDefinition = "int")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idSegmento;

    @NotBlank
    @Column(name = "DSSegmento", nullable = false, columnDefinition = "varchar(25)")
    private String dsSegmento;
}

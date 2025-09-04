package br.gov.mctic.sepin.batch.model.entity;


import lombok.Getter;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;


@Getter
@Setter
@Entity
@Table(name = "TBTipoPortaria", schema = "SEPIN")
public class TipoPortaria {

    @Id
    @Column(name = "IDTipoPortaria", nullable = false, columnDefinition = "int")
    private Integer id;

    @Column(name = "NOTipoPortaria", nullable = false, columnDefinition = "varchar(50)")
    private String nome;

}

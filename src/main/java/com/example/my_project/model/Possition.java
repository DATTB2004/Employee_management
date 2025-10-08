package com.example.my_project.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "possitions")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Possition {
    @Id
    @Column(name = "id_possition")
    private Long idPossition;

    @Column(name = "possition_name")
    private String possitionName;

    @Column(name = "possition_code")
    private String possitionCode;
}

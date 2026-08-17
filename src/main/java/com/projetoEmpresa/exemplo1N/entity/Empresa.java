package com.projetoEmpresa.exemplo1N.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table (name = "tb_empresa")
@NoArgsConstructor
@Data
public class Empresa {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "id_empresa", nullable = false, unique = true)
    private Long id;

    @Column (name = "nome_ empresa", nullable = false, unique = true, length = 100)
    private String nome;

    @Column (name = "cnpj_empresa", nullable = false, unique = true, length = 14)
    private String cnpj;

    @Column (name = "ramo_empresa", nullable = false, length = 100)
    private String ramo;

}

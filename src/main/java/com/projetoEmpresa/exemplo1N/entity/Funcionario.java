package com.projetoEmpresa.exemplo1N.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table (name = "tb_funcionario")
@NoArgsConstructor
@Data
public class Funcionario {
    
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "id_funcionario", nullable = false, unique = true)
    private Long id_funcionario;

    @Column (name = "nome_funcionario", nullable = false, length = 100)
    private String nome_funcionario;

    @Column (name = "cargo_funcionario", nullable = false, length = 100)
    private String cargo_funcionario;

    @Column (name = "salario_funcionario", nullable = false, length = 100)
    private double salario_funcionario;

   @ManyToOne
   @JoinColumn(name = "empresa_id", nullable = false)
   private Empresa empresa_id;


    public Funcionario(String cargo_funcionario,
         Empresa empresa_id, 
         Long id_funcionario,
         String nome_funcionario, 
         double salario_funcionario) {
        this.cargo_funcionario = cargo_funcionario;
        this.empresa_id = empresa_id;
        this.id_funcionario = id_funcionario;
        this.nome_funcionario = nome_funcionario;
        this.salario_funcionario = salario_funcionario;
    }

   
}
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
@Table (name = "tb_produto")
@NoArgsConstructor
@Data
public class Produto {
    
    @Id
    @GeneratedValue (strategy= GenerationType.IDENTITY)
    @Column (name = "id_produto", nullable = false, unique = true)
    private Long id_produto;
    
    @Column (name = "nome_produto", nullable = false, length = 80)
    private String nome_produto;

    @Column (name = "preco_produto", nullable = false)
    private double preco_produto;

    @ManyToOne
    @JoinColumn (name = "empresa_id", nullable = false)
    private Empresa empresa_id;

    public Produto(String nome_produto, double preco_produto, Empresa empresa_id, Long id_produto) {
        this.nome_produto = nome_produto;
        this.preco_produto = preco_produto;
        this.empresa_id = empresa_id;
        this.id_produto = id_produto;
    }

}
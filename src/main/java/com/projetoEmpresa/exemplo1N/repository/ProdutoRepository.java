package com.projetoEmpresa.exemplo1N.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoEmpresa.exemplo1N.entity.Produto;

public interface ProdutoRepository extends JpaRepository <Produto, Long>{
    
}
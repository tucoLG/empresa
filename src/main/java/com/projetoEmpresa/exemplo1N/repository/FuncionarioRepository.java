package com.projetoEmpresa.exemplo1N.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoEmpresa.exemplo1N.entity.Funcionario;


public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {
    
   
}
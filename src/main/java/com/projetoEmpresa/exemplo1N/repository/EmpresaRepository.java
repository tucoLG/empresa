package com.projetoEmpresa.exemplo1N.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoEmpresa.exemplo1N.entity.Empresa;


public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
     boolean existsByNome (String nome);
}
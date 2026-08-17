package com.projetoEmpresa.exemplo1N.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoEmpresa.exemplo1N.entity.Funcionario;
import com.projetoEmpresa.exemplo1N.repository.FuncionarioRepository;

import jakarta.transaction.Transactional;

@Service
public class FuncionarioService {
    
    private final FuncionarioRepository funcionarioRepository;

    public FuncionarioService (FuncionarioRepository funcionarioRepository) {
        this.funcionarioRepository = funcionarioRepository;
    }

    public List <Funcionario> listarFuncionario() {
        return funcionarioRepository.findAll();
    }

    public Funcionario cadastrarFuncionario (Funcionario funcionario) {
        return funcionarioRepository.save(funcionario);
    }

    public Optional <Funcionario> buscarFuncionarioPorId (long id) {
        return funcionarioRepository.findById(id);
    }

    public void deletarFuncionario (Long id) {
        Funcionario funcionario = buscarFuncionarioPorId(id)
        .orElseThrow(() -> new IllegalArgumentException("Funcionario não encontrado"));
        funcionarioRepository.delete(funcionario);
    }


    @Transactional
    public void alterarFuncionario (Long id, Funcionario funcionarioAtualizado) {
        Funcionario funcionario = buscarFuncionarioPorId(id)
        .orElseThrow(() -> new IllegalArgumentException("Funcionario não encontrado"));

        funcionario.setNome_funcionario(funcionarioAtualizado.getNome_funcionario());
        funcionario.setCargo_funcionario(funcionarioAtualizado.getCargo_funcionario());
        funcionario.setSalario_funcionario(funcionarioAtualizado.getSalario_funcionario());
        funcionario.setEmpresa_id(funcionarioAtualizado.getEmpresa_id());

    }
}

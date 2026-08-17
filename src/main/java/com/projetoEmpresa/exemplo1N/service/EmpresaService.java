package com.projetoEmpresa.exemplo1N.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoEmpresa.exemplo1N.entity.Empresa;
import com.projetoEmpresa.exemplo1N.repository.EmpresaRepository;

@Service
public class EmpresaService {

    private final EmpresaRepository empresaRepository;

    public EmpresaService (EmpresaRepository empresaRepository) {
        this.empresaRepository = empresaRepository;
    }

    public List <Empresa> listarEmpresas() {
        return empresaRepository.findAll();
    }

    public Empresa cadastrarEmpresa (Empresa empresa) {
        if (empresaRepository.existsByNome(empresa.getNome())) {
            throw new IllegalArgumentException ("Empresa já cadastrada");
        }
        return empresaRepository.save(empresa);
    }

    public Empresa editarEmpresa (long id, Empresa empresaAtualizada) {
        Optional <Empresa> empresaCadastrada = empresaRepository.findById(id);

        if (empresaCadastrada.isPresent()) {

            Empresa empresa = empresaCadastrada.get();
        
            empresa.setNome(empresaAtualizada.getNome());
            empresa.setCnpj(empresaAtualizada.getCnpj());
            empresa.setRamo(empresaAtualizada.getRamo());
        }
        
        return null;
    }

    public Optional <Empresa> buscarEmpresaPorId (long id) {
        return empresaRepository.findById(id);
    }

    public void deletarEmpresa (Long id) {
        Empresa empresa = buscarEmpresaPorId(id)
        .orElseThrow(() -> new IllegalArgumentException("Empresa não encontrada"));
        empresaRepository.delete(empresa);
    }
}

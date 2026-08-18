package com.projetoEmpresa.exemplo1N.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoEmpresa.exemplo1N.entity.Produto;
import com.projetoEmpresa.exemplo1N.repository.ProdutoRepository;

import jakarta.transaction.Transactional;

@Service
public class ProdutoService {
    
    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public List <Produto> listarProdutos() {
        return produtoRepository.findAll();
    }

    public Produto cadastrarProduto (Produto produto) {
        return produtoRepository.save(produto);
    }

    public void deletarProduto (Long id) {
        Produto produto = produtoRepository.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Produto com id " + id + " não encontrado"));
        produtoRepository.delete(produto);
    }

    public Optional <Produto> buscarProdutoPorId (long id) {
        return produtoRepository.findById(id);
    }

    @Transactional
    public void alterarProduto (Long id, Produto produtoAtualizado) {
        Produto produto = buscarProdutoPorId(id)
        .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado"));

        produto.setNome_produto(produtoAtualizado.getNome_produto());
        produto.setPreco_produto(produtoAtualizado.getPreco_produto());
        produto.setEmpresa_id(produtoAtualizado.getEmpresa_id());
    }
}
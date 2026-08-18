package com.projetoEmpresa.exemplo1N.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.projetoEmpresa.exemplo1N.entity.Produto;
import com.projetoEmpresa.exemplo1N.service.EmpresaService;
import com.projetoEmpresa.exemplo1N.service.ProdutoService;

@RequestMapping ("/produtoCTR")
@Controller
public class ProdutoController {
    
    private final ProdutoService produtoService;
    private final EmpresaService empresaService;

    public ProdutoController (ProdutoService produtoService, EmpresaService empresaService) {
        this.produtoService = produtoService;
        this.empresaService = empresaService;
    }

    @GetMapping ("/listarProduto")
    public String listarProduto (Model model) {
        model.addAttribute("dadosProdutos", produtoService.listarProdutos());
        return "listarProduto";
    }

    @GetMapping ("/formCadastro")
    public String formCadastro (Model model) {
        model.addAttribute("produto", new Produto());
        model.addAttribute("dadosEmpresas", empresaService.listarEmpresas());
        return "cadastrarProduto";
    }

    @PostMapping ("salvarProduto")
    public String cadastrarProduto (@ModelAttribute Produto produto) {
        if (produto.getId_produto() != null) {
            produtoService.alterarProduto(produto.getId_produto(), produto);
        }
        else {
            produtoService.cadastrarProduto(produto);
        }
        produtoService.cadastrarProduto(produto);
        return "redirect:/produtoCTR/listarProduto";
        }

    
    @GetMapping ("/editarProduto/{id}")
    public String atualizarProduto (@PathVariable Long id, Model model) {
        Produto produtoExistente = produtoService.buscarProdutoPorId(id)
        .orElseThrow(() -> new IllegalArgumentException("Produto com id : "+ id +" não encontrado"));

        model.addAttribute("produto", produtoExistente);
        model.addAttribute("dadosEmpresas", empresaService.listarEmpresas());

        return "cadastrarProduto";
    }

    @GetMapping ("/deletarProduto/{id}")
    public String excluirProduto (@PathVariable Long id) {
        produtoService.deletarProduto(id);
        return "redirect:/produtoCTR/listarProduto";
    }
} 

package com.projetoEmpresa.exemplo1N.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.projetoEmpresa.exemplo1N.entity.Funcionario;
import com.projetoEmpresa.exemplo1N.service.EmpresaService;
import com.projetoEmpresa.exemplo1N.service.FuncionarioService;

@Controller
@RequestMapping ("/funcionarioCTR")
public class FuncionarioController {
    
    private final FuncionarioService funcionarioService;
    private final EmpresaService empresaService;

    public FuncionarioController (FuncionarioService funcionarioService, EmpresaService empresaService) {
        this.funcionarioService = funcionarioService;
        this.empresaService = empresaService;
    }

    @GetMapping ("/listarFuncionario")
    public String listarFuncionario (Model model) {
        model.addAttribute("dadosFuncionarios", funcionarioService.listarFuncionario());
        return "listarFuncionario";
    }
    
    @GetMapping ("/formCadastro")
    public String formCadastro (Model model) {
        model.addAttribute("funcionario", new Funcionario());
        model.addAttribute("dadosEmpresas", empresaService.listarEmpresas());
        return "cadastrarFuncionario";
    }

    @PostMapping ("/salvarFuncionario")
    public String cadastrarFuncionario (@ModelAttribute Funcionario funcionario) {
        if (funcionario.getId_funcionario() != null) {
            funcionarioService.alterarFuncionario(funcionario.getId_funcionario(), funcionario);
        }
        else {
            funcionarioService.cadastrarFuncionario(funcionario);
        }
        funcionarioService.cadastrarFuncionario(funcionario);
            return "redirect:/funcionarioCTR/listarFuncionario";
        }
    
    @GetMapping ("/editarFuncionario/{id}")
    public String atualizarFuncionario (@PathVariable Long id, Model model) {

        Funcionario funcionarioExistente = funcionarioService.buscarFuncionarioPorId(id)
        .orElseThrow(() -> new IllegalArgumentException(
            "Funcionario não encontrado, com o id: " + id
        ));

        model.addAttribute("funcionario" ,funcionarioExistente);
        model.addAttribute("dadosEmpresas",empresaService.listarEmpresas());

        return "cadastrarFuncionario";

    }

    @GetMapping ("/deletarFuncionario/{id}")
    public String excluirFuncionario (@PathVariable Long id) {
        funcionarioService.deletarFuncionario(id);
        return "redirect:/funcionarioCTR/listarFuncionario";
    }
        
        
    }



package com.projetoEmpresa.exemplo1N.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.projetoEmpresa.exemplo1N.entity.Empresa;
import com.projetoEmpresa.exemplo1N.service.EmpresaService;

@Controller
@RequestMapping("/empresaCTR")
public class EmpresaController {
    
    private final EmpresaService empresaService;

    public EmpresaController (EmpresaService empresaService) {
        this.empresaService = empresaService;
    }

    @GetMapping ("/listarTodasEmpresas")
    public String listarTodasEmpresas (Model model) {
        model.addAttribute("dadosEmpresas", empresaService.listarEmpresas());
        return "listarEmpresa";
    }

    @GetMapping ("/formCadastro")
    public String formCadastro (Model model) {
        model.addAttribute ("empresa", new Empresa());
        return "cadastrarEmpresa";
    }

    @PostMapping ("/salvarEmpresa")
    public String salvarEmpresa (@ModelAttribute Empresa empresa) {
        empresaService.cadastrarEmpresa(empresa);
        return "redirect:/empresaCTR/listarTodasEmpresas";
    }

    

    @GetMapping ("/editar/{id}")
    public String formEditar (@PathVariable ("id") Long id, Model model) {
        Empresa empresaExistente = empresaService.buscarEmpresaPorId(id)
        .orElseThrow(() -> new IllegalArgumentException("Empresa não encontrada, com o id:"+ id));
        model.addAttribute("empresa", empresaExistente);

        return "cadastrarEmpresa";
    }

}
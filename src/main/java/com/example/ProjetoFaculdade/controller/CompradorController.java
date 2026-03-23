package com.example.ProjetoFaculdade.controller;

import com.example.ProjetoFaculdade.Service.CompradorService;
import com.example.ProjetoFaculdade.model.Comprador;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comprador")
public class CompradorController {

    public final CompradorService compradorService;

    public CompradorController(CompradorService compradorService) {
        this.compradorService = compradorService;
    }

    @PostMapping
    public Comprador criar(@RequestBody Comprador comprador){
        return compradorService.salvar(comprador);
    }

    @GetMapping
    public List<Comprador> listar(Comprador comprador){return compradorService.listar();}

    @GetMapping("/{id}")
    public Comprador buscar(@PathVariable Long id){
        return compradorService.buscar(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
         compradorService.deletar(id);
    }

    @PutMapping("/{id}")
    public Comprador modificar(@RequestBody Comprador comprador){return compradorService.modificar(comprador);}


}

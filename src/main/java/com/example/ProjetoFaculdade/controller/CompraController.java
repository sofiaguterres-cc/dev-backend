package com.example.ProjetoFaculdade.controller;

import com.example.ProjetoFaculdade.Service.CompraService;
import com.example.ProjetoFaculdade.model.Comprador;
import com.example.ProjetoFaculdade.model.Compra;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/compra")
public class CompraController {

    public final CompraService compraService;

    public CompraController(CompraService compraService) {
        this.compraService = compraService;
    }

    @PostMapping
    public Compra criar(@RequestBody Compra compra){
        return compraService.salvar(compra);
    }

    @GetMapping
    public List<Compra> listar(Comprador comprador){return compraService.listar();}

    @GetMapping("/{id}")
    public Compra buscar(@PathVariable Long id){
        return compraService.buscar(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        compraService.deletar(id);
    }

    @PutMapping("/{id}")
    public Compra modificar(@RequestBody Compra compra){return compraService.modificar(compra);}


}

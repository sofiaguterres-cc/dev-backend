package com.example.ProjetoFaculdade.controller;

import com.example.ProjetoFaculdade.Service.ItemService;
import com.example.ProjetoFaculdade.model.Comprador;
import com.example.ProjetoFaculdade.model.Item;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Item")
public class ItemController {

    public final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @PostMapping
    public Item criar(@RequestBody Item item){
        return itemService.salvar(item);
    }

    @GetMapping
    public List<Item> listar(Comprador comprador){return itemService.listar();}

    @GetMapping("/{id}")
    public Item buscar(@PathVariable Long id){
        return itemService.buscar(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        itemService.deletar(id);
    }

    @PutMapping("/{id}")
    public Item modificar(@RequestBody Item item){return itemService.modificar(item);}

}

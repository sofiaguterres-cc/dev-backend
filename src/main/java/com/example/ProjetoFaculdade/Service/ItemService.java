package com.example.ProjetoFaculdade.Service;

import com.example.ProjetoFaculdade.model.Comprador;
import com.example.ProjetoFaculdade.model.Item;
import com.example.ProjetoFaculdade.repository.RepositoryItem;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {
    public final RepositoryItem repositoryItem;

    public ItemService(RepositoryItem repositoryItem) {
        this.repositoryItem = repositoryItem;
    }

    public Item salvar(Item item){
        return repositoryItem.save(item);
    }

    public List<Item> listar(){
        return repositoryItem.findAll();
    }

    public Item buscar(Long id){
        return repositoryItem.findById(id).orElse(null);
    }

    public void deletar (Long id){
        repositoryItem.deleteById(id);
    }

    public Item modificar(Item item){return repositoryItem.save(item);}



}

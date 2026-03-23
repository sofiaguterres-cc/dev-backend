package com.example.ProjetoFaculdade.Service;

import com.example.ProjetoFaculdade.model.Comprador;
import com.example.ProjetoFaculdade.model.Compra;
import com.example.ProjetoFaculdade.repository.RepositoryCompra;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompraService {
    public final RepositoryCompra repositoryCompra;

    public CompraService(RepositoryCompra repositoryCompra) {
        this.repositoryCompra = repositoryCompra;
    }

    public Compra salvar(Compra compra){
        return repositoryCompra.save(compra);
    }

    public List<Compra> listar(){
        return repositoryCompra.findAll();
    }

    public Compra buscar(Long id){
        return repositoryCompra.findById(id).orElse(null);
    }

    public void deletar (Long id){
        repositoryCompra.deleteById(id);
    }

    public Compra modificar(Compra compra){return repositoryCompra.save(compra);}

}

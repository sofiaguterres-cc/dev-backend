package com.example.ProjetoFaculdade.Service;

import com.example.ProjetoFaculdade.model.Comprador;
import com.example.ProjetoFaculdade.repository.RepositoryComprador;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompradorService {
    public final RepositoryComprador repositoryComprador;

    public CompradorService(RepositoryComprador repositoryComprador) {
        this.repositoryComprador = repositoryComprador;
    }

    public Comprador salvar(Comprador comprador){
        return repositoryComprador.save(comprador);
    }

    public List<Comprador> listar(){
        return repositoryComprador.findAll();
    }

    public Comprador buscar(Long id){return repositoryComprador.findById(id).orElse(null);}

    public void deletar(Long id){
        repositoryComprador.deleteById(id);
    }

    public Comprador modificar(Comprador comprador){return repositoryComprador.save(comprador);}
}

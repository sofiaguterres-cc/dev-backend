package com.example.ProjetoFaculdade.repository;

import com.example.ProjetoFaculdade.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositoryItem extends JpaRepository<Item, Long> {
}

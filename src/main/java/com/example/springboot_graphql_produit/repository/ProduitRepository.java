package com.example.springboot_graphql_produit.repository;


import com.example.springboot_graphql_produit.model.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
}


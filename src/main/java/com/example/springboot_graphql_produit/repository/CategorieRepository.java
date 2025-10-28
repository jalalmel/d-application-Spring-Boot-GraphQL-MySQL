package com.example.springboot_graphql_produit.repository;



import com.example.springboot_graphql_produit.model.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategorieRepository extends JpaRepository<Categorie, Long> {
}


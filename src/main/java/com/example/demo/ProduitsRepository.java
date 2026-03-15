package com.example.demo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;



public interface ProduitsRepository extends JpaRepository<Produit,Integer>{

	public List<Produit> findByNomContains(String car);

	public List<Produit> findByPrix(Double prix);

	public List<Produit> findByNomContainsAndPrix(String p,Double prix);
	}

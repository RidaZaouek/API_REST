package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;


@Service
public class ProduitService

{



	@Autowired
	// L'injection du ProduitRepository dans ce service
	private ProduitsRepository produitsRepository;


	public List<Produit> getAllProduits()

	{

		return produitsRepository.findAll();

	}

	public Produit getProduitById(int id)

	{

		return produitsRepository.
				findById(id).
				orElseThrow(()->new EntityNotFoundException
						("Produit not found with id : " + id));

	}


	public Produit createProduit(Produit produit)

	{

		return produitsRepository.save(produit);

	}


	public Produit updateProduit(int id,Produit newProduit)

	{

		Produit produit=produitsRepository.
				findById(id).
				orElseThrow(()->new EntityNotFoundException
						("Produit not found with id : " + id));

		produit.setNom(newProduit.getNom());
		produit.setPrix(newProduit.getPrix());

		return produitsRepository.save(produit);

	}

	public void deleteProduit(int id)

	{

		Produit produit=produitsRepository.
				findById(id).
				orElseThrow(()->new EntityNotFoundException
						("Produit not found with id : " + id));

		produitsRepository.delete(produit);



	}


}




/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionMagasin;

import java.util.List;

/**
 *
 * @author azdad
 */

public class Magasin {
    private List<Produit> produits;

    public Magasin(List<Produit> produits) {
        this.produits = produits;
    }
    
    public void ajouterProduit(Produit produit){
        this.produits.add(produit);
    }
    
    public void afficherProduitsDisponibles(){
        System.out.println("--- Produits disponibles ---");
        for(Produit p : produits){
            p.afficherDetails();
            System.out.println("----------------------------");
        }    
    }
    
    public Produit trouverProduitParNom(String nom){
        for(Produit p : produits){
            if(p.getNom().equalsIgnoreCase(nom)){ 
                return p;
            }
        }
        return null;
    }
}

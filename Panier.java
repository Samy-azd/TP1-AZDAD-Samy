/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionMagasin;
import java.util.List;
import java.util.ArrayList; 

/**
 *
 * @author azdad
 */

public class Panier {
    private List<Produit> produits;

    public Panier() {
        this.produits = new ArrayList<>();
    }

    public void ajouterProduit(Produit produit){
        produits.add(produit);
    }
    
    public void supprimerProduit(Produit produit){
        produits.remove(produit);
    }
    
    public void afficherPanier(){
        System.out.println("--- Votre Panier ---");
        if(produits.isEmpty()) {
            System.out.println("Votre panier est vide.");
        } else {
            for(Produit p : produits){
                System.out.println("- " + p.getNom() + " : " + p.getPrix() + " €");
            }
        }
    }
    
    public float calculerTotal(){
        float total = 0;
        for(Produit p : produits){
            total = total + p.getPrix();
        }
        return total;
    }
    
    public List<Produit> getProduits() {
        return produits;
    }
}
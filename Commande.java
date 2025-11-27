/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionMagasin;

/**
 *
 * @author azdad
 */

public class Commande {
    private int idCommande;
    private Client client;
    private Panier produitsCommandes;
    private float total;
    private static int numCommande = 1; 

    public Commande(Client client, Panier produitsCommandes) {
        this.idCommande = numCommande++;
        this.client = client;
        this.produitsCommandes = produitsCommandes;
        this.total = produitsCommandes.calculerTotal();
    }
    
    public void afficherDetailsCommande(){
        System.out.println("=== Détails de la Commande N°" + idCommande + " ===");
        client.afficherDetails();
        produitsCommandes.afficherPanier();
        System.out.println("Total à payer : " + total + " €"); 
    }
}
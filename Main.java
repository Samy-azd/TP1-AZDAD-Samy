/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionMagasin;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author azdad
 */

public class Main {
    
    public static void main(String[] args) {
        Magasin magasin = new Magasin(new ArrayList<>());
        
        Produit p1 = new Produit(1, "Ordinateur", 800.0f, 10);
        Produit p2 = new Produit(2, "Souris", 25.50f, 50);
        Produit p3 = new Produit(3, "Clavier", 45.0f, 30);
        
        magasin.ajouterProduit(p1);
        magasin.ajouterProduit(p2);
        magasin.ajouterProduit(p3);
        
        Client client = new Client(1, "Dupont", "dupont@email.com");
        
        Panier panier = new Panier();
        
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        
        System.out.println("Bienvenue " + client.getNom() + " dans notre magasin !");

        while (running) {
            System.out.println("\n--- MENU MAGASIN ---");
            System.out.println("1. Afficher les produits disponibles");
            System.out.println("2. Ajouter un produit au panier");
            System.out.println("3. Afficher le panier");
            System.out.println("4. Passer la commande");
            System.out.println("5. Quitter");
            System.out.print("Votre choix : ");
            
            int choix = scanner.nextInt();
            scanner.nextLine(); 
            
            switch (choix) {
                case 1:
                    magasin.afficherProduitsDisponibles();
                    break;
                    
                case 2:
                    System.out.print("Entrez le nom du produit à ajouter : ");
                    String nomProduit = scanner.nextLine();
                    
                    Produit produitTrouve = magasin.trouverProduitParNom(nomProduit);
                    
                    if (produitTrouve != null) {
                        panier.ajouterProduit(produitTrouve);
                        System.out.println(produitTrouve.getNom() + " a été ajouté au panier.");
                    } else {
                        System.out.println("Erreur : Produit introuvable.");
                    }
                    break;
                    
                case 3:
                    panier.afficherPanier();
                    System.out.println("Total actuel : " + panier.calculerTotal() + " €");
                    break;
                    
                case 4:
                    if (panier.calculerTotal() > 0) {
                        Commande commande = new Commande(client, panier);
                        commande.afficherDetailsCommande();
                        System.out.println("Merci pour votre achat !");
                        running = false; 
                    } else {
                        System.out.println("Votre panier est vide, impossible de commander.");
                    }
                    break;
                    
                case 5:
                    System.out.println("Au revoir !");
                    running = false;
                    break;
                    
                default:
                    System.out.println("Choix invalide, veuillez réessayer.");
            }
        }
        
        scanner.close();
    }
}
package admoucli;

import java.util.*;
public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        stock stock = new stock();
        stock.ajouterArticle(new element(new article("REF001", "Laptop", 3500.0, 10), 10));
        stock.ajouterArticle(new element(new article("REF002", "Souris", 150.0, 50), 50));
        stock.ajouterArticle(new element(new article("REF003", "Clavier", 300.0, 30), 30));
        stock.ajouterArticle(new element(new article("REF004", "Écran", 1200.0, 15), 15));
        Administrateur gerant = new Administrateur("Boussema", "Sabrine", 40, "12345678", stock);
        while (true) {
            System.out.println("\n========== MENU PRINCIPAL ==========");
            System.out.println("0 : Gérant");
            System.out.println("1 : Client");
            System.out.println("2 : Quitter");
            System.out.print("Choix : ");
            int choix = Integer.parseInt(sc.nextLine());
            if (choix == 2) {
                System.out.println("Au revoir !");
                break;
            }
            if (choix == 0) {
                while (true) {
                    System.out.println("\n===== MENU GÉRANT =====");
                    System.out.println("0 : Ajouter un article au stock");
                    System.out.println("1 : Modifier un article");
                    System.out.println("2 : Supprimer un article");
                    System.out.println("3 : Afficher le stock");
                    System.out.println("4 : Retour au menu principal");
                    System.out.print("Choix : ");
                    int adminChoix = Integer.parseInt(sc.nextLine());
                    switch (adminChoix) {
                        case 0:
                            System.out.print("Référence : "); String ref = sc.nextLine();
                            System.out.print("Nom : "); String nom = sc.nextLine();
                            System.out.print("Prix : "); double prix = Double.parseDouble(sc.nextLine());
                            System.out.print("Quantité : "); int qte = Integer.parseInt(sc.nextLine());
                            gerant.ajouterArticle(ref, nom, prix, qte);
                            System.out.println("Article ajouté au stock.");
                            break;
                        case 1:
                            System.out.print("Référence à modifier : "); ref = sc.nextLine();
                            System.out.print("Nouveau nom : "); nom = sc.nextLine();
                            System.out.print("Nouveau prix : "); prix = Double.parseDouble(sc.nextLine());
                            System.out.print("Nouvelle quantité : "); qte = Integer.parseInt(sc.nextLine());
                            gerant.modifierArticle(ref, nom, prix, qte);
                            System.out.println("Article modifié.");
                            break;
                        case 2:
                            System.out.print("Référence à supprimer : "); ref = sc.nextLine();
                            gerant.supprimerArticle(ref);
                            System.out.println("Article supprimé.");
                            break;
                        case 3:
                            gerant.afficherStock();
                            break;
                        case 4:
                            break;
                    }
                    if (adminChoix == 4) break;
                }
            } else if (choix == 1) {
                System.out.println("Bonjour cher/chère client(e) !");
                while (true) {
                    System.out.println("\n MENU CLIENT ");
                    System.out.println("0 : Ajouter un article au panier");
                    System.out.println("1 : Consulter mon panier");
                    System.out.println("2 : Consulter les articles en stock");
                    System.out.println("3 : Mettre à jour la quantité dans le panier");
                    System.out.println("4 : Supprimer un article du panier");
                    System.out.println("5 : Finaliser la commande");
                    System.out.println("6 : Annuler la commande");
                    System.out.println("7 : Quitter");
                    System.out.print("Choix : ");
                    int clientChoix = Integer.parseInt(sc.nextLine());
                    switch (clientChoix) {
                        case 0:
                            System.out.print("Référence : "); String refC = sc.nextLine();
                            System.out.print("Quantité : "); int qteC = Integer.parseInt(sc.nextLine());
                            gerant.ajouterAuPanier(stock, refC, qteC);
                            System.out.println("Article ajouté au panier.");
                            break;
                        case 1:
                            gerant.afficherMonPanier();
                            break;
                        case 2:
                            System.out.println("Articles en stock (triés par prix croissant) :");
                            gerant.afficherStockCroissant(stock);
                            break;
                        case 3:
                            System.out.print("Référence : "); String refM = sc.nextLine();
                            System.out.print("Nouvelle quantité : "); int qteM = Integer.parseInt(sc.nextLine());
                            gerant.mettreAJourQuantite(refM, qteM);
                            System.out.println("Quantité mise à jour.");
                            break;
                        case 4:
                            System.out.print("Référence à supprimer : "); String refS = sc.nextLine();
                            gerant.supprimerArticlePanier(refS);
                            System.out.println("Article supprimé du panier.");
                            break;
                        case 5:
                            gerant.finaliserCommande(stock);
                            break;
                        case 6:
                            gerant.annulerCommande();
                            System.out.println("Panier vidé.");
                            break;
                        case 7:
                            break;
                    }
                    if (clientChoix == 7) break;
                }
            }
        }
        sc.close();
    }
}
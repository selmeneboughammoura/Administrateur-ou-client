package admoucli;
import java.io.*;
import java.util.*;
public class Administrateur extends personne {
    private stock stock;
    private ArrayList<element> panier = new ArrayList<>();
    private static int idFacture = 0;
    public Administrateur(String nom, String prenom, int age, String cin) {
        super(nom, prenom, age, cin);
        this.stock = new stock();
    }
    public Administrateur(String nom, String prenom, int age, String cin, stock stock) {
        super(nom, prenom, age, cin);
        this.stock = stock;
    }
    public stock getStock() {
        return stock;
    }
    public void setStock(stock stock) {
        this.stock = stock;
    }
    public void ajouterAuStock(String ref, String nom, double prix, int quantite) {
        article article = new article(ref, nom, prix, quantite);
        stock.ajouterArticle(new element(article, quantite));
    }
    public void supprimerDuStock(String ref) {
        stock.supprimerArticle(ref);
    }
    public void modifierArticle(String ref, String nom, double prix, int quantite) {
        stock.modifierArticle(ref, nom, prix, quantite);
    }
    public void afficherStock() {
        stock.afficherStock();
    }
    public void ajouterArticle(String ref, String nom, double prix, int quantite) {
        article article = new article(ref, nom, prix, quantite);
        stock.ajouterArticle(new element(article, quantite));
    }
    public void ajouterArticle(String ref, String nom, double prix, int quantite, String taille) {
        article article = new article(ref, nom, prix, quantite);
        stock.ajouterArticle(new element(article, quantite));
    }
    public void supprimerArticle(String ref) {
        stock.supprimerArticle(ref);
    }
    public element trouverArticle(String ref) {
        for (element e : panier) {
            if (e.getReferenceArticle().equals(ref)) {
                return e;
            }
        }
        return null;
    }
    public void ajouterAuPanier(stock stock, String ref, int quantite) {
        element e = stock.trouverArticle(ref);
        if (e != null) {
            element inPanier = trouverArticle(ref);
            if (inPanier != null) {
                inPanier.setQuantite(inPanier.getQuantite() + quantite);
            } else {
                article article = new article(
                    e.getArticle().getReference(),
                    e.getArticle().getNom(),
                    e.getArticle().getPrix(),
                    quantite
                );
                panier.add(new element(article, quantite));
            }
        } else {
            System.out.println("Article non trouvé dans le stock.");
        }
    }
    public void mettreAJourQuantite(String ref, int nouvelleQuantite) {
        element e = trouverArticle(ref);
        if (e != null) {
            e.setQuantite(nouvelleQuantite);
        } else {
            System.out.println("Article non trouvé dans le panier.");
        }
    }
    public void supprimerArticlePanier(String ref) {
        element e = trouverArticle(ref);
        if (e != null) {
            panier.remove(e);
        } else {
            System.out.println("Article non trouvé dans le panier.");
        }
    }
    public void annulerCommande() {
        panier.clear();
    }
    public void afficherMonPanier() {
        System.out.println("Administrateur : " + super.toString());
        System.out.println("Panier :");
        for (element e : panier) {
            System.out.println(e);
        }
    }
    public void afficherStockCroissant(stock stock) {
        stock.afficherCroissant();
    }
    public void afficherStockDecroissant(stock stock) {
        stock.afficherDecroissant();
    }
    private double genererFacture() {
        double total = 0;
        String facture = "Article\tQuantite\tPrix unitaire\n";
        String path = "factures/";
        String file = path + "Facture_" + idFacture + ".txt";
        for (element e : panier) {
            total += e.getPrixArticle() * e.getQuantite();
            facture += e.getReferenceArticle()
                    + "\t\t" + e.getQuantite()
                    + "\t\t" + e.getPrixArticle() + "\n";
        }
        facture += "\n------------------------------------\n"
                + "\t\tTotal:\t" + total;
        try {
            File dir = new File(path);
            if (!dir.exists()) {
                dir.mkdirs();
            }
            BufferedWriter br = new BufferedWriter(new FileWriter(file));
            br.write(facture + "\n\n");
            br.close();
            System.out.println("Facture sauvegardée : " + file);
        } catch (IOException e) {
            e.printStackTrace();
        }
        idFacture++;
        return total;
    }
    public void finaliserCommande(stock stock) {
        if (panier.isEmpty()) {
            System.out.println("Le panier est vide.");
            return;
        }
        double total = genererFacture();
        System.out.println("\n===== FACTURE =====");
        System.out.println("Total à payer : " + total + " TND");
        for (element e : panier) {
            String ref = e.getReferenceArticle();
            element stockElement = stock.trouverArticle(ref);
            if (stockElement != null) {
                int qteStock = stockElement.getArticle().getQuantite();
                int qteCommande = e.getQuantite();
                if (qteStock >= qteCommande) {
                    stockElement.getArticle().setQuantite(qteStock - qteCommande);
                } else {
                    System.out.println("Stock insuffisant pour : " + ref);
                }
            }
        }
        panier.clear();
        System.out.println("Commande finalisée avec succès !");
    }
    @Override
    public String toString() {
        return "Administrateur : " + super.toString() + "\nStock :\n" + stock.toString(null);
    }
}
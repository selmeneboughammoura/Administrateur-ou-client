package admoucli;

import java.util.*;
public class stock {
    private ArrayList<element> articleList;
    public stock() {
        articleList = new ArrayList<>();
    }
    public int getArticleNb() {
        return articleList.size();
    }
    public void ajouterArticle(element e) {
        articleList.add(e);
    }
    public element trouverArticle(String ref) {
        for (element e : articleList) {
            if (e.getReferenceArticle().equals(ref)) {
                return e;
            }
        }
        return null;
    }
    public void supprimerArticle(String ref) {
        element e = trouverArticle(ref);
        if (e != null) {
            articleList.remove(e);
        }
    }
    public void modifierArticle(String ref, String nom, double prix, int quantite) {
        element e = trouverArticle(ref);
        if (e != null) {
            e.getArticle().setNom(nom);
            e.getArticle().setPrix(prix);
            e.setQuantite(quantite);
        }
    }
    public void afficherStock() {
        for (element e : articleList) {
            System.out.println(e);
        }
    }
    public String toString(element[] articleTable) {
        String articleDescription = "";
        for (int i = 0; i < articleTable.length; i++) {
            articleDescription += articleTable[i].toString() + "\n";
        }
        return articleDescription;
    }
    public element[] filtrerPrix() {
        element[] articleTable = new element[getArticleNb()];
        for (int i = 0; i < getArticleNb(); i++) {
            articleTable[i] = articleList.get(i);
        }
        Arrays.sort(articleTable, new SortByPrice());
        return articleTable;
    }
    public void afficherCroissant() {
        element[] articleTable = filtrerPrix();
        System.out.println(toString(articleTable));
    }
    public void afficherDecroissant() {
        element[] articleTable = filtrerPrix();
        Arrays.sort(articleTable, Collections.reverseOrder(new SortByPrice()));
        System.out.println(toString(articleTable));
    }
}
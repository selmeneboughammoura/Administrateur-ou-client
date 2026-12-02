package admoucli;

public class element {
    private article article;
    private int quantite;
    public element(article article, int quantite) {
        this.article = article;
        this.quantite = quantite;
    }
    public article getArticle() { return article; }
    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }
    public double getPrixArticle() { return article.getPrix(); }
    public String getReferenceArticle() { return article.getReference(); }
    @Override
    public String toString() {
        return article.toString() + " | Qté: " + quantite;
    }
}

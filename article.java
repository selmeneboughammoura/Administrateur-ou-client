package admoucli;

public class article {
    private String reference;
    private String nom;
    private double prix;
    private int quantite;
    public article(String reference, String nom, double prix, int quantite) {
        this.reference = reference;
        this.nom = nom;
        this.prix = prix;
        this.quantite = quantite;
    }
    public String getReference() { return reference; }
    public String getNom() { return nom; }
    public double getPrix() { return prix; }
    public int getQuantite() { return quantite; }
    public void setNom(String nom) { this.nom = nom; }
    public void setPrix(double prix) { this.prix = prix; }
    public void setQuantite(int quantite) { this.quantite = quantite; }
    @Override
    public String toString() {
        return "Ref: " + reference + " | " + nom + " | Prix: " + prix + " | Qté: " + quantite;
    }
}
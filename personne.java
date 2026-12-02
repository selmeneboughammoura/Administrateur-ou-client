package admoucli;

public abstract class personne {
    private String nom;
    private String prenom;
    private int age;
    private String cin;
    public personne(String nom, String prenom, int age, String cin) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.cin = cin;
    }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getCin() { return cin; }
    public void setCin(String cin) { this.cin = cin; }
    @Override
    public String toString() {
        return "Nom: " + nom + " " + prenom + " | CIN: " + cin + " | Age: " + age;
    }
}
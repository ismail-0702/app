package projet.fst.ma.app.classes;

public class Etudiant {
    private int id;
    private String nom;
    private String prenom;

    // 1. Constructeur complet (Utile pour récupérer les données de la BD)
    public Etudiant(int id, String nom, String prenom) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
    }

    // 2. Constructeur sans ID (Utile pour l'insertion, l'ID est auto-incrémenté)
    public Etudiant(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
    }

    // 3. Constructeur par défaut (Toujours une bonne pratique)
    public Etudiant() {
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    // 4. Redéfinition de toString() (Très pratique pour le debug ou l'affichage)
    @Override
    public String toString() {
        return "Etudiant [id=" + id + ", nom=" + nom + ", prenom=" + prenom + "]";
    }
}
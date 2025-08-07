package Gestion;

public class Commentaire {
    private String texte;
    private Utilisateur auteur;

    public Commentaire(Utilisateur auteur, String texte) {
        this.auteur = auteur;
        this.texte = texte;
    }

    public String getTexte() {
        return texte;
    }

    public Utilisateur getAuteur() {
        return auteur;
    }
}{
}

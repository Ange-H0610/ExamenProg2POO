package Gestion;

import java.util.ArrayList;
import java.util.List;

public class Publication {
    private String contenu;
    private Utilisateur auteur;
    private List<Commentaire> commentaires = new ArrayList<>();

    public Publication(Utilisateur auteur, String contenu) {
        this.auteur = auteur;
        this.contenu = contenu;
    }

    public void ajouterCommentaire(Commentaire commentaire) {
        commentaires.add(commentaire);
    }

    public List<Commentaire> getCommentaires() {
        return commentaires;
    }

    public String getContenu() {
        return contenu;
    }

    public Utilisateur getAuteur() {
        return auteur;
    }
}


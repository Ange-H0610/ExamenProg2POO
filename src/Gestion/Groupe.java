package Gestion;

public Groupe(Administrateur admin) {
    this.administrateur = admin;
    membres.add(admin);
}

public void ajouterMembre(Utilisateur utilisateur) {
    membres.add(utilisateur);
}

public boolean contientMembre(Utilisateur utilisateur) {
    return membres.stream().anyMatch(u -> u.equals(utilisateur));
}

public void ajouterPublication(Publication publication) {
    publications.add(publication);
}

public void supprimerPublication(Moderateur mod, Publication publication) {
    if (mod instanceof Moderateur) {
        publications.remove(publication);
    }
}

public void supprimerCommentaire(Moderateur mod, Publication pub, Commentaire commentaire) {
    if (mod instanceof Moderateur) {
        pub.getCommentaires().remove(commentaire);
    }
}

public void supprimerUtilisateur(Administrateur admin, Utilisateur utilisateur) {
    if (admin.equals(this.administrateur)) {
        membres.remove(utilisateur);
    }
}

public List<Publication> rechercherPublicationsParMotCle(String motCle) {
    return publications.stream()
            .filter(pub -> pub.getContenu().toLowerCase().contains(motCle.toLowerCase()))
            .collect(Collectors.toList());
}

public int compterPublications() {
    return publications.size();
}

public List<Utilisateur> getMembres() {
    return membres;
}

public List<Publication> getPublications() {
    return publications;
}

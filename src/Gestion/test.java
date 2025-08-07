package Gestion;


public class Test {

    @Test
    public void testCreationPublication() {
        UtilisateurStandard user = new UtilisateurStandard("Ange", "ange@mail.com");
        Publication pub = new Publication(user, "Bonjour !");
        assertEquals("Bonjour !", pub.getContenu());
        assertEquals(user, pub.getAuteur());
    }

    @Test
    public void testAjoutCommentaire() {
        UtilisateurStandard user = new UtilisateurStandard("Peta", "peta@mail.com");
        Publication pub = new Publication(user, "Post test");
        Commentaire com = new Commentaire(user, "Commentair");
        pub.ajouterCommentaire(com);
        assertEquals(1, pub.getCommentaires().size());
        assertEquals("Commentaire test", pub.getCommentaires().get(0).getTexte());
    }

    @Test
    public void testSuppressionPublication() {
        Administrateur admin = new Administrateur("Admin", "admin@mail.com");
        Groupe groupe = new Groupe(admin);
        Publication pub = new Publication(admin, "Contenu à supprimer");
        groupe.ajouterPublication(pub);
        assertEquals(1, groupe.compterPublications());

        groupe.supprimerPublication(admin, pub);
        assertEquals(0, groupe.compterPublications());
    }









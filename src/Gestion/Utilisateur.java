import java.time.LocalDate;
import java.util.UUID;

public class Utilisateur {
    protected String id;
    protected String nomUtilisateur;
    protected String email;
    protected LocalDate dateCreation;

    public Utilisateur(String nomUtilisateur, String email) {
        this.id = UUID.randomUUID().toString();
        this.nomUtilisateur = nomUtilisateur;
        this.email = email;
        this.dateCreation = LocalDate.now();
    }

    public boolean equals(Object o) {
        if (!(o instanceof Utilisateur)) return false;
        Utilisateur u = (Utilisateur) o;
        return this.id.equals(u.id) &&
                this.nomUtilisateur.equals(u.nomUtilisateur) &&
                this.email.equals(u.email);
    }

    public String getId() { return id; }
    public String getNomUtilisateur() { return nomUtilisateur; }
    public String getEmail() { return email; }
}









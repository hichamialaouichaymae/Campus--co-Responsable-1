package campus_ecoresponsable.ensa.models;
import jakarta.persistence.*;
import java.util.List;
@Entity
@Table(name = "etudiants")
public class Etudiant {

    @Id
    @Column(name = "num_apogee", length = 8)
    private String numApogee; // Ex: 21004567

    @Column(nullable = false)
    private String nomComplet;

    private String filiere; // Ex: Génie Digital, Génie Civil...

    // Un étudiant peut faire plusieurs signalements
    @OneToMany(mappedBy = "etudiant")
    private List<Signalement> signalements;

    public Etudiant() {}

    public Etudiant(String numApogee, String nomComplet, String filiere) {
        this.numApogee = numApogee;
        this.nomComplet = nomComplet;
        this.filiere = filiere;
    }

    // Getters & Setters
    public String getNumApogee() { return numApogee; }
    public void setNumApogee(String numApogee) { this.numApogee = numApogee; }
    public String getNomComplet() { return nomComplet; }
    public void setNomComplet(String nomComplet) { this.nomComplet = nomComplet; }
    public String getFiliere() { return filiere; }
    public void setFiliere(String filiere) { this.filiere = filiere; }
}
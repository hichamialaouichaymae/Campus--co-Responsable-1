package campus_ecoresponsable.ensa.models;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "signalements")
public class Signalement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Champ pour la nature du problème (Plomberie, etc.)
    private String typeProbleme;

    @ManyToOne
    @JoinColumn(name = "etudiant_apogee", nullable = false)
    private Etudiant etudiant;

    @ManyToOne
    @JoinColumn(name = "lieu_id", nullable = false)
    private Lieu lieu;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(name = "date_signalement")
    private LocalDateTime date;

    @PrePersist
    protected void onCreate() {
        this.date = LocalDateTime.now();
    }

    public Signalement() {}

    // --- GETTERS ET SETTERS ---
    public String getTypeProbleme() { return typeProbleme; }
    public void setTypeProbleme(String typeProbleme) { this.typeProbleme = typeProbleme; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Etudiant getEtudiant() { return etudiant; }
    public void setEtudiant(Etudiant etudiant) { this.etudiant = etudiant; }

    public Lieu getLieu() { return lieu; }
    public void setLieu(Lieu lieu) { this.lieu = lieu; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }
}
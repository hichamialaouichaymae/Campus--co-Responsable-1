package campus_ecoresponsable.ensa.controllers;

import campus_ecoresponsable.ensa.models.*;
import campus_ecoresponsable.ensa.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/signalements")
@CrossOrigin("*")
public class SignalementController {

    @Autowired private SignalementRepository signalementRepository;
    @Autowired private EtudiantRepository etudiantRepository;
    @Autowired private LieuRepository lieuRepository;

    @GetMapping
    public List<Signalement> getAll() {
        return signalementRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<?> creer(@RequestBody SignalementRequest request) {
        Optional<Etudiant> eOpt = etudiantRepository.findById(request.getNumApogee());
        Optional<Lieu> lOpt = lieuRepository.findById(request.getLieuId());

        if (eOpt.isEmpty() || lOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Erreur : Données manquantes.");
        }

        Signalement s = new Signalement();
        s.setEtudiant(eOpt.get());
        s.setLieu(lOpt.get());
        s.setDescription(request.getDescription());

        // C'est cette ligne qui enregistre la NATURE
        s.setTypeProbleme(request.getTypeProbleme());

        return ResponseEntity.ok(signalementRepository.save(s));
    }
}
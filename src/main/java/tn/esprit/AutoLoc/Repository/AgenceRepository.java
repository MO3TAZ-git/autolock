package tn.esprit.AutoLoc.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.AutoLoc.domain.Agence;
import tn.esprit.AutoLoc.domain.Vehicule;

import java.util.List;

public interface AgenceRepository extends JpaRepository<Agence,Long> {
    List<Agence> findByVille(String ville);
    List<Agence> findByNomEndingWith(String nom);



}

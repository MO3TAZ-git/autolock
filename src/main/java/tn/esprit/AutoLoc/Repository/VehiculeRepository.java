package tn.esprit.AutoLoc.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.AutoLoc.domain.CategorieVehicule;
import tn.esprit.AutoLoc.domain.StatutVehicule;
import tn.esprit.AutoLoc.domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule,Long> {
    List<Vehicule> findByMarque(String marque);
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    List<Vehicule> findByStatutLike(StatutVehicule disponible);
    List<Vehicule> findByMarqueContaining(String chaine_marque);
    List<Vehicule> findByModeleStartingWith(String chaine_modele);
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif_journalier);
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif_journalier);
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif_journalier);
    List<Vehicule> findByMarqueAndStatutLike(String marque, StatutVehicule disponible);
    List<Vehicule> findByCategorieIn(List<CategorieVehicule> vehicules);

    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarifJournalier);
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule disponible);
    List<Vehicule> OrderByTarifJournalierDesc();
}

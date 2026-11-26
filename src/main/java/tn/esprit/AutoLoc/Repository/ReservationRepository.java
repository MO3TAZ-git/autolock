package tn.esprit.AutoLoc.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.AutoLoc.domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation,Long> {
    List<Reservation> findByDateDebutIsAfter(LocalDate date_debut);
    List<Reservation> findByDateFinIsBefore(LocalDate date_fin);


}

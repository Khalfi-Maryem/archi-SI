package tn.esprit.AchwekOurari.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.AchwekOurari.WebController.dto.NbVehiculesAgenceDTO;
import tn.esprit.AchwekOurari.entity.CategorieVehicule;
import tn.esprit.AchwekOurari.entity.StatutVehicule;
import tn.esprit.AchwekOurari.entity.Vehicule;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    // ===== Méthodes existantes =====
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    List<Vehicule> findByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min, BigDecimal max);

    @Query("SELECT v FROM Vehicule v JOIN v.reservations res JOIN res.client c WHERE c.email = :email")
    List<Vehicule> afficherVehiculesReserves(@Param("email") String email);

    // ===== Étape 6 : Keywords =====
    List<Vehicule> findByMarque(String marque);                                                         // K1
    List<Vehicule> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);        // K2
    List<Vehicule> findByTarifJournalierBetweenOrderByTarifJournalierAsc(BigDecimal min, BigDecimal max); // K3
    List<Vehicule> findByModeleContainingIgnoreCase(String motCle);                                     // K4
    List<Vehicule> findByCategorieIn(List<CategorieVehicule> categories);                               // K5
    boolean existsByImmatriculation(String immatriculation);                                            // K6
    long countByStatut(StatutVehicule statut);                                                          // K7
    List<Vehicule> findTop3ByOrderByTarifJournalierAsc();                                               // K8
    List<Vehicule> findByAgenceIdAgence(Long agenceId);                                                 // K9
    List<Vehicule> findByAgenceIsNull();                                                                // K10

    // ===== Étape 7 : Jointures =====
    // J1
    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE a.ville = :ville")
    List<Vehicule> findByVilleAgence(@Param("ville") String ville);

    // J2
    @Query("SELECT DISTINCT v FROM Vehicule v JOIN v.equipements e WHERE e.libelle = :libelle")
    List<Vehicule> findByEquipement(@Param("libelle") String libelle);

    // J3
    @Query("""
            SELECT v FROM Vehicule v JOIN v.equipements e
            GROUP BY v
            HAVING COUNT(e) >= :n
            """)
    List<Vehicule> findAvecAuMoinsNEquipements(@Param("n") long n);

    // J4
    @Query("""
            SELECT DISTINCT v FROM Vehicule v
            JOIN v.reservations r JOIN r.client c
            WHERE c.idClient = :clientId
            """)
    List<Vehicule> findReservesParClient(@Param("clientId") Long clientId);

    // J5
    @Query("SELECT v FROM Vehicule v LEFT JOIN v.reservations r WHERE r IS NULL")
    List<Vehicule> findJamaisReserves();

    // J6
    @Query("""
            SELECT DISTINCT v FROM Vehicule v JOIN v.maintenances m
            WHERE :date BETWEEN m.dateDebut AND m.dateFin
            """)
    List<Vehicule> findEnMaintenanceLe(@Param("date") LocalDate date);

    // J7
    @Query("""
            SELECT v FROM Vehicule v
            LEFT JOIN FETCH v.agence
            LEFT JOIN FETCH v.equipements
            WHERE v.idVehicule = :id
            """)
    Optional<Vehicule> findByIdAvecEquipements(@Param("id") Long id);

    // J8
    @Query("""
            SELECT new tn.esprit.AchwekOurari.WebController.dto.NbVehiculesAgenceDTO(a.nom, COUNT(v))
            FROM Agence a LEFT JOIN a.vehicules v
            GROUP BY a.idAgence, a.nom
            """)
    List<NbVehiculesAgenceDTO> compterParAgence();

}
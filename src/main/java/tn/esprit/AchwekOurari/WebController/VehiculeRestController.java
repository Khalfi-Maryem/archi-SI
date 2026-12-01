package tn.esprit.AchwekOurari.WebController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.AchwekOurari.Services.IVehiculeServices;
import tn.esprit.AchwekOurari.WebController.dto.NbVehiculesAgenceDTO;
import tn.esprit.AchwekOurari.WebController.dto.VehiculeRequestDTO;
import tn.esprit.AchwekOurari.WebController.dto.VehiculeResponseDTO;
import tn.esprit.AchwekOurari.WebController.dto.VehiculeResumeDTO;
import tn.esprit.AchwekOurari.entity.CategorieVehicule;
import tn.esprit.AchwekOurari.entity.StatutVehicule;
import tn.esprit.AchwekOurari.entity.Vehicule;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Tag(name = "Gestion des Véhicules", description = "Web Services REST pour la gestion du parc automobile")
@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeRestController {

    private final IVehiculeServices iVehiculeServices;

    // ===== Étape 4 : DTO + Étape 5 : validation =====
    @Operation(summary = "Lister les véhicules (format résumé)")
    @GetMapping
    public List<VehiculeResumeDTO> findAll() {
        return iVehiculeServices.findAll();
    }

    @Operation(summary = "Détail d'un véhicule (agence + équipements)")
    @GetMapping("/{id}")
    public VehiculeResponseDTO findById(@PathVariable Long id) {
        return iVehiculeServices.findById(id);
    }

    @Operation(summary = "Créer un véhicule")
    @PostMapping
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(iVehiculeServices.create(dto));
    }

    // ===== Endpoints existants =====
    @PutMapping("/update")
    public Vehicule update(@RequestBody Vehicule vehicule) {
        return iVehiculeServices.update(vehicule);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteById(@PathVariable Long id) {
        iVehiculeServices.deleteById(id);
    }

    @PutMapping("/{idVehicule}/{idAgence}")
    public Vehicule assignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return iVehiculeServices.assignToAgence(idVehicule, idAgence);
    }

    @PutMapping("/assignToEquipements/{idVehicule}/{idEquipement}")
    public Vehicule assignToEquipements(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return iVehiculeServices.assignToEquipements(idVehicule, idEquipement);
    }

    @PutMapping("/unassignToAgence/{idVehicule}/{idAgence}")
    public Vehicule UnassignToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return iVehiculeServices.UnassignToAgence(idVehicule, idAgence);
    }

    @PutMapping("/unassignToEquipements/{idVehicule}/{idEquipement}")
    public Vehicule UnassignToEquipements(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return iVehiculeServices.UnassignToEquipements(idVehicule, idEquipement);
    }

    @PostMapping("/addVehiculeAndAssignToAgence/{idAgence}")
    public Vehicule addVehicule(@RequestBody Vehicule vehicule, @PathVariable Long idAgence) {
        return iVehiculeServices.addVehiculeAndAssignToAgence(vehicule, idAgence);
    }

    @GetMapping("/listbycategorie/{categorie}")
    public List<Vehicule> afficherVehicule(@PathVariable CategorieVehicule categorie) {
        return iVehiculeServices.getAllByCategorie(categorie);
    }

    @GetMapping("/listbycategorieAndTarif/{categorie}/{min}/{max}")
    public List<Vehicule> afficherVehiculeParTarif(@PathVariable CategorieVehicule categorie,
                                                   @PathVariable BigDecimal min,
                                                   @PathVariable BigDecimal max) {
        return iVehiculeServices.getAllByCategorieAndTarif(categorie, min, max);
    }

    // ===== Étape 6 : Keywords =====
    @GetMapping("/recherche/marque/{marque}")                                   // K1
    public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return iVehiculeServices.findByMarque(marque);
    }

    @GetMapping("/recherche/categorie/{categorie}/statut/{statut}")             // K2
    public List<VehiculeResumeDTO> findByCategorieAndStatut(@PathVariable CategorieVehicule categorie,
                                                            @PathVariable StatutVehicule statut) {
        return iVehiculeServices.findByCategorieAndStatut(categorie, statut);
    }

    @GetMapping("/recherche/tarif/{min}/{max}")                                 // K3
    public List<VehiculeResumeDTO> findByTarif(@PathVariable BigDecimal min, @PathVariable BigDecimal max) {
        return iVehiculeServices.findByTarifBetween(min, max);
    }

    @GetMapping("/recherche/modele/{motCle}")                                   // K4
    public List<VehiculeResumeDTO> findByModele(@PathVariable String motCle) {
        return iVehiculeServices.findByModele(motCle);
    }

    @GetMapping("/recherche/categories/{categories}")                           // K5
    public List<VehiculeResumeDTO> findByCategories(@PathVariable List<CategorieVehicule> categories) {
        return iVehiculeServices.findByCategories(categories);
    }

    @GetMapping("/existe/{immatriculation}")                                    // K6
    public boolean existe(@PathVariable String immatriculation) {
        return iVehiculeServices.existsByImmatriculation(immatriculation);
    }

    @GetMapping("/compte/statut/{statut}")                                      // K7
    public long compter(@PathVariable StatutVehicule statut) {
        return iVehiculeServices.countByStatut(statut);
    }

    @GetMapping("/recherche/moins-chers")                                       // K8
    public List<VehiculeResumeDTO> troisMoinsChers() {
        return iVehiculeServices.findTroisMoinsChers();
    }

    @GetMapping("/recherche/agence/{agenceId}")                                 // K9
    public List<VehiculeResumeDTO> findByAgence(@PathVariable Long agenceId) {
        return iVehiculeServices.findByAgence(agenceId);
    }

    @GetMapping("/recherche/sans-agence")                                       // K10
    public List<VehiculeResumeDTO> sansAgence() {
        return iVehiculeServices.findSansAgence();
    }

    // ===== Étape 7 : Jointures =====
    @GetMapping("/ville/{ville}")                                               // J1
    public List<VehiculeResumeDTO> findByVille(@PathVariable String ville) {
        return iVehiculeServices.findByVilleAgence(ville);
    }

    @GetMapping("/equipement/{libelle}")                                        // J2
    public List<VehiculeResumeDTO> findByEquipement(@PathVariable String libelle) {
        return iVehiculeServices.findByEquipement(libelle);
    }

    @GetMapping("/equipements/min/{n}")                                         // J3
    public List<VehiculeResumeDTO> findAvecAuMoinsN(@PathVariable long n) {
        return iVehiculeServices.findAvecAuMoinsNEquipements(n);
    }

    @GetMapping("/client/{clientId}")                                           // J4
    public List<VehiculeResumeDTO> findReservesParClient(@PathVariable Long clientId) {
        return iVehiculeServices.findReservesParClient(clientId);
    }

    @GetMapping("/jamais-reserves")                                             // J5
    public List<VehiculeResumeDTO> findJamaisReserves() {
        return iVehiculeServices.findJamaisReserves();
    }

    @GetMapping("/maintenance/{date}")                                          // J6
    public List<VehiculeResumeDTO> findEnMaintenance(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return iVehiculeServices.findEnMaintenanceLe(date);
    }

    @GetMapping("/stats/agences")                                               // J8
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return iVehiculeServices.compterParAgence();
    }
}
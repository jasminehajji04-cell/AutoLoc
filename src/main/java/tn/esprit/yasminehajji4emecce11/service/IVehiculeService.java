package tn.esprit.yasminehajji4emecce11.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import tn.esprit.yasminehajji4emecce11.domain.CategorieVehicule;
import tn.esprit.yasminehajji4emecce11.domain.StatutVehicule;
import tn.esprit.yasminehajji4emecce11.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.yasminehajji4emecce11.web.dto.VehiculeRequestDTO;
import tn.esprit.yasminehajji4emecce11.web.dto.VehiculeResponseDTO;
import tn.esprit.yasminehajji4emecce11.web.dto.VehiculeResumeDTO;

public interface IVehiculeService {

    // CRUD
    VehiculeResponseDTO create(VehiculeRequestDTO dto);
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResumeDTO> findAll();
    VehiculeResponseDTO update(Long id, VehiculeRequestDTO dto);
    void deleteById(Long id);
    VehiculeResponseDTO assignToagence(Long idvehicule, Long idagence);

    // Keywords K1 à K10
    List<VehiculeResumeDTO> findByMarque(String marque);
    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<VehiculeResumeDTO> findByTarifEntre(BigDecimal min, BigDecimal max);
    List<VehiculeResumeDTO> findByModeleContenant(String motCle);
    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<VehiculeResumeDTO> findTroisMoinsChers();
    List<VehiculeResumeDTO> findByAgence(Long agenceId);
    List<VehiculeResumeDTO> findSansAgence();

    // Jointures J1 à J8 (J7 est utilisée par findById)
    List<VehiculeResumeDTO> findByVilleAgence(String ville);
    List<VehiculeResumeDTO> findByEquipement(String libelle);
    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);
    List<VehiculeResumeDTO> findReservesParClient(Long clientId);
    List<VehiculeResumeDTO> findJamaisReserves();
    List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date);
    List<NbVehiculesAgenceDTO> compterParAgence();
}
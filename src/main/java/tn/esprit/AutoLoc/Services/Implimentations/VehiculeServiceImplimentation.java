package tn.esprit.AutoLoc.Services.Implimentations;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.AutoLoc.Repository.AgenceRepository;
import tn.esprit.AutoLoc.Repository.EquipementRepository;
import tn.esprit.AutoLoc.Repository.VehiculeRepository;
import tn.esprit.AutoLoc.Services.Interfaces.IVehiculeService;
import tn.esprit.AutoLoc.domain.Agence;
import tn.esprit.AutoLoc.domain.Equipement;
import tn.esprit.AutoLoc.domain.Vehicule;

import java.util.List;
@Service
@AllArgsConstructor
public class VehiculeServiceImplimentation implements IVehiculeService {
    VehiculeRepository VehiculeRepository;
    AgenceRepository AgenceRepository;
    EquipementRepository EquipementRepository;


    public List<Vehicule> retrieveAllVehicules(){
        return VehiculeRepository.findAll();
    }

    public Vehicule retrieveVehicule(Long idVehicule){
        return VehiculeRepository.findById(idVehicule).get();
    }
    public Vehicule addVehicule(Vehicule Vehicule){
        return VehiculeRepository.save(Vehicule);
    }
    public Vehicule modifierVehicule(Vehicule Vehicule){
        return VehiculeRepository.save(Vehicule);
    }
    public void removeVehicule(Long idVehicule){
        VehiculeRepository.deleteById(idVehicule);
    }
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence){
        Vehicule vehicule = VehiculeRepository.findById(idVehicule).get();
        Agence agence = AgenceRepository.findById(idAgence).get();
        vehicule.setAgence(agence);
        return VehiculeRepository.save(vehicule);
    }
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement){
        Vehicule vehicule = VehiculeRepository.findById(idVehicule).get();
        Equipement equipement = EquipementRepository.findById(idEquipement).get();
        vehicule.getEquipements().add(equipement);
        return VehiculeRepository.save(vehicule);
    }
    public void desaffecterEquipement(Long idVehicule, Long idEquipement){
        Vehicule vehicule = VehiculeRepository.findById(idVehicule).get();
        Equipement equipement = EquipementRepository.findById(idEquipement).get();
        vehicule.getEquipements().remove(equipement);
        VehiculeRepository.save(vehicule);
    }
    public List<Vehicule> getVehiculesByMarque(String marque){
        return VehiculeRepository.findByMarque(marque);

    }



}

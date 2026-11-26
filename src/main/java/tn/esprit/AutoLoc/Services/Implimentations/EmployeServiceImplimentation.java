package tn.esprit.AutoLoc.Services.Implimentations;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.AutoLoc.Repository.AgenceRepository;
import tn.esprit.AutoLoc.Repository.EmployeRepository;
import tn.esprit.AutoLoc.Services.Interfaces.IEmployeService;
import tn.esprit.AutoLoc.domain.Agence;
import tn.esprit.AutoLoc.domain.Employe;

import java.util.List;
@Service
@AllArgsConstructor
public class EmployeServiceImplimentation implements IEmployeService {
    EmployeRepository EmployeRepository;
    AgenceRepository AgenceRepository;

    public List<Employe> retrieveAllEmployes(){
        return EmployeRepository.findAll();
    }

    public Employe retrieveEmploye(Long idEmploye){
        return EmployeRepository.findById(idEmploye).get();
    }
    public Employe addEmploye(Employe employe){
        return EmployeRepository.save(employe);
    }
    public Employe modifierEmploye(Employe Employe){
        return EmployeRepository.save(Employe);
    }
    public void removeEmploye(Long idEmploye){
        EmployeRepository.deleteById(idEmploye);
    }
    public void desaffecterEmploye(Long idEmploye){
        Employe employe = EmployeRepository.findById(idEmploye).get();
        employe.setAgence(null);
        EmployeRepository.save(employe);
    }
    public Employe affecterEmploye(Long idEmploye, Long idAgence){
        Employe employe = EmployeRepository.findById(idEmploye).get();
        Agence agence = AgenceRepository.findById(idAgence).get();
        employe.setAgence(agence);
        return EmployeRepository.save(employe);
    }

}

package tn.esprit.fraj.Service.Impls;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.fraj.Repository.IAgenceRepository;
import tn.esprit.fraj.Service.IAgenceServices;
import tn.esprit.fraj.domaine.Agence;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgenceServices {

    private final IAgenceRepository iAgenceRepository;

    @Override
    public Agence getById(long id) {
        return iAgenceRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("agence not found"));
    }

    @Override
    public Agence add(Agence agence) {
        return iAgenceRepository.save(agence);
    }

    @Override
    public Agence update(Agence agence) {
        return iAgenceRepository.save(agence);
    }

    @Override
    public void deleteById(Long id) {
        iAgenceRepository.deleteById(id);
    }

    @Override
    public List<Agence> findAll() {
        return iAgenceRepository.findAll();
    }
}

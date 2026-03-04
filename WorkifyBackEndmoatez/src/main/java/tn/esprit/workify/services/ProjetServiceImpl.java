package tn.esprit.workify.services;


import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.workify.entities.Projet;
import tn.esprit.workify.repositories.ProjetRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjetServiceImpl implements IProjetService {

    private final ProjetRepository projetRepository;

    @Override
    @Transactional
    public Projet createProjet(Projet projet) {
        return projetRepository.save(projet);
    }

    @Override
    public List<Projet> getAllProjets() {
        return projetRepository.findAll();
    }

    @Override
    public Projet getProjetById(Integer id) {
        return projetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Projet non trouvé avec l'id: " + id));
    }

    @Override
    @Transactional
    public Projet updateProjet(Integer id, Projet projet) {
        Projet existingProjet = projetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Projet non trouvé avec l'id: " + id));

        existingProjet.setName(projet.getName());

        return projetRepository.save(existingProjet);
    }

    @Override
    @Transactional
    public void deleteProjet(Integer id) {
        if (!projetRepository.existsById(id)) {
            throw new RuntimeException("Projet non trouvé avec l'id: " + id);
        }
        projetRepository.deleteById(id);
    }

}

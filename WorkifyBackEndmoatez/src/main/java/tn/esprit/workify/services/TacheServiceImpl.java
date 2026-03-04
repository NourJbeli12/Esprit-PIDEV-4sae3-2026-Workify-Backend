package tn.esprit.workify.services;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.workify.entities.Tache;
import tn.esprit.workify.repositories.TacheRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TacheServiceImpl implements ITacheService{
    private final TacheRepository tacheRepository;

    @Override
    @Transactional
    public Tache createTache(Tache tache) {
        return tacheRepository.save(tache);
    }

    @Override
    public List<Tache> getAllTaches() {
        return tacheRepository.findAll();
    }

    @Override
    public Tache getTacheById(Integer id) {
        return tacheRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tache non trouvée avec l'id: " + id));
    }

    @Override
    public List<Tache> getTachesByColonneId(Integer idColonne) {
        return tacheRepository.findByIdColonne(idColonne);
    }

    @Override
    @Transactional
    public Tache updateTache(Integer id, Tache tache) {
        Tache existingTache = tacheRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tache non trouvée avec l'id: " + id));

        existingTache.setTask(tache.getTask());
        existingTache.setIdColonne(tache.getIdColonne());

        return tacheRepository.save(existingTache);
    }

    @Override
    @Transactional
    public Tache moveTacheToColonne(Integer idTache, Integer newIdColonne) {
        Tache tache = tacheRepository.findById(idTache)
                .orElseThrow(() -> new RuntimeException("Tache non trouvée avec l'id: " + idTache));

        tache.setIdColonne(newIdColonne);

        return tacheRepository.save(tache);
    }

    @Override
    @Transactional
    public void deleteTache(Integer id) {
        if (!tacheRepository.existsById(id)) {
            throw new RuntimeException("Tache non trouvée avec l'id: " + id);
        }
        tacheRepository.deleteById(id);
    }

    @Override
    public Tache moveTache(Integer id, Integer newColonneId) {
        Tache tache = getTacheById(id);
        tache.setIdColonne(newColonneId);
        return tacheRepository.save(tache);
    }
}

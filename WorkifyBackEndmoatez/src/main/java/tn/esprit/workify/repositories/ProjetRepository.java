package tn.esprit.workify.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.workify.entities.Projet;

@Repository
public interface ProjetRepository extends JpaRepository<Projet, Integer> {
}

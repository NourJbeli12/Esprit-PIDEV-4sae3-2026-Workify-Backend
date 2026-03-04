package tn.esprit.workify.services;

import tn.esprit.workify.entities.Projet;

import java.util.List;

public interface IProjetService {
    Projet createProjet(Projet projet);
    List<Projet> getAllProjets();
    Projet getProjetById(Integer id);
    Projet updateProjet(Integer id, Projet projet);
    void deleteProjet(Integer id);
}

package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Projet;

/**
 * DTO reçu par l'API pour créer ou modifier un projet.
 */
public record ProjetRequest(Long id, String sujet) {

    public Projet toEntity() {
        Projet projet = new Projet();
        projet.setId(id);
        projet.setSujet(sujet);
        return projet;
    }
}

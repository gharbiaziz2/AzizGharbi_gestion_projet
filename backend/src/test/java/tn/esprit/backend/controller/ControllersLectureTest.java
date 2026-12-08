package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IEntrepriseService;
import tn.esprit.backend.service.IEquipeService;
import tn.esprit.backend.service.IProjetDetailleService;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ControllersLectureTest {

    @Test
    void entrepriseLectureEtSuppression() {
        IEntrepriseService service = mock(IEntrepriseService.class);
        EntrepriseController controller = new EntrepriseController(service);
        Entreprise e = new Entreprise();
        when(service.getEntrepriseById(1L)).thenReturn(e);
        when(service.getAllEntreprises()).thenReturn(List.of(e));

        assertThat(controller.getEntrepriseById(1L)).isSameAs(e);
        assertThat(controller.getAllEntreprises()).containsExactly(e);
        controller.deleteEntreprise(1L);
        verify(service).deleteEntreprise(1L);
    }

    @Test
    void projetLectureEtSuppression() {
        IProjetService service = mock(IProjetService.class);
        ProjetController controller = new ProjetController(service);
        Projet p = new Projet();
        when(service.getProjetById(1L)).thenReturn(p);
        when(service.getAllProjets()).thenReturn(List.of(p));

        assertThat(controller.getProjetById(1L)).isSameAs(p);
        assertThat(controller.getAllProjets()).containsExactly(p);
        controller.deleteProjet(1L);
        verify(service).deleteProjet(1L);
    }

    @Test
    void equipeLectureSuppressionEtAffectations() {
        IEquipeService service = mock(IEquipeService.class);
        EquipeController controller = new EquipeController(service);
        Equipe e = new Equipe();
        when(service.getEquipeById(1L)).thenReturn(e);
        when(service.getAllEquipes()).thenReturn(List.of(e));
        when(service.getEquipesByEntreprise(2L)).thenReturn(List.of(e));
        when(service.assignEquipeToEntreprise(1L, 2L)).thenReturn(e);
        when(service.assignEquipeToProjet(1L, 3L)).thenReturn(e);

        assertThat(controller.getEquipeById(1L)).isSameAs(e);
        assertThat(controller.getAllEquipes()).containsExactly(e);
        assertThat(controller.getEquipesByEntreprise(2L)).containsExactly(e);
        assertThat(controller.assignEquipeToEntreprise(1L, 2L)).isSameAs(e);
        assertThat(controller.assignEquipeToProjet(1L, 3L)).isSameAs(e);
        controller.deleteEquipe(1L);
        verify(service).deleteEquipe(1L);
    }

    @Test
    void projetDetailleLectureSuppressionEtAffectation() {
        IProjetDetailleService service = mock(IProjetDetailleService.class);
        ProjetDetailleController controller = new ProjetDetailleController(service);
        ProjetDetaille pd = new ProjetDetaille();
        when(service.getProjetDetailleById(1L)).thenReturn(pd);
        when(service.getAllProjetsDetailles()).thenReturn(List.of(pd));
        when(service.getProjetDetaillesByProjet(3L)).thenReturn(List.of(pd));
        when(service.assignProjetDetailleToProjet(1L, 3L)).thenReturn(pd);

        assertThat(controller.getProjetDetailleById(1L)).isSameAs(pd);
        assertThat(controller.getAllProjetsDetailles()).containsExactly(pd);
        assertThat(controller.getProjetDetaillesByProjet(3L)).containsExactly(pd);
        assertThat(controller.assignProjetDetailleToProjet(1L, 3L)).isSameAs(pd);
        controller.deleteProjetDetaille(1L);
        verify(service).deleteProjetDetaille(1L);
    }
}

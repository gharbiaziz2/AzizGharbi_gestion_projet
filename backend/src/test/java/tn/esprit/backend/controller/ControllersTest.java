package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import tn.esprit.backend.dto.EntrepriseRequest;
import tn.esprit.backend.dto.EquipeRequest;
import tn.esprit.backend.dto.IdRef;
import tn.esprit.backend.dto.ProjetDetailleRequest;
import tn.esprit.backend.dto.ProjetRequest;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IEntrepriseService;
import tn.esprit.backend.service.IEquipeService;
import tn.esprit.backend.service.IProjetDetailleService;
import tn.esprit.backend.service.IProjetService;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ControllersTest {

    @Test
    void entrepriseAddEtUpdate() {
        IEntrepriseService service = mock(IEntrepriseService.class);
        when(service.addEntreprise(any())).thenAnswer(i -> i.getArgument(0));
        when(service.updateEntreprise(any())).thenAnswer(i -> i.getArgument(0));
        EntrepriseController controller = new EntrepriseController(service);

        Entreprise ajoutee = controller.addEntreprise(new EntrepriseRequest(null, "Esprit", "Tunis"));
        Entreprise modifiee = controller.updateEntreprise(new EntrepriseRequest(1L, "Esprit", "Ariana"));

        assertThat(ajoutee.getNom()).isEqualTo("Esprit");
        assertThat(modifiee.getAdresse()).isEqualTo("Ariana");
    }

    @Test
    void equipeAddEtUpdate() {
        IEquipeService service = mock(IEquipeService.class);
        when(service.addEquipe(any())).thenAnswer(i -> i.getArgument(0));
        when(service.updateEquipe(any())).thenAnswer(i -> i.getArgument(0));
        EquipeController controller = new EquipeController(service);

        Equipe ajoutee = controller.addEquipe(new EquipeRequest(null, "Dev", "Java", new IdRef(1L)));
        controller.updateEquipe(new EquipeRequest(2L, "Dev", "Spring", null));

        assertThat(ajoutee.getEntreprise().getId()).isEqualTo(1L);
        ArgumentCaptor<Equipe> captor = ArgumentCaptor.forClass(Equipe.class);
        verify(service).updateEquipe(captor.capture());
        assertThat(captor.getValue().getSpecialite()).isEqualTo("Spring");
    }

    @Test
    void projetAddEtUpdate() {
        IProjetService service = mock(IProjetService.class);
        when(service.addProjet(any())).thenAnswer(i -> i.getArgument(0));
        when(service.updateProjet(any())).thenAnswer(i -> i.getArgument(0));
        ProjetController controller = new ProjetController(service);

        Projet ajoute = controller.addProjet(new ProjetRequest(null, "DevOps"));
        Projet modifie = controller.updateProjet(new ProjetRequest(1L, "CI/CD"));

        assertThat(ajoute.getSujet()).isEqualTo("DevOps");
        assertThat(modifie.getSujet()).isEqualTo("CI/CD");
    }

    @Test
    void projetDetailleAddEtUpdate() {
        IProjetDetailleService service = mock(IProjetDetailleService.class);
        when(service.addProjetDetaille(any())).thenAnswer(i -> i.getArgument(0));
        when(service.updateProjetDetaille(any())).thenAnswer(i -> i.getArgument(0));
        ProjetDetailleController controller = new ProjetDetailleController(service);
        LocalDate date = LocalDate.of(2026, 12, 1);

        ProjetDetaille ajoute = controller.addProjetDetaille(
                new ProjetDetailleRequest(null, "Pipeline", "Jenkins", 100.0, date));
        ProjetDetaille modifie = controller.updateProjetDetaille(
                new ProjetDetailleRequest(1L, "Pipeline", "SonarQube", 200.0, date));

        assertThat(ajoute.getTechnologie()).isEqualTo("Jenkins");
        assertThat(modifie.getCoutProvisoire()).isEqualTo(200.0);
    }
}

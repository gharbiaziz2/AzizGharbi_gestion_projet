package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;
import tn.esprit.backend.service.impl.EquipeServiceImpl;
import tn.esprit.backend.service.impl.ProjetDetailleServiceImpl;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class ServicesTest {

    @Test
    void entrepriseServiceCrud() {
        EntrepriseRepository repo = mock(EntrepriseRepository.class);
        EntrepriseServiceImpl service = new EntrepriseServiceImpl(repo);
        Entreprise e = new Entreprise();
        e.setId(1L);
        when(repo.save(any())).thenReturn(e);
        when(repo.findById(1L)).thenReturn(Optional.of(e));
        when(repo.findById(2L)).thenReturn(Optional.empty());
        when(repo.findAll()).thenReturn(List.of(e));

        assertThat(service.addEntreprise(e)).isSameAs(e);
        assertThat(service.updateEntreprise(e)).isSameAs(e);
        assertThat(service.getEntrepriseById(1L)).isSameAs(e);
        assertThat(service.getEntrepriseById(2L)).isNull();
        assertThat(service.getAllEntreprises()).containsExactly(e);
        service.deleteEntreprise(1L);
        verify(repo).deleteById(1L);
    }

    @Test
    void projetServiceCrud() {
        ProjetRepository repo = mock(ProjetRepository.class);
        ProjetServiceImpl service = new ProjetServiceImpl(repo);
        Projet p = new Projet();
        p.setId(1L);
        when(repo.save(any())).thenReturn(p);
        when(repo.findById(1L)).thenReturn(Optional.of(p));
        when(repo.findAll()).thenReturn(List.of(p));

        assertThat(service.addProjet(p)).isSameAs(p);
        assertThat(service.updateProjet(p)).isSameAs(p);
        assertThat(service.getProjetById(1L)).isSameAs(p);
        assertThat(service.getAllProjets()).containsExactly(p);
        service.deleteProjet(1L);
        verify(repo).deleteById(1L);
    }

    @Test
    void equipeServiceCrudEtAffectations() {
        EquipeRepository equipeRepo = mock(EquipeRepository.class);
        EntrepriseRepository entrepriseRepo = mock(EntrepriseRepository.class);
        ProjetRepository projetRepo = mock(ProjetRepository.class);
        EquipeServiceImpl service = new EquipeServiceImpl(equipeRepo, entrepriseRepo, projetRepo);

        Equipe equipe = new Equipe();
        equipe.setId(1L);
        Entreprise entreprise = new Entreprise();
        entreprise.setId(2L);
        Projet projet = new Projet();
        projet.setId(3L);

        when(equipeRepo.save(any())).thenAnswer(i -> i.getArgument(0));
        when(equipeRepo.findById(1L)).thenReturn(Optional.of(equipe));
        when(equipeRepo.findAll()).thenReturn(List.of(equipe));
        when(equipeRepo.findByEntrepriseId(2L)).thenReturn(List.of(equipe));
        when(entrepriseRepo.findById(2L)).thenReturn(Optional.of(entreprise));
        when(projetRepo.findById(3L)).thenReturn(Optional.of(projet));

        assertThat(service.addEquipe(equipe)).isSameAs(equipe);
        assertThat(service.updateEquipe(equipe)).isSameAs(equipe);
        assertThat(service.getEquipeById(1L)).isSameAs(equipe);
        assertThat(service.getAllEquipes()).containsExactly(equipe);
        assertThat(service.getEquipesByEntreprise(2L)).containsExactly(equipe);
        assertThat(service.assignEquipeToEntreprise(1L, 2L).getEntreprise()).isSameAs(entreprise);
        assertThat(service.assignEquipeToProjet(1L, 3L).getProjets()).contains(projet);
        service.deleteEquipe(1L);
        verify(equipeRepo).deleteById(1L);
    }

    @Test
    void projetDetailleServiceCrudEtAffectation() {
        ProjetDetailleRepository repo = mock(ProjetDetailleRepository.class);
        ProjetRepository projetRepo = mock(ProjetRepository.class);
        ProjetDetailleServiceImpl service = new ProjetDetailleServiceImpl(repo, projetRepo);

        ProjetDetaille pd = new ProjetDetaille();
        pd.setId(1L);
        Projet projet = new Projet();
        projet.setId(3L);

        when(repo.save(any())).thenAnswer(i -> i.getArgument(0));
        when(repo.findById(1L)).thenReturn(Optional.of(pd));
        when(repo.findAll()).thenReturn(List.of(pd));
        when(repo.findByProjetId(3L)).thenReturn(List.of(pd));
        when(projetRepo.findById(3L)).thenReturn(Optional.of(projet));

        assertThat(service.addProjetDetaille(pd)).isSameAs(pd);
        assertThat(service.updateProjetDetaille(pd)).isSameAs(pd);
        assertThat(service.getProjetDetailleById(1L)).isSameAs(pd);
        assertThat(service.getAllProjetsDetailles()).containsExactly(pd);
        assertThat(service.getProjetDetaillesByProjet(3L)).containsExactly(pd);
        assertThat(service.assignProjetDetailleToProjet(1L, 3L).getProjet()).isSameAs(projet);
        service.deleteProjetDetaille(1L);
        verify(repo).deleteById(1L);
    }
}

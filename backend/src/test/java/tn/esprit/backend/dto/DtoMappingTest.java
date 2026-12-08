package tn.esprit.backend.dto;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class DtoMappingTest {

    @Test
    void entrepriseRequestToEntity() {
        Entreprise e = new EntrepriseRequest(1L, "Esprit", "Tunis").toEntity();
        assertThat(e.getId()).isEqualTo(1L);
        assertThat(e.getNom()).isEqualTo("Esprit");
        assertThat(e.getAdresse()).isEqualTo("Tunis");
    }

    @Test
    void equipeRequestToEntityAvecEntreprise() {
        Equipe e = new EquipeRequest(2L, "Dev", "Java", new IdRef(5L)).toEntity();
        assertThat(e.getId()).isEqualTo(2L);
        assertThat(e.getNom()).isEqualTo("Dev");
        assertThat(e.getSpecialite()).isEqualTo("Java");
        assertThat(e.getEntreprise()).isNotNull();
        assertThat(e.getEntreprise().getId()).isEqualTo(5L);
    }

    @Test
    void equipeRequestToEntitySansEntreprise() {
        assertThat(new EquipeRequest(3L, "Ops", "Docker", null).toEntity().getEntreprise()).isNull();
        assertThat(new EquipeRequest(4L, "QA", "Tests", new IdRef(null)).toEntity().getEntreprise()).isNull();
    }

    @Test
    void projetRequestToEntity() {
        Projet p = new ProjetRequest(6L, "DevOps").toEntity();
        assertThat(p.getId()).isEqualTo(6L);
        assertThat(p.getSujet()).isEqualTo("DevOps");
    }

    @Test
    void projetDetailleRequestToEntity() {
        LocalDate date = LocalDate.of(2026, 12, 1);
        ProjetDetaille pd = new ProjetDetailleRequest(7L, "Pipeline CI/CD", "Jenkins", 1500.0, date).toEntity();
        assertThat(pd.getId()).isEqualTo(7L);
        assertThat(pd.getDescription()).isEqualTo("Pipeline CI/CD");
        assertThat(pd.getTechnologie()).isEqualTo("Jenkins");
        assertThat(pd.getCoutProvisoire()).isEqualTo(1500.0);
        assertThat(pd.getDateDebut()).isEqualTo(date);
    }
}

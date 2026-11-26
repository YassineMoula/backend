package com.gestioncliniques.api;

import com.gestioncliniques.api.entities.Clinique;
import com.gestioncliniques.api.entities.TypeClinique;
import com.gestioncliniques.api.repositories.CliniqueRepository;
import com.gestioncliniques.api.repositories.TypeCliniqueRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

@SpringBootApplication
public class GestionCliniquesApiApplication implements CommandLineRunner {

    private final RepositoryRestConfiguration repositoryRestConfiguration;
    private final TypeCliniqueRepository typeCliniqueRepository;
    private final CliniqueRepository cliniqueRepository;

    public GestionCliniquesApiApplication(
            RepositoryRestConfiguration repositoryRestConfiguration,
            TypeCliniqueRepository typeCliniqueRepository,
            CliniqueRepository cliniqueRepository) {
        this.repositoryRestConfiguration = repositoryRestConfiguration;
        this.typeCliniqueRepository = typeCliniqueRepository;
        this.cliniqueRepository = cliniqueRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(GestionCliniquesApiApplication.class, args);
    }

    @Override
    public void run(String... args) {
        repositoryRestConfiguration.exposeIdsFor(Clinique.class, TypeClinique.class);

        if (typeCliniqueRepository.count() == 0 && cliniqueRepository.count() == 0) {
            List<TypeClinique> types = typeCliniqueRepository.saveAll(List.of(
                    new TypeClinique("Clinique Generale"),
                    new TypeClinique("Clinique Veterinaire")));
            TypeClinique generale = types.get(0);
            TypeClinique veterinaire = types.get(1);

            cliniqueRepository.saveAll(List.of(
                    new Clinique("Clinique du Parc", "12 rue des Lilas, Lyon",
                            "04 72 00 00 01", LocalDate.of(2011, 1, 14), generale),
                    new Clinique("Centre Medical Saint-Pierre", "8 avenue Victor Hugo, Paris",
                            "01 42 00 00 02", LocalDate.of(2010, 12, 17), veterinaire),
                    new Clinique("Clinique des Oliviers", "25 boulevard des Oliviers, Marseille",
                            "04 91 00 00 03", LocalDate.of(2020, 2, 20), generale)));
        }
    }
}

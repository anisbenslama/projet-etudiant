package com.ecommerce.microcommerce.runner;

import com.ecommerce.microcommerce.model.Etudiant;
import com.ecommerce.microcommerce.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class DataLoaderRunner implements CommandLineRunner {

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Override
    public void run(String... args) throws Exception {
        if (etudiantRepository.count() == 0) {
            etudiantRepository.save(new Etudiant(null, "C123456", "Ben Ali", LocalDate.of(2000, 1, 15)));
            etudiantRepository.save(new Etudiant(null, "C789012", "Karray", LocalDate.of(2001, 3, 22)));
            etudiantRepository.save(new Etudiant(null, "C345678", "Mejri", LocalDate.of(1999, 7, 10)));
            etudiantRepository.save(new Etudiant(null, "C901234", "Bouaziz", LocalDate.of(2000, 11, 5)));
            etudiantRepository.save(new Etudiant(null, "C567890", "Hamdi", LocalDate.of(2001, 9, 18)));

            System.out.println("=== 5 étudiants ont été ajoutés à la base de données ===");
        }
    }
}

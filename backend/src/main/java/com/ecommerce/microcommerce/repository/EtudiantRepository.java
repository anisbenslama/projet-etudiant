package com.ecommerce.microcommerce.repository;

import com.ecommerce.microcommerce.model.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
    Optional<Etudiant> findByCin(String cin);
    boolean existsByCin(String cin);
}

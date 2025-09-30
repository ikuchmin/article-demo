package com.example.demostart2;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface VetRepository extends JpaRepository<Vet, Long> {


    List<Vet> findByLastNameContainsIgnoreCase(String lastName);


    @EntityGraph(attributePaths = {"specialities"})
    Optional<Vet> findWithSpecialityById(Long id);

    List<Vet> findBySpecialities_IdIn(Collection<Long> ids);
}
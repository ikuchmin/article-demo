package com.example.demostart2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VetScheduleServiceImpl implements VetScheduleService {

    private final VetRepository vetRepository;
    @Value("${petclinic.appropriate.vet.speciality.id}")
    private Long petclinicAppropriateVetSpecialityId;

    public VetScheduleServiceImpl(VetRepository vetRepository) {
        this.vetRepository = vetRepository;
    }

    @Override
    public Vet findAppropriateVet(Owner owner, Pet pet, VisitAppropriateDto visitAppropriateDto) {
        return vetRepository.findBySpecialities_IdIn(List.of(petclinicAppropriateVetSpecialityId)).stream().findAny().orElseThrow();
    }
}

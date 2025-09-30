package com.example.demostart2;

public interface VetScheduleService {

    Vet findAppropriateVet(Owner owner, Pet pet, VisitAppropriateDto visitAppropriateDto);
}

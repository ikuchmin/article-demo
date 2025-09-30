package com.example.demostart2;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rest/vets")
public class VetRestController {

    private final VetRepository vetRepository;

    private final VetMapper vetMapper;
    private final VetService vetService;

    private final VetScheduleService vetScheduleService;

    private final OwnerRepository ownerRepository;

    private final PetRepository petRepository;

    public VetRestController(VetRepository vetRepository,
                             VetMapper vetMapper, VetService vetService,
                             VetScheduleService vetScheduleService,
                             OwnerRepository ownerRepository,
                             PetRepository petRepository) {
        this.vetRepository = vetRepository;
        this.vetMapper = vetMapper;
        this.vetService = vetService;
        this.vetScheduleService = vetScheduleService;
        this.ownerRepository = ownerRepository;
        this.petRepository = petRepository;
    }

    @PostMapping
    public VetCreatedDto create(@RequestBody VetCreateDto vetCreateDto) {
        return vetService.create(vetCreateDto);
    }

    @GetMapping("/{id}")
    public VetDto findById(@PathVariable Long id) {
        return vetService.findById(id);
    }

    @PostMapping("/schedule/appropriate")
    public VetDto findAppropriateVet(@RequestParam Long ownerId,
                                     @RequestParam Long petId,
                                     @RequestBody VisitAppropriateDto visitAppropriateDto) {
        Owner owner = ownerRepository.getReferenceById(ownerId);
        Pet pet = petRepository.getReferenceById(petId);
        Vet vet = vetScheduleService.findAppropriateVet(owner, pet, visitAppropriateDto);
        return vetMapper.toVetDto(vet);
    }
}


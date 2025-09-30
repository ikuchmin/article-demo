package com.example.demostart2;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class VetService {

    private final VetMapper vetMapper;

    private final VetRepository vetRepository;

    public VetService(VetMapper vetMapper,
                      VetRepository vetRepository) {
        this.vetMapper = vetMapper;
        this.vetRepository = vetRepository;
    }

    public VetCreatedDto create(@RequestBody VetCreateDto vetCreateDto) {
        Vet prototype = vetMapper.toEntity(vetCreateDto);
        Vet saved = vetRepository.save(prototype);
        return vetMapper.toVetCreatedDto(saved);
    }

    public VetDto findById(Long id) {
        Optional<Vet> vetOptional = vetRepository.findById(id);
        return vetMapper.toVetDto(vetOptional.orElse(null));
    }

    public VetDto1 getOne(Long id) {
        Optional<Vet> vetOptional = vetRepository.findById(id);
        return vetMapper.toVetDto1(vetOptional.orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Entity with id `%s` not found".formatted(id))));
    }
}

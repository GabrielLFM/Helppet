package com.senai.pet.service;

import com.senai.pet.DTO.PetDTO;
import com.senai.pet.repositories.PetRepository;
import org.springframework.stereotype.Service;

@Service
public class PetService {

    private PetRepository petRepository;

    public PetService(PetRepository petRepository) {
        this.petRepository = petRepository;
    }

    public PetDTO mostrar(){

        return
    }
}

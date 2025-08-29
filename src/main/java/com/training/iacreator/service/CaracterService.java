package com.training.iacreator.service;

import com.training.iacreator.model.Caracter;
import com.training.iacreator.repository.CaracterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CaracterService {

    private final CaracterRepository repository;

    public List<Caracter> findAllCaracters() {
        return repository.findAll();
    }

    public Caracter save(Caracter caracter){
        return repository.save(caracter);
    }

}

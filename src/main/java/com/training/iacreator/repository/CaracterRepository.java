package com.training.iacreator.repository;

import com.training.iacreator.model.Caracter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CaracterRepository extends JpaRepository<Caracter,Long> {
}

package com.training.iacreator.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Caracter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(min = 3, max = 40)
    @NotBlank
    private String name;

    @Enumerated(EnumType.STRING)
    @NotNull
    private Type type;

    @Min(1)
    @Max(100)
    private int level;

    @Size(min = 3, max = 60, message = "{caracter.erro.ability}")
    @NotBlank
    private String ability;

    @Size(max = 280)
    private String bio;

    @PastOrPresent
    @NotNull
    private LocalDate dateCreation;

}

package com.alura.forumhub.domain.cursos;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "cursos")
@Getter
@Setter
@AllArgsConstructor
@EqualsAndHashCode(of = "id")


public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String categoria;

    // Constructor vacío
    public Curso() {}

    // Getters
    public Long getId() { return id; }

    public String getNombre() { return nombre; }

    public String getCategoria() { return categoria; }

    // Setters si los necesitas
    public void setId(Long id) { this.id = id; }

    public void setNombre(String nombre) { this.nombre = nombre; }

    public void setCategoria(String categoria) { this.categoria = categoria; }
}







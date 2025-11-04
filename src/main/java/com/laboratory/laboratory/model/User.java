package com.laboratory.laboratory.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import org.springframework.hateoas.RepresentationModel;

@Entity
@Table(name = "usuarios")
public class User extends RepresentationModel<User>{
    @Getter @Setter 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter @Setter
    @NotNull
    @Column(name = "rut")
    private String rut;

    @Getter @Setter
    @NotNull
    @Pattern(regexp = "^[a-zA-Z ]+$", message = "El nombre solo debe tener letras")
    @Column(name = "nombre")
    private String nombre;

    @Getter @Setter
    @NotNull
    @Pattern(regexp = "^[a-zA-Z ]+$", message = "El rol solo debe tener letras")
    @Column(name = "rol")
    private String rol;

    @Getter @Setter
    @NotNull
    @Column(name = "departamento")
    private String departamento;
}


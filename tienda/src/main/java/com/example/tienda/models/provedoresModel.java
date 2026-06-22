package com.example.tienda.models;


import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="proveedores")
public class provedoresModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column
    private String firstname;

    @Column
    private String lastname;

    @Column(name = "email", unique = true, nullable = false)
    private String email;
}


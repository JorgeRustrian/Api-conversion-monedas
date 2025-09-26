package com.APIConversionMonedas.Entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;


@Entity
@Table(name="conversiones")
public class conversion {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)

    private int id;

    @NotNull(message= "La moneda origen debe ser no nula" )
    @Size(min=3,max=10,message="La moneda de origen debe tener entre 3 y 10 caracteres")
    private String moneda_origen;

    @NotNull(message= "La moneda destino debe ser no nula" )
    @Size(min=3,max=10,message="La moneda de origen debe tener entre 3 y 10 caracteres")
    private String moneda_destino;

    @NotNull(message= "El monto no puede ser nulo" )
    private double monto;
    @NotNull(message= "El resultado no puede ser nulo" )
    private double resultado ;
    @NotNull(message= "La tasa de cambio no debe ser nula" )
    private double tasa_cambio;
    @Column(nullable = false, columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime fecha;
}

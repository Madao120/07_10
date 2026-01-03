package com.example.myapp.domain;

import java.time.LocalDate;

import org.springframework.cglib.core.Local;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

public class Movimiento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fecha;

    private Double importe;
    
    @ManyToOne
    private Cuenta cuenta;

    public void setFecha(LocalDate now) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setFecha'");
    }

    public void setImporte(Double importe2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setImporte'");
    }

    public void setCuenta(Cuenta cuenta2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setCuenta'");
    }
}

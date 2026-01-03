package com.example.myapp.dto;

import java.time.LocalDate;

import com.example.myapp.domain.Cuenta;
import com.example.myapp.domain.Movimiento;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

public class MovimientoDTO {
    private Double importe;
    private Cuenta cuenta;

    public Movimiento crearMovimiento() {
        Movimiento movimiento = new Movimiento();
        movimiento.setFecha(LocalDate.now());
        movimiento.setImporte(this.importe);
        movimiento.setCuenta(this.cuenta);
        return movimiento;
    }
}

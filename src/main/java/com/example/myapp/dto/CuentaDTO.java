package com.example.myapp.dto;

import com.example.myapp.domain.Cuenta;

import lombok.Data;

@Data
public class CuentaDTO {
    private String nombre;
    private Double saldo;
    private List<Movimiento> movimientos;

    public Cuenta crearCuenta() {
        Cuenta cuenta = new Cuenta();
        cuenta.setNombre(this.nombre);
        cuenta.setSaldo(this.saldo);
        cuenta.setMovimientos(this.movimientos);
        return cuenta;
    }
}

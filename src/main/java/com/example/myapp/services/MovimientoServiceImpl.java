package com.example.myapp.services;

import com.example.myapp.services.MovimientoService;

public class MovimientoServiceImpl implements MovimientoService {
    @Override
    public realizarImporte(Double IBANCuenta, Double cantidad) {
        // Lógica para realizar el importe en la cuenta con el IBAN proporcionado
        if(cantidad > 0) {
            // Lógica para depósito
        } else {
            // Lógica para retiro
        }
    }
    
}

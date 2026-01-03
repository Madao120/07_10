package com.example.myapp.services;

import java.util.List;

import com.example.myapp.domain.Cuenta;
import com.example.myapp.domain.Genero;

public interface CuentaService {

    List<Cuenta> obtenerTodos();

    Cuenta obtenerPorId(long id) throws RuntimeException;

    Cuenta añadir(Cuenta empleado);

    Cuenta editar(Cuenta empleado) throws RuntimeException;

    void borrar(Long id) throws RuntimeException;

    List<Cuenta> obtenerEmpleadosSalarioMayor(double salario);

    List<Cuenta> obtenerEmpleadoSalarioMayorMedia();

    Double obtenerSumaSalariosPorGenero(Genero genero);

}

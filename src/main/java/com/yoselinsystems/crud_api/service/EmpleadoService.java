package com.yoselinsystems.crud_api.service;

import com.yoselinsystems.crud_api.entity.Empleado;
import com.yoselinsystems.crud_api.entity.Person;

import java.util.List;
import java.util.Optional;

public interface EmpleadoService {

    Empleado saveEmpleado(Empleado empleado);

    Empleado updateEmpleado(Empleado empleado);

    List<Empleado> getEmpleado();

    Optional<Empleado> getEmpleadoById(Long id);

    void deleteEmpleado(Long id);
}

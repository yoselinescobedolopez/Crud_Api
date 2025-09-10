package com.yoselinsystems.crud_api.service;

import com.yoselinsystems.crud_api.entity.Empleado;
import com.yoselinsystems.crud_api.entity.Person;
import com.yoselinsystems.crud_api.repository.EmpleadoRepository;
import com.yoselinsystems.crud_api.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmpleadoServiceImpl implements EmpleadoService{

    @Autowired
    EmpleadoRepository empleadoRepository;

    @Override
    public Empleado saveEmpleado(Empleado empleado) {return empleadoRepository.save(empleado);
    }

    @Override
    public Empleado updateEmpleado(Empleado empleado) {return empleadoRepository.save(empleado);
    }

    @Override
    public List<Empleado> getEmpleado() {return empleadoRepository.findAll();
    }

    @Override
    public Optional<Empleado> getEmpleadoById(Long id) {return empleadoRepository.findById(id);
    }

    @Override
    public void deleteEmpleado(Long id) {empleadoRepository.deleteById(id);
    }
}

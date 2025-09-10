package com.yoselinsystems.crud_api.repository;

import com.yoselinsystems.crud_api.entity.Empleado;
import com.yoselinsystems.crud_api.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpleadoRepository  extends JpaRepository<Empleado, Long> {

}

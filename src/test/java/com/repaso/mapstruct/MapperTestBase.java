package com.repaso.mapstruct;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/** Utilidades comunes de los tests. NO MODIFICAR. */
@SpringBootTest
abstract class MapperTestBase {

    @Autowired
    EmployeeMapper mapper;

    Employee ana() {
        Employee e = new Employee();
        e.setId(7L);
        e.setFirstName("Ana");
        e.setLastName("García");
        e.setEmail("Ana.Garcia@Mail.COM");
        e.setPassword("secreto");
        e.setHireDate(LocalDate.of(2020, 3, 15));
        e.setStatus(Status.ACTIVE);
        e.setDepartment(new Department("Ventas"));
        e.setActive(true);
        return e;
    }
}

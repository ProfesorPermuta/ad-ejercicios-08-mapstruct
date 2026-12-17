package com.repaso.mapstruct;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Ejercicio 2: @Mapping (nombres distintos, fecha, enum y campo anidado)")
class Ejercicio2Test extends MapperTestBase {

    @Test
    @DisplayName("firstName -> name")
    void nombreDistinto() {
        assertThat(mapper.toDetail(ana()).name()).isEqualTo("Ana");
    }

    @Test
    @DisplayName("hireDate (LocalDate) -> String con formato dd/MM/yyyy")
    void fecha() {
        assertThat(mapper.toDetail(ana()).hireDate()).isEqualTo("15/03/2020");
    }

    @Test
    @DisplayName("status (enum) -> String")
    void enumAString() {
        assertThat(mapper.toDetail(ana()).status()).isEqualTo("ACTIVE");
    }

    @Test
    @DisplayName("department.name -> departmentName")
    void anidado() {
        assertThat(mapper.toDetail(ana()).departmentName()).isEqualTo("Ventas");
    }

    @Test
    @DisplayName("id y email se copian tal cual")
    void camposIguales() {
        EmployeeDetailResponse d = mapper.toDetail(ana());
        assertThat(d.id()).isEqualTo(7L);
        assertThat(d.email()).isEqualTo("Ana.Garcia@Mail.COM");
    }

    @Test
    @DisplayName("Sin departamento, departmentName es null (no NullPointerException)")
    void sinDepartamento() {
        Employee e = ana();
        e.setDepartment(null);
        assertThat(mapper.toDetail(e).departmentName()).isNull();
    }
}

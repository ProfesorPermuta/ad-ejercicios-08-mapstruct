package com.repaso.mapstruct;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Ejercicio 3: DTO -> entidad (ignore, constant, expression)")
class Ejercicio3Test extends MapperTestBase {

    private final EmployeeDetailDto dto =
            new EmployeeDetailDto(9L, "Luis", "luis@mail.com", "02/03/1990", "INACTIVE", "Compras");

    @Test
    @DisplayName("name -> firstName")
    void nombre() {
        assertThat(mapper.fromDetail(dto).getFirstName()).isEqualTo("Luis");
    }

    @Test
    @DisplayName("hireDate String dd/MM/yyyy -> LocalDate")
    void fecha() {
        assertThat(mapper.fromDetail(dto).getHireDate()).isEqualTo(LocalDate.of(1990, 3, 2));
    }

    @Test
    @DisplayName("status String -> enum")
    void estado() {
        assertThat(mapper.fromDetail(dto).getStatus()).isEqualTo(Status.INACTIVE);
    }

    @Test
    @DisplayName("departmentName -> department.name (crea el objeto Department)")
    void departamento() {
        Employee e = mapper.fromDetail(dto);
        assertThat(e.getDepartment()).isNotNull();
        assertThat(e.getDepartment().getName()).isEqualTo("Compras");
    }

    @Test
    @DisplayName("password se ignora: queda null")
    void passwordIgnorado() {
        assertThat(mapper.fromDetail(dto).getPassword()).isNull();
    }

    @Test
    @DisplayName("active vale siempre true (valor constante)")
    void activoConstante() {
        assertThat(mapper.fromDetail(dto).isActive()).isTrue();
    }

    @Test
    @DisplayName("createdAt se rellena con la fecha y hora actuales (expresión Java)")
    void creadoAhora() {
        LocalDateTime antes = LocalDateTime.now().minusSeconds(5);
        LocalDateTime creado = mapper.fromDetail(dto).getCreatedAt();
        assertThat(creado).isNotNull().isAfter(antes).isBefore(LocalDateTime.now().plusSeconds(5));
    }

    @Test
    @DisplayName("lastName no existe en el DTO: queda null")
    void apellidoNulo() {
        assertThat(mapper.fromDetail(dto).getLastName()).isNull();
    }
}

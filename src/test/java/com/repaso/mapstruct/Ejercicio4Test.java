package com.repaso.mapstruct;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Ejercicio 4: @MappingTarget (PUT y PATCH)")
class Ejercicio4Test extends MapperTestBase {

    @Test
    @DisplayName("update copia los campos del DTO sobre la entidad existente")
    void actualiza() {
        Employee e = ana();
        mapper.update(new EmployeeDto(99L, "Ana María", "López", "ana.lopez@mail.com"), e);

        assertThat(e.getFirstName()).isEqualTo("Ana María");
        assertThat(e.getLastName()).isEqualTo("López");
        assertThat(e.getEmail()).isEqualTo("ana.lopez@mail.com");
    }

    @Test
    @DisplayName("update NO cambia el id de la entidad aunque el DTO traiga otro")
    void noCambiaElId() {
        Employee e = ana();
        mapper.update(new EmployeeDto(99L, "X", "Y", "z@z"), e);
        assertThat(e.getId()).isEqualTo(7L);
    }

    @Test
    @DisplayName("update conserva los campos que el DTO no tiene (password, fecha...)")
    void conservaElResto() {
        Employee e = ana();
        mapper.update(new EmployeeDto(7L, "X", "Y", "z@z"), e);
        assertThat(e.getPassword()).isEqualTo("secreto");
        assertThat(e.getHireDate()).isEqualTo(LocalDate.of(2020, 3, 15));
        assertThat(e.getDepartment().getName()).isEqualTo("Ventas");
    }

    @Test
    @DisplayName("update (PUT) SÍ pisa con null los campos que vienen a null")
    void updatePisaConNull() {
        Employee e = ana();
        mapper.update(new EmployeeDto(7L, "Solo nombre", null, null), e);
        assertThat(e.getFirstName()).isEqualTo("Solo nombre");
        assertThat(e.getLastName()).isNull();
        assertThat(e.getEmail()).isNull();
    }

    @Test
    @DisplayName("patch solo cambia los campos que no son null")
    void patchIgnoraNulos() {
        Employee e = ana();
        mapper.patch(new EmployeeDto(null, null, null, "nuevo@mail.com"), e);

        assertThat(e.getEmail()).isEqualTo("nuevo@mail.com");
        assertThat(e.getFirstName()).isEqualTo("Ana");
        assertThat(e.getLastName()).isEqualTo("García");
    }

    @Test
    @DisplayName("patch tampoco cambia el id")
    void patchNoCambiaElId() {
        Employee e = ana();
        mapper.patch(new EmployeeDto(99L, "Otro", null, null), e);
        assertThat(e.getId()).isEqualTo(7L);
        assertThat(e.getFirstName()).isEqualTo("Otro");
    }
}

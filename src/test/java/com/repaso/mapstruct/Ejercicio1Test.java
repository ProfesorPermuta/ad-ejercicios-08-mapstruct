package com.repaso.mapstruct;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Ejercicio 1: @Mapper básico (toDto, toEntity, listas)")
class Ejercicio1Test extends MapperTestBase {

    @Test
    @DisplayName("toDto copia id, firstName, lastName y email")
    void toDto() {
        EmployeeDto dto = mapper.toDto(ana());
        assertThat(dto.id()).isEqualTo(7L);
        assertThat(dto.firstName()).isEqualTo("Ana");
        assertThat(dto.lastName()).isEqualTo("García");
        assertThat(dto.email()).isEqualTo("Ana.Garcia@Mail.COM");
    }

    @Test
    @DisplayName("toEntity copia los campos y deja password a null")
    void toEntity() {
        Employee e = mapper.toEntity(new EmployeeDto(3L, "Luis", "Pérez", "luis@mail.com"));
        assertThat(e.getId()).isEqualTo(3L);
        assertThat(e.getFirstName()).isEqualTo("Luis");
        assertThat(e.getLastName()).isEqualTo("Pérez");
        assertThat(e.getEmail()).isEqualTo("luis@mail.com");
        assertThat(e.getPassword()).isNull();
    }

    @Test
    @DisplayName("toDtoList mapea cada elemento")
    void toDtoList() {
        List<EmployeeDto> lista = mapper.toDtoList(List.of(ana(), ana()));
        assertThat(lista).hasSize(2);
        assertThat(lista.get(1).firstName()).isEqualTo("Ana");
    }

    @Test
    @DisplayName("Las entradas null devuelven null (no NullPointerException)")
    void nulos() {
        assertThat(mapper.toDto(null)).isNull();
        assertThat(mapper.toEntity(null)).isNull();
    }

    @Test
    @DisplayName("El mapper es un bean de Spring (componentModel = \"spring\")")
    void esBeanDeSpring() {
        assertThat(mapper).isNotNull();
        assertThat(mapper.getClass().isAnnotationPresent(org.springframework.stereotype.Component.class)).isTrue();
    }
}

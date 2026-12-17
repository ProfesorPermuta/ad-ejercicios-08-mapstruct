package com.repaso.mapstruct;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Ejercicio 1: @Mapper básico (toResponse, toEntity, listas)")
class Ejercicio1Test extends MapperTestBase {

    @Test
    @DisplayName("toResponse copia id, firstName, lastName y email")
    void toResponse() {
        EmployeeResponse response = mapper.toResponse(ana());
        assertThat(response.id()).isEqualTo(7L);
        assertThat(response.firstName()).isEqualTo("Ana");
        assertThat(response.lastName()).isEqualTo("García");
        assertThat(response.email()).isEqualTo("Ana.Garcia@Mail.COM");
    }

    @Test
    @DisplayName("toEntity copia los campos y deja id y password a null")
    void toEntity() {
        Employee e = mapper.toEntity(new EmployeeRequest("Luis", "Pérez", "luis@mail.com"));
        assertThat(e.getId()).isNull();
        assertThat(e.getFirstName()).isEqualTo("Luis");
        assertThat(e.getLastName()).isEqualTo("Pérez");
        assertThat(e.getEmail()).isEqualTo("luis@mail.com");
        assertThat(e.getPassword()).isNull();
    }

    @Test
    @DisplayName("toResponseList mapea cada elemento")
    void toResponseList() {
        List<EmployeeResponse> lista = mapper.toResponseList(List.of(ana(), ana()));
        assertThat(lista).hasSize(2);
        assertThat(lista.get(1).firstName()).isEqualTo("Ana");
    }

    @Test
    @DisplayName("Las entradas null devuelven null (no NullPointerException)")
    void nulos() {
        assertThat(mapper.toResponse(null)).isNull();
        assertThat(mapper.toEntity(null)).isNull();
    }

    @Test
    @DisplayName("El mapper es un bean de Spring (componentModel = \"spring\")")
    void esBeanDeSpring() {
        assertThat(mapper).isNotNull();
        assertThat(mapper.getClass().isAnnotationPresent(org.springframework.stereotype.Component.class)).isTrue();
    }
}

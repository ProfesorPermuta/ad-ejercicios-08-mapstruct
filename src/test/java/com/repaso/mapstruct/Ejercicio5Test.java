package com.repaso.mapstruct;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Ejercicio 5: lógica propia (expression, @Named, default)")
class Ejercicio5Test extends MapperTestBase {

    @Test
    @DisplayName("displayName = firstName + \" \" + lastName")
    void nombreCompleto() {
        assertThat(mapper.toSummary(ana()).displayName()).isEqualTo("Ana García");
    }

    @Test
    @DisplayName("email se devuelve en minúsculas")
    void emailEnMinusculas() {
        assertThat(mapper.toSummary(ana()).email()).isEqualTo("ana.garcia@mail.com");
    }

    @Test
    @DisplayName("Si el email es null, el resumen tiene email null (sin NullPointerException)")
    void emailNulo() {
        Employee e = ana();
        e.setEmail(null);
        assertThat(mapper.toSummary(e).email()).isNull();
    }

    @Test
    @DisplayName("Si no hay apellido, displayName es solo el nombre (sin 'null')")
    void sinApellido() {
        Employee e = ana();
        e.setLastName(null);
        assertThat(mapper.toSummary(e).displayName()).isEqualTo("Ana");
    }
}

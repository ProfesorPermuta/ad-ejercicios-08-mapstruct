package com.repaso.mapstruct;

import java.util.List;

import org.mapstruct.MappingTarget;

/**
 * Mapper de empleados.
 *
 * Ahora es solo una interfaz normal: MapStruct no genera nada. Tu trabajo es
 * añadir las anotaciones (@Mapper, @Mapping, @BeanMapping, @Named...) para que
 * se genere la implementación. NO cambies las firmas de los métodos.
 *
 * Los ejercicios van indicados en cada método.
 */
// TODO Ejercicio 1: anota la interfaz para que MapStruct genere un bean de Spring
public interface EmployeeMapper {

    // ---------------- Ejercicio 1: mapeo básico ----------------
    EmployeeDto toDto(Employee employee);

    Employee toEntity(EmployeeDto dto);

    List<EmployeeDto> toDtoList(List<Employee> employees);

    // ---------------- Ejercicio 2: entidad -> DTO con nombres y formatos distintos ----------------
    EmployeeDetailDto toDetail(Employee employee);

    // ---------------- Ejercicio 3: DTO -> entidad con ignorar / constante / expresión ----------------
    Employee fromDetail(EmployeeDetailDto dto);

    // ---------------- Ejercicio 4: actualizar una entidad existente ----------------
    void update(EmployeeDto dto, @MappingTarget Employee employee);

    void patch(EmployeeDto dto, @MappingTarget Employee employee);

    // ---------------- Ejercicio 5: lógica propia ----------------
    EmployeeSummaryDto toSummary(Employee employee);
}

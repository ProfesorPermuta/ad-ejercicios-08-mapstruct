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
    EmployeeResponse toResponse(Employee employee);

    Employee toEntity(EmployeeRequest request);

    List<EmployeeResponse> toResponseList(List<Employee> employees);

    // ---------------- Ejercicio 2: entidad -> Response con nombres y formatos distintos ----------------
    EmployeeDetailResponse toDetail(Employee employee);

    // ---------------- Ejercicio 3: Request -> entidad con ignorar / constante / expresión ----------------
    Employee fromDetail(EmployeeDetailRequest request);

    // ---------------- Ejercicio 4: actualizar una entidad existente ----------------
    void update(EmployeeRequest request, @MappingTarget Employee employee);

    void patch(EmployeeRequest request, @MappingTarget Employee employee);

    // ---------------- Ejercicio 5: lógica propia ----------------
    EmployeeSummaryResponse toSummary(Employee employee);
}

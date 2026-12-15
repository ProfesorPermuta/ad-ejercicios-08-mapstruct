package com.repaso.mapstruct;

/**
 * DTO "de detalle" con nombres y formatos distintos a la entidad. YA ESTÁ HECHO.
 *   name           <-> firstName
 *   hireDate       <-> hireDate, pero como String "dd/MM/yyyy"
 *   status         <-> status, pero como String ("ACTIVE" / "INACTIVE")
 *   departmentName <-> department.name
 */
public record EmployeeDetailDto(Long id, String name, String email, String hireDate,
                                String status, String departmentName) {}

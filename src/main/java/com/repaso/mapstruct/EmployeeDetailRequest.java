package com.repaso.mapstruct;

/**
 * Detalle que envía el cliente, con nombres y formatos distintos a la entidad. YA ESTÁ HECHO.
 *   name           -> firstName
 *   hireDate       -> hireDate, pero llega como String "dd/MM/yyyy"
 *   status         -> status, pero llega como String ("ACTIVE" / "INACTIVE")
 *   departmentName -> department.name
 */
public record EmployeeDetailRequest(String name, String email, String hireDate,
                                    String status, String departmentName) {}

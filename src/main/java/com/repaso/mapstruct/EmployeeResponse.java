package com.repaso.mapstruct;

/** Lo que devuelve la API: mismos nombres que la entidad y sin password. YA ESTÁ HECHO. */
public record EmployeeResponse(Long id, String firstName, String lastName, String email) {}

package com.repaso.mapstruct;

/** DTO sencillo: mismos nombres que la entidad y sin password. YA ESTÁ HECHO. */
public record EmployeeDto(Long id, String firstName, String lastName, String email) {}

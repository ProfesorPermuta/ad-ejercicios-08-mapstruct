package com.repaso.mapstruct;

/** Lo que envía el cliente: sin id ni password. YA ESTÁ HECHO. */
public record EmployeeRequest(String firstName, String lastName, String email) {}

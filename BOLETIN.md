# Boletín 8: Mappers con MapStruct

Repaso teórico: `08-mapstruct.md` (apuntes del curso)

## Cómo trabajar

1. Abre esta carpeta como proyecto Maven (Java 25). MapStruct y su procesador ya están en el `pom.xml`.
2. Edita **solo** [EmployeeMapper.java](src/main/java/com/repaso/mapstruct/EmployeeMapper.java). Es una interfaz normal: tu trabajo es **añadir anotaciones** para que MapStruct genere la implementación. **No cambies las firmas de los métodos.**
3. Comprueba tu trabajo:
   ```
   mvn test                          # todos los ejercicios
   mvn test -Dtest=Ejercicio3Test    # solo el ejercicio 3
   ```
4. Un ejercicio está **completo cuando todos los tests de su clase pasan**.

Mientras la interfaz no tenga `@Mapper`, todos los tests fallan porque no existe ninguna implementación. Cuando la tenga, los métodos de los ejercicios que aún no has hecho compilan con avisos (`Unmapped target properties`): es normal. La clase generada la puedes ver en `target/generated-sources/annotations` después de `mvn compile`.

## Las clases

| Clase | Campos |
|---|---|
| `Employee` (entidad, con getters y setters) | `id`, `firstName`, `lastName`, `email`, `password`, `hireDate` (`LocalDate`), `status` (enum `Status`), `department` (`Department` con `name`), `active` (boolean), `createdAt` (`LocalDateTime`) |
| `EmployeeRequest` | `firstName`, `lastName`, `email` |
| `EmployeeResponse` | `id`, `firstName`, `lastName`, `email` |
| `EmployeeDetailRequest` | `name`, `email`, `hireDate` (String), `status` (String), `departmentName` |
| `EmployeeDetailResponse` | `id`, `name`, `email`, `hireDate` (String), `status` (String), `departmentName` |
| `EmployeeSummaryResponse` | `displayName`, `email` |

La entidad nunca se expone en la API: lo que envía el cliente es un `...Request` y lo que se le devuelve es un `...Response`. Los `Request` no llevan `id`.

---

## Ejercicio 1: `@Mapper` básico

Anota `EmployeeMapper` con `@Mapper` para que sea un **bean de Spring** (`componentModel = "spring"`). Con eso funcionan `toResponse`, `toEntity` y `toResponseList`: los campos se emparejan por nombre, y `id` y `password`, que no están en el `EmployeeRequest`, quedan a `null`.

Pistas: `@Mapper(componentModel = "spring")`. Una `List` se mapea sola reutilizando el mapeo de un elemento.

---

## Ejercicio 2: entidad → Response con nombres y formatos distintos

`EmployeeDetailResponse toDetail(Employee employee)` debe producir:

| Response | Entidad |
|---|---|
| `name` | `firstName` |
| `hireDate` | `hireDate`, como texto `dd/MM/yyyy` (`15/03/2020`) |
| `status` | `status` como `String` (`"ACTIVE"`) |
| `departmentName` | `department.name` |
| `id`, `email` | igual |

Pistas: `@Mapping(source = ..., target = ...)`, el atributo `dateFormat`, y acceso anidado con punto. El enum → `String` lo hace MapStruct solo. Si `department` es `null`, `departmentName` debe ser `null`.

---

## Ejercicio 3: Request → entidad (`ignore`, `constant`, `expression`)

`Employee fromDetail(EmployeeDetailRequest request)` hace el camino inverso:

- `name` → `firstName`, `hireDate` (`dd/MM/yyyy`) → `LocalDate`, `status` (texto) → enum.
- `departmentName` → `department.name` (se crea el `Department`).
- `id` y `password` → **se ignoran** (quedan `null`).
- `active` → siempre **`true`**.
- `createdAt` → la **fecha y hora actuales**.

Pistas: `@Mapping(target = "password", ignore = true)`, `constant = "true"`, `expression = "java(java.time.LocalDateTime.now())"`, y `target = "department.name"` para el objeto anidado.

---

## Ejercicio 4: actualizar una entidad existente (`@MappingTarget`)

- `update(EmployeeRequest request, @MappingTarget Employee employee)` (para un **PUT**): copia `firstName`, `lastName` y `email` del request sobre la entidad. **Nunca** cambia el `id`. No toca los campos que el request no tiene (`password`, `hireDate`...). Si el request trae un campo a `null`, lo **pisa** con `null`.
- `patch(EmployeeRequest request, @MappingTarget Employee employee)` (para un **PATCH**): igual, pero los campos que vienen a `null` en el request **se ignoran** y la entidad conserva su valor.

Pistas: `@Mapping(target = "id", ignore = true)`; para el patch, `@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)`.

---

## Ejercicio 5: lógica propia

`EmployeeSummaryResponse toSummary(Employee employee)`:

- `displayName` = `firstName` + `" "` + `lastName` (`"Ana García"`). Si no hay apellido (`null` o vacío), solo el nombre, **sin la palabra "null"**.
- `email` en **minúsculas**. Si es `null`, queda `null`.

Pistas: escribe métodos `default` en la propia interfaz y señálalos con `@Named("...")` y `qualifiedByName = "..."`. Para `displayName` el origen es la entidad completa: `source = "."`.

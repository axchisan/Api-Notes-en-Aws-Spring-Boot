# API de notas en Spring Boot

Primeros pasos de una API REST de notas con **Spring Boot** y **Java 17**, pensada como práctica
para luego desplegarla en AWS. Por ahora expone un único endpoint de prueba.

> Proyecto de práctica. La versión seria de un backend en Spring Boot está en
> [creditcore](https://github.com/axchisan/creditcore) y en el backend de
> [calculadora-gastos](https://github.com/axchisan/calculadora-gastos).

## Cómo ejecutarlo

```bash
./mvnw spring-boot:run
curl http://localhost:8080/hello   # → "Hola desde la api de notas!"
```

## Qué hay

| Archivo | Qué hace |
|---|---|
| `NotesapiApplication.java` | Arranque de Spring Boot |
| `NoteController.java` | `GET /hello` |
| `NotesapiApplicationTests.java` | Prueba de que el contexto carga |

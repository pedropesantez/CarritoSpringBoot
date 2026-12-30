# Carrito de compras con Spring Boot

Backend de una aplicación web para gestionar clientes, productos y carritos de compras. Corresponde a la **Fase I** de la práctica de Programación Web: API REST, arquitectura en capas y persistencia con Spring Data JPA y H2.

## Requisitos

- JDK 21 o superior
- IntelliJ IDEA (incluye Maven) o Maven 3.9
- Postman, para ejecutar las pruebas

## Ejecución

**Con IntelliJ IDEA**

1. *Open* y elegir la carpeta del proyecto, donde está `pom.xml`.
2. Esperar a que Maven descargue las dependencias.
3. Ejecutar `CarritoApplication`.

**Con Maven**

```bash
mvn spring-boot:run
```

La API queda disponible en `http://localhost:8081/api/v1`.

## Configuración

Está en `src/main/resources/application.properties`.

| Dato | Valor |
|---|---|
| Puerto | 8081 |
| Consola de H2 | http://localhost:8081/h2-console |
| JDBC URL | `jdbc:h2:file:./data/carritoDB` |
| Usuario | `sa` |
| Contraseña | (vacía) |

Los datos se guardan en la carpeta `data/`, que no se sube al repositorio. Para empezar de cero, detener la aplicación y borrar esa carpeta.

## Servicios web

| Método | URI | Operación |
|---|---|---|
| POST | `/clientes` | Registrar un cliente |
| PUT | `/clientes/{identificacion}` | Actualizar un cliente |
| GET | `/clientes/{identificacion}` | Consultar un cliente |
| GET | `/clientes` | Listar los clientes |
| GET | `/clientes/buscar?texto=` | Buscar por nombres o apellidos |
| GET | `/clientes/{identificacion}/carritos` | Carritos de un cliente |
| POST | `/productos` | Registrar un producto |
| PUT | `/productos/{codigo}` | Actualizar un producto |
| GET | `/productos/{codigo}` | Consultar un producto |
| GET | `/productos` | Listar los productos |
| GET | `/productos/buscar?nombre=` | Buscar por nombre |
| GET | `/productos/precio?min=&max=` | Consultar por rango de precios |
| POST | `/carritos` | Crear un carrito para un cliente |
| GET | `/carritos` | Listar los carritos |
| GET | `/carritos/{id}` | Consultar un carrito |
| POST | `/carritos/{id}/productos` | Agregar un producto con su cantidad |
| PUT | `/carritos/{id}/productos/{codigo}` | Actualizar la cantidad de un producto |
| GET | `/carritos/{id}/productos` | Productos de un carrito |

Códigos de respuesta: `200` consulta o actualización correcta, `201` recurso creado, `404` recurso inexistente, `409` identificación, código o producto repetido.

## Diseño

![Diagrama de clases](docs/diagrama_clases.png)

![Modelo de datos](docs/modelo_datos.png)

```
src/main/java/ec/edu/ups/carrito
├── controllers    Reciben las peticiones HTTP
├── services       Reglas de negocio y conversión a DTO
├── repositories   Acceso a datos y consultas personalizadas
├── models         Entidades JPA
├── dto            Datos de entrada y salida de la API
└── exceptions     Excepciones y manejador global
```

## Pruebas

La colección `postman/Carrito_FaseI.postman_collection.json` contiene las pruebas P1 a P19, cada una en su carpeta.

1. Iniciar la aplicación con la base vacía (sin la carpeta `data/`).
2. En Postman, *Import* y elegir el archivo de la colección.
3. Ejecutar las peticiones en orden o usar *Run* sobre la colección completa.

Si se repite la colección sin vaciar la base, los registros devuelven `409` porque ya existen. La prueba P20 se hace en la consola de H2.

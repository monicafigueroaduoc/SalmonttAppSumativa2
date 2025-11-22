## Autor del proyecto
_**Nombre completo:** Mónica Figueroa
_**Sección:** 2
_**Analista Programador Computacional**

---

## Descripción general del proyecto
El proyecto SalmonttAppSumativa2 consiste en el desarrollo de una aplicación Java orientada a objetos que gestiona información relacionada con centrlos de cultivo de Salmón. A apartir de un archivo externo (`centros.txt`), la aplicación:

- Carga los centros de cultivo desde un archivo de texto.
- Los almacena en una colección de tipo ArrayList.
- Permite realizar operaciones sobre los datos como:
  - Listar.
  - Filtrar por producción.
  - Calcular totales.
- Implementa composición mediante trabajadores asociados a un centro.
- Organiza el código en capas y paquetes.

## Objetivos del proyecto

### Uso de colecciones
- Utilizar List y ArrayList para almacenar y manipular datos.
- Aplicar operaciones como recorrido, búsqueda, inserción y filtrado.
- Implementar métodos de apoyo (Calcular total, filtrar datos, etc.)

### Estructuras de datos personalizadas
- Crear clases propias:

  - CentroCultivo.
  - Persona.
  - Direccion.
  - Contrato.
- Aplicar composición entre clases.
- Manipular listas de objetos dentro de entidades.
- Encapsular correctamente los atributos mediante getters/setters.

### Estructura del proyecto en paquetes
- Organizar el código en paquetes por responsabilidad:

 - data.
 - model.
 - service.
 - app.

## Estructura del proyecto
```SalmonttAppSumativa2
├ .idea/
├ .mvn/
├ docs/
├ src/
|  └ main/
|     ├ java/
|     |  └ org.example/
|     |     ├ app/
|     |     |  └ Main.java
|     |     ├ data/
|     |     |  └ GestorDatos.java
|     |     ├ model/
|     |     |  ├ CentroCultivo.java
|     |     |  ├ Persona.java
|     |     |  ├ Direccion.java
|     |     |  └ Contrato.java
|     |     ├ service/
|     |     |  └ CentroService.java
|     └ resources/
|         └ centros.txt
├ test/
├ target/
├ .gitignore
├ pom.xml
└ README.md
```

## Instrucciones para clonar y ejecutar el proyecto
1. Clonar el repositorio desde GitHub.
```bash
Git clone [https://github.com/monicafigueroaduoc/SalmonttAppSumativa2.git]
```
2. Abre el proyecto en IntelliJ IDEA.
3. Ejecutar la clase org.example.app.Main.
4. La consola mostrará:
    
   - Listado completo de centros.
   - Centros con producción mayor a 1500 toneladas.
   - Producción total.
   - Composición con trabajadores adicionados manualmente.




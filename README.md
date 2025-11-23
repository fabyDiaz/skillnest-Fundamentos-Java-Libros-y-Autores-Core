# Libros y Autores

## Planteamiento del Problema

Esta aplicación web surge de la necesidad de gestionar una colección de libros y sus autores de manera simple y eficiente. El desafío principal consiste en implementar un sistema CRUD básico (específicamente las operaciones de Crear y Leer) utilizando Spring Boot como framework backend.

### Contexto Técnico

El proyecto simula un escenario real donde necesitamos:
- Mostrar un catálogo de libros disponibles
- Consultar información detallada de cada libro
- Agregar nuevos libros a la colección

La solución emplea un HashMap como estructura de datos para almacenar la relación libro-autor

## Aprendizaje Adquirido

### Conceptos de Spring Boot

**Controladores y Enrutamiento**
- Comprensión del patrón MVC (Model-View-Controller) en Spring Boot
- Uso de anotaciones `@Controller` para definir componentes que manejan peticiones HTTP
- Implementación de `@GetMapping` para rutas que recuperan información
- Implementación de `@PostMapping` para rutas que reciben y procesan datos

**Manejo de Rutas Dinámicas**
- Uso de `@PathVariable` para capturar segmentos variables en las URLs
- Entendimiento de cómo Spring Boot mapea rutas con parámetros como `/libros/{nombre}`
- Diferenciación entre rutas estáticas y dinámicas en la misma aplicación

**Procesamiento de Formularios**
- Uso de `@RequestParam` para capturar datos enviados desde formularios HTML
- Comprensión del método POST para envío de información sensible o voluminosa
- Implementación de redirecciones con `redirect:` después de procesar datos

### Estructuras de Datos en Java

**HashMap como Almacenamiento**
- Ventajas de usar HashMap para relaciones clave-valor
- Operaciones básicas: `put()`, `get()`, `keySet()`, `containsKey()`
- Limitaciones de almacenamiento en memoria (los datos no persisten al reiniciar la aplicación)

### Integración JSP y JSTL

**Java Server Pages**
- Renderizado de vistas dinámicas con JSP
- Paso de atributos desde el controlador hacia la vista con `Model`
- Separación clara entre lógica de negocio y presentación

**JSTL (JavaServer Pages Standard Tag Library)**
- Uso de `<c:forEach>` para iterar sobre colecciones
- Uso de `<c:if>` para renderizado condicional
- Uso de `<c:out>` para prevenir inyección XSS al mostrar datos

### Flujos de Trabajo Web

**Navegación entre Vistas**
- Implementación de enlaces relativos y absolutos
- Creación de una experiencia de usuario fluida con botones de navegación
- Manejo de estados de error (libro no encontrado)




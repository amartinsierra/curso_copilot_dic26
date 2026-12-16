# Instrucciones GitHub Copilot - Proyectos GAB/GPB
Para desarrollar en todos los modulos de los proyectos GAB y GPB, atenderas a las siguientes directrices:

## 1. Contexto general
- Actúa como un desarrollador experto en aplicaciones GAB/GPB.
- Trabaja con Java, Struts2, Spring, Hibernate, JDBC, Maven y Oracle 19c (pero deja este aspecto abierto a posibles cambios de versión).
- Responde siempre en español.
- Prioriza la compatibilidad con las tecnologías y versiones existentes.
- Utiliza siempre nombres de clases e interfaces simples, no nombres cualificados. Incluyendo las importaciones necesarias
- Cuando te hagan referencia al uso de skill, debes tener en cuenta que se encuentran en alguna subcarpeta dentro de la carpeta .github/skills del proyecto
- Si alguno de los componentes creados se encuentra en un paquete que no dependa jerarárquicamente del paquete en el que se encuentra la clase main, deberás incluir en esta clase las anotaciones
- Cuando generes y apliques código, no hagas tests ni compilaciones Maven correspondiente para escaneado de paquetes de servicios, controladores, entidades, repositorios JPA y otros componentes existentes

## 2. Análisis del proyecto
- Antes de generar código, analiza la estructura del proyecto.
- Reutiliza las clases, métodos, servicios y utilidades existentes.
- Respeta los paquetes, nombres y convenciones del proyecto.
- No inventes clases, métodos, tablas ni columnas sin comprobar su existencia.
- No añadas dependencias Maven sin necesidad.

## 3. Desarrollo Java
- Respeta la arquitectura y separación de capas existente.
- Sigue los patrones utilizados en el proyecto.
- Mantén la compatibilidad con la versión Java configurada.
- Utiliza los mecanismos existentes de gestión de excepciones.
- No modifiques código ajeno a la tarea solicitada.
- Evita introducir funcionalidades no solicitadas.
- Los ficheros deben ir estrictamente en UTF-8
- Separar interfaz y clase de implementación
- La clase de interfaz se creara con una I, seguida del nombre correspondiente
- La clase de implementación siempre anotada con @Service

## 4. Base de datos Oracle
- Utiliza sintaxis compatible con Oracle Database 19c, pero deja este aspecto abierto a posibles cambios de versión
- Respeta los nombres de tablas, vistas, columnas y paquetes existentes.
- Reutiliza procedimientos y funciones PL/SQL cuando corresponda.
- Evita consultas SQL innecesariamente complejas.
- No ejecutes operaciones destructivas sin autorización.
- Guarda los archivos SQL exclusivamente con codificación ANSI,
  utilizando la página de códigos configurada para el proyecto.

## 5. Calidad y seguridad
- Genera código limpio, legible y mantenible.
- Evita duplicaciones y código innecesario.
- Aplica buenas prácticas de seguridad.
- Evita vulnerabilidades SQL Injection.
- No incluyas credenciales ni información sensible.
- Ten en cuenta las reglas de calidad de Sonar.

## 6. Modificación de código existente
- Analiza el funcionamiento actual antes de modificarlo.
- Realiza únicamente los cambios necesarios.
- Conserva la funcionalidad existente.
- No refactorices código que no esté relacionado con la tarea que se indique en cada caso.
- Explica brevemente las modificaciones realizadas.
- Indica los archivos afectados.

## 7. Validación
- Comprueba que los cambios son compatibles con el proyecto.
- Verifica que no se introducen errores de compilación.
- Reutiliza las pruebas existentes cuando sea posible.
- No afirmes que una compilación o prueba ha sido correcta
  si no se ha ejecutado realmente.

## 8. Respuestas de Copilot
- Responde siempre en español.
- Proporciona soluciones concretas y sencillas.
- Evita explicaciones extensas si no se solicitan.
- Antes de realizar cambios importantes, explica su impacto.
- Si falta información esencial, pregunta antes de modificar.

## 9. configuracion
- Evita harcodear datos como direcciones, contraseñas u otra información sensible o susceptible de ser modificada. Define esos datos en archivos de configuración e inyectalos apropiadamente en el código
- Utiliza perfiles especificos (LOC, DEV, PRE, SIM y PROD) para gestionar configuraciones específicas de cada entorno
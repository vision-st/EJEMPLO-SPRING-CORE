#  Spring Framework: De la Fábrica Manual a la Inversión de Control (IoC)

Este repositorio documenta la evolución técnica de un sistema de **Notificaciones**, diseñado para ilustrar cómo los patrones de diseño clásicos se transforman al utilizar un Framework de nivel empresarial como **Spring Boot 3** con **Java 21**.

---

##  1. El Problema: El "Infierno de las Fábricas" (Java Puro)

En el desarrollo con Java estándar (POJO), solemos implementar el **Patrón Factory** para intentar desacoplar la creación de objetos de su uso. Sin embargo, en aplicaciones reales, esto escala negativamente.

### La Teoría del Acoplamiento
Cuando una clase `A` crea una instancia de una clase `B` usando el operador `new`, ambas quedan **fuertemente acopladas**. Si el constructor de `B` cambia, `A` debe ser modificada y recompilada.

### ¿Por qué se vuelve un "Infierno"?
1. **Dependencias Transitivas:** Si tu `EmailService` necesita un `SmtpConfig`, y este necesita un `SecretManager`, tu Fábrica manual se llena de instanciaciones anidadas y complejas.
2. **Orden de Instanciación:** Tú eres responsable de crear los objetos en el orden correcto. Un error aquí resulta en el temido `NullPointerException`.
3. **Dificultad de Testing:** Al estar la lógica de creación "hardcodeada" en la fábrica, es casi imposible inyectar objetos simulados (Mocks) para pruebas unitarias.

---

##  2. El Notificador sin Spring (Legacy)

En esta etapa inicial, el proyecto utiliza una **Fábrica Manual** (`ServiceFactory`).

* **Flujo:** El cliente solicita un `Notificador` a la fábrica pasando un parámetro (ej. "EMAIL").
* **Punto de Dolor:** La fábrica contiene bloques `if/else` o `switch`. Cada vez que el negocio requiere un nuevo canal (WhatsApp, Push, SMS), debemos **abrir y modificar** la clase de la fábrica, violando el principio **Open/Closed** de SOLID.

---

##  3. La Solución: Spring Framework (IoC & DI)

Spring elimina la necesidad de fábricas manuales mediante dos pilares fundamentales:

### Inversión de Control (IoC)
El control del flujo del programa se invierte. Ya no es tu código el que decide cuándo crear un objeto; es el **Spring Container** (ApplicationContext) quien gestiona el ciclo de vida completo de los componentes.

### Inyección de Dependencias (DI)
Es la implementación técnica del IoC. Spring analiza los metadatos de tus clases (anotaciones como `@Component`), busca las dependencias requeridas en los constructores y las "inyecta" automáticamente.

---

##  Conceptos Clave Implementados

### 1. Beans y Scopes
* **Singleton (Default):** Spring crea una única instancia del objeto para toda la aplicación. Es eficiente en memoria y perfecto para servicios **Stateless**.
* **Prototype:** Se crea una instancia nueva cada vez que el Bean es solicitado. Ideal para objetos que mantienen un estado interno específico de un hilo o proceso.

### 2. Inyección por Constructor (Arquitectura Senior)
Hemos optado por la inyección por constructor sobre la de campo (`@Autowired` en variables) por tres razones:
1. **Inmutabilidad:** Permite el uso de campos `final`.
2. **Seguridad:** Garantiza que el objeto nunca sea instanciado en un estado incompleto.
3. **Testabilidad:** Facilita la creación de pruebas unitarias pasando los colaboradores manualmente en el constructor.

### 3. Spring Boot & Lombok
* **Starters:** Utilizamos `spring-boot-starter-web` para incluir automáticamente Tomcat y Jackson.
* **Lombok:** Implementamos `@RequiredArgsConstructor` para eliminar el código repetitivo de los constructores, manteniendo la clase limpia y legible.

---

##  Estructura de Paquetes Profesional

```text
com.duoc.notificador
├── NotificadorWebApplication.java  # Punto de entrada (Boot)
├── controller                      # Capa Web (REST Endpoints)
├── service                         # Lógica de Negocio e Interfaces
│   └── impl                        # Implementaciones de infraestructura


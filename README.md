# Playwright Java Automation - SauceDemo

Este proyecto es una suite de pruebas automatizadas desarrollada con **Java** y **Playwright**, enfocada en validar el flujo principal de compra en la plataforma [SauceDemo (Swag Labs)](https://www.saucedemo.com/).

## 🚀 Características Principales

- **Multi-Navegador:** Soporte configurado para Chrome, Microsoft Edge y Firefox.
- **Ejecución en Paralelo:** Configurado mediante JUnit 5 para reducir tiempos de ejecución.
- **Evidencias Completas:** Generación automática de screenshots por cada paso, grabación de video de la sesión y captura de logs de la consola del navegador.
- **Reportes Avanzados:** Integración con **Allure Report** para una visualización detallada del timeline y pasos de prueba.

## 🛠️ Patrón de Diseño

El proyecto implementa el patrón de diseño **Page Object Model (POM)**. 
- **Ventaja:** Desacopla la lógica de las pruebas de la estructura de la interfaz de usuario, facilitando el mantenimiento y la reutilización de código.
- **Estructura:** Las interacciones con cada página (Login, Inventario, Carrito, etc.) están encapsuladas en clases dentro del paquete `pages`.

## 📋 Flujo Automatizado

La prueba `testPurchaseFlow` realiza un ciclo completo de compra ("End-to-End"):
1. **Autenticación:** Login con el usuario `standard_user`.
2. **Selección de Productos:** Adición de múltiples artículos al carrito (Backpack, Bolt T-Shirt, Bike Light).
3. **Gestión de Carrito:** Validación y navegación hacia el Checkout.
4. **Información de Envío:** Registro de datos del cliente (Nombre, Apellido, Código Postal).
5. **Finalización:** Revisión del resumen de compra (`Overview`) y confirmación del pedido.

## 💻 Requisitos

- Java 21 o superior.
- Maven 3.8+.

## 🏃 Ejecución de Pruebas

Puedes ejecutar las pruebas utilizando los siguientes comandos de Maven:

### Comandos Generales
- **Ejecución Total (Paralelo):** `mvn clean test`
- **Solo Headless:** `mvn test -Dheadless=true`
- **Solo Headed (Ver navegador):** `mvn test -Dheadless=false`

### Ejecución por Navegador Específico

#### Chrome
```bash
mvn test -Dbrowser=Chrome -Dheadless=true
mvn test -Dbrowser=Chrome -Dheadless=false
```

#### Microsoft Edge
```bash
mvn test -Dbrowser=Edge -Dheadless=true
mvn test -Dbrowser=Edge -Dheadless=false
```

#### Firefox
```bash
mvn test -Dbrowser=Firefox -Dheadless=true
mvn test -Dbrowser=Firefox -Dheadless=false
```

## 📊 Reportes con Allure

Para visualizar los resultados de las pruebas de forma gráfica y consultar el Timeline, Screenshots y Videos:

1. **Generar y abrir el reporte automáticamente:**
   ```bash
   mvn allure:serve
   ```
   *Este comando inicia un servidor local para que el reporte funcione correctamente en tu navegador.*

2. **Solo generar el reporte (en la carpeta `target/allure-report`):**
   ```bash
   mvn allure:report
   ```

---
**Nota sobre el Timeline:** Si abres el archivo `index.html` del reporte directamente desde el explorador de archivos, el Timeline podría aparecer vacío debido a políticas de seguridad del navegador (CORS). Se recomienda siempre usar `mvn allure:serve`.

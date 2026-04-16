# 🧪 Automatización de Pruebas Web con Playwright y Cucumber

---

## 📌 ¿Qué es este proyecto?

Este proyecto es una **automatización de pruebas** para una página web.

👉 En palabras simples:
Simula lo que haría una persona en un navegador (como hacer login, agregar productos, comprar, etc.), pero de forma automática.

---

## 🎯 ¿Para qué sirve?

Sirve para verificar que una página web funciona correctamente sin tener que probar todo manualmente.

💡 Ejemplo:

* Ingresar usuario y contraseña
* Verificar que el login funciona
* Agregar productos al carrito
* Completar una compra

Todo esto lo hace el sistema automáticamente.

---

## 🧰 Tecnologías utilizadas

* ☕ **Java** → lenguaje de programación
* 🎭 **Playwright** → controla el navegador (como Chrome)
* 🥒 **Cucumber** → permite escribir pruebas en lenguaje simple (Given, When, Then)
* 📦 **Maven** → herramienta para ejecutar el proyecto

---

## 🌐 Página que se prueba

Este proyecto prueba la web:

👉 https://www.saucedemo.com/

---

## 📁 Estructura del proyecto

```bash
src/
 ├── test/
 │   ├── java/
 │   │   ├── config/          → configuración del navegador
 │   │   ├── steps/           → acciones (login, carrito, etc.)
 │   │   ├── stepsdefinitions → conexión con Cucumber
 │   │   └── page/            → elementos de la página
 │
 │   └── resources/
 │       └── features/        → escenarios de prueba (Gherkin)
```

---

## 🧪 ¿Qué pruebas realiza?

El proyecto automatiza:

✔ Login correcto
✔ Login incorrecto (mensaje de error)
✔ Agregar productos al carrito
✔ Ver carrito
✔ Proceso de compra

---

## ▶️ ¿Cómo ejecutar el proyecto?

### 1. Requisitos

Debes tener instalado:

* Java (JDK 11 o superior)
* Maven

---

### 2. Ejecutar pruebas

Abre la terminal en la carpeta del proyecto y ejecuta:

```bash
  mvn test
```
*Tambien se ejecuta por medio del "RunnerTest"

---

## 👀 ¿Qué verás?

👉 Se abrirá el navegador automáticamente 
👉 El sistema ejecutará acciones como si fuera un usuario
👉 Verás cómo navega solo (login, clics, etc.)

---

## ⚙️ Configuración importante

El navegador se configura en:

```bash
  DriverManager.java
```

Ahí puedes cambiar:

* Velocidad del test (`slowMo`)
* Navegador visible o no (`headless`)
* Tamaño de pantalla (maximizado)

---

## 📸 Evidencia (screenshots)

El sistema toma capturas de pantalla automáticamente durante las pruebas.

👉 Sirven como evidencia de lo que ocurrió.

---

## 💡 Buenas prácticas usadas

✔ Código organizado por responsabilidades
✔ Uso de Page Object Model
✔ Separación entre lógica y pruebas
✔ Configuración centralizada

---

## 🚀 ¿Por qué es importante?

Este tipo de automatización se usa en empresas para:

* Detectar errores rápidamente
* Ahorrar tiempo
* Mejorar la calidad del software

---

## 🧠 Conclusión

Este proyecto demuestra cómo automatizar pruebas web de forma profesional usando herramientas modernas.

---

## 👨‍💻 Autor

QA - José Eduardo Chipana Cáceres

---

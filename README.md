# 📦 Sistema de Administración de Pedidos (Shein)

Este proyecto consiste en el desarrollo de un sistema web para la administración y visualización de pedidos y sus productos, utilizando una arquitectura multicapa.

El sistema permite:

* 📋 Listar pedidos
* 🛍️ Visualizar los productos de cada pedido
* 💰 Calcular el total dinámico del pedido
* 🌐 Consumir servicios REST
* 🔗 Integrar consumo de API externa

---

## 🏗️ Arquitectura del proyecto

El sistema está dividido en cuatro proyectos principales:

```
shein-model   → Modelado de entidades
shein-core    → Controladores y conexión a base de datos
shein-rest    → Servicios REST
shein-front   → Interfaz web (HTML, JS, CSS, Bootstrap)
```

Esto permite mantener una separación clara de responsabilidades y facilita el mantenimiento del sistema.

---

## ⚙️ Tecnologías utilizadas

* Java
* JDBC
* Jersey (REST)
* Gson
* MySQL
* HTML
* JavaScript (Fetch API)
* Bootstrap

---

## 🚀 Funcionalidades principales

### ✅ Listar pedidos

Se consumen desde el servicio REST y se muestran en forma de tarjetas y tabla.

### ✅ Visualizar productos de un pedido

Al seleccionar un pedido se realiza una petición al servicio REST para obtener los productos relacionados.

### ✅ Total dinámico

El total del pedido se calcula dinámicamente en el frontend utilizando JavaScript.

---

## ▶️ Cómo ejecutar el proyecto

1. Ejecutar la base de datos en MySQL.
2. Levantar el proyecto **shein-rest** en el servidor (Tomcat / Glassfish).
3. Abrir el archivo `index.html` del proyecto **shein-front** en el navegador.

---

## 👩‍💻 Autor

Proyecto desarrollado como práctica académica para el aprendizaje de arquitectura multicapa, consumo de APIs y desarrollo web.

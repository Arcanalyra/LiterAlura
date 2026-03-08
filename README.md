# 📚 Literalura

**Literalura** es una aplicación de consola desarrollada en **Java** que permite explorar libros y autores utilizando la API pública **Gutendex**, basada en el catálogo de **Project Gutenberg**.

El programa permite buscar libros, guardar información en una base de datos y consultar diferentes estadísticas relacionadas con autores y libros.

---

## 🚀 Funcionalidades

El menú principal permite realizar las siguientes acciones:

1. 🔎 **Buscar libro por título**
   Consulta la API de Gutendex y guarda el libro encontrado en la base de datos.

2. 📖 **Listar libros registrados**
   Muestra todos los libros almacenados en la base de datos.

3. ✍️ **Listar autores registrados**
   Presenta los autores guardados junto con sus fechas de nacimiento y fallecimiento.

4. 🧠 **Listar autores vivos en un determinado año**
   Permite consultar qué autores estaban vivos en un año específico.

5. 🌎 **Listar libros por idioma**
   Filtra los libros guardados según el idioma.

6. 📊 **Estadísticas de descargas**
   Muestra información estadística sobre la cantidad de descargas de los libros.

---

## 🛠️ Tecnologías utilizadas

* ☕ **Java 17**
* 🌱 **Spring Boot**
* 🗄 **Spring Data JPA**
* 🐘 **PostgreSQL**
* 📦 **Maven**
* 🌐 **API Gutendex**
* 🔄 **Jackson (JSON parsing)**

---

## 🌍 API utilizada

Este proyecto consume la API pública:

**Gutendex**

https://gutendex.com/

Esta API proporciona acceso al catálogo completo de **Project Gutenberg**, con información sobre:

* títulos
* autores
* idiomas
* número de descargas
* enlaces a textos completos

---

## 📂 Estructura del proyecto

```
literalura
│
├── model
│   ├── Autor.java
│   └── Libro.java
│
├── repository
│   ├── AutorRepository.java
│   └── LibroRepository.java
│
├── service
│   └── ConsumoAPI.java
│
├── principal
│   └── Principal.java
│
└── LiteraluraApplication.java
```

---

## ⚙️ Instalación

1️⃣ Clonar el repositorio

```bash
git clone http...
```

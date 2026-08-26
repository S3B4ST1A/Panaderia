# Panaderia

Aplicación web full-stack para la administración de una panadería, desarrollada como proyecto académico. Permite gestionar la información del negocio mediante una interfaz sencilla e intuitiva, con control de acceso según el rol del usuario autenticado.

## Descripción

El sistema está compuesto por un backend en **Spring Boot** conectado a una base de datos **MySQL**, y un frontend en **HTML, CSS y JavaScript puro** (sin frameworks), que consume la API REST expuesta por el backend.

Incluye un módulo de autenticación con inicio de sesión, donde cada usuario tiene asignado un rol (por ejemplo, `ADMIN`) que determina a qué secciones del sistema puede acceder. Actualmente, el módulo principal implementado es la **gestión de personas** (clientes, empleados u otros registros asociados al negocio), con operaciones CRUD completas: creación, listado, edición y eliminación de registros, todo reflejado en tiempo real en una tabla dinámica.

## Características principales

- **Inicio de sesión con roles**: acceso restringido a ciertas vistas según el rol del usuario (por ejemplo, solo un `ADMIN` puede gestionar personas).
- **CRUD de Personas**: formulario para registrar, editar y eliminar personas, con validación de campos obligatorios.
- **Persistencia de sesión**: la sesión del usuario se mantiene mientras la pestaña del navegador esté abierta (`sessionStorage`).
- **Interfaz responsiva y ligera**: sin dependencias externas de frontend, estilos personalizados en CSS puro.
- **API REST**: comunicación entre frontend y backend mediante `fetch`, con endpoints organizados por recurso (`/api/personas`, `/api/login`, etc.).

## Tecnologías utilizadas

**Backend**
- Java + Spring Boot
- Spring Data JPA / Hibernate
- MySQL

**Frontend**
- HTML5
- CSS3
- JavaScript (Vanilla)

## Estructura del proyecto

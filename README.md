# LogisTrack Express - Módulo de Tracking Logístico (Arquitectura Escalable)

Portal de tracking de envíos diseñado como prueba técnica. Esta versión está construida sobre una arquitectura escalable y robusta utilizando Java Spring Boot para el backend y React (Vite) para el frontend.

## Arquitectura

- **Backend (Spring Boot 3 + Java 17)**: API RESTful altamente escalable. Implementa inyección de dependencias, un filtro personalizado para autenticación Bearer Token y estructura en capas puras (Controller, Service, Model, Security).
- **Frontend (React 18 + Vite)**: Aplicación SPA (Single Page Application) empaquetada con Vite para máxima velocidad. Utiliza variables de estado, fetch nativo y `Lucide-React` para la iconografía, manteniendo la estética premium del "Glassmorphism" con puro CSS.
- **Docker-Compose**: Orquestación en contenedores. El backend se compila utilizando multi-stage build con Maven/Eclipse-Temurin, y el frontend se empaqueta con Node y se sirve eficientemente a través de NGINX.

## Instrucciones de Instalación y Ejecución

### Opción 1: Docker Compose (Recomendada) 🐳

La forma más sencilla de ejecutar todo el stack (Frontend + Backend) es usando Docker Compose.

1. **Levantar los servicios:**
   ```bash
   docker-compose up --build
   ```
2. **Acceder a la Aplicación:**
   Abre tu navegador en: `http://localhost:3000`

### Opción 2: Ejecución Local Independiente

#### 1. Backend (Spring Boot)
1. Navega a la carpeta `backend/`.
2. Asegúrate de tener Maven 3+ y Java 17+ instalados.
3. Ejecuta:
   ```bash
   mvn spring-boot:run
   ```
   *El backend correrá en `http://localhost:8080`*

#### 2. Frontend (React/Vite)
1. Navega a la carpeta `frontend/`.
2. Instala dependencias:
   ```bash
   npm install
   ```
3. Inicia el servidor de desarrollo:
   ```bash
   npm run dev
   ```

## Guías de Prueba Incluidas en el Sistema

Ingresa cualquiera de estas guías en el buscador para ver distintos resultados:
- **`TRK-1001`**: En Tránsito
- **`TRK-1002`**: Entregado
- **`TRK-1003`**: Retenido en Aduana
- **`TRK-1004`**: En Tránsito (Hub regional)
- **`TRK-1005`**: Programado para Entrega

## Estructura de Datos (In-Memory)

```mermaid
classDiagram
    class Guia {
        -String guia
        -String estadoActual
        -String ubicacionActual
        -List~Historial~ historial
    }
    class Historial {
        -String estado
        -String ubicacion
        -LocalDateTime fechaHora
        -String nota
    }
    Guia "1" *-- "*" Historial : Contiene
```

## IA y Herramientas Utilizadas
- **IA**: Se utilizó el modelo para orquestar la migración desde un stack simple a una arquitectura empresarial (`Spring Boot` + `React`) respetando los requerimientos de la prueba, asegurando integración entre Maven, Vite, Docker y filtros de seguridad HTTP Servlets.
- **Herramientas**: Vite, Spring Boot, Docker, Nginx.

---
Para más detalles técnicos de la API, revisar `API_DOCS.md`.

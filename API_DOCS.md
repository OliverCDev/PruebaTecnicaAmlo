# Documentación de API - LogisTrack Express (Spring Boot)

La API REST del sistema provee un endpoint para consultar el estado e historial completo de los paquetes mediante su identificador único (Número de Guía). Construida sobre Spring Web.

---

## Endpoint: Consultar Tracking

Obtiene la información detallada de un envío, incluyendo su ubicación actual, estado y todo el historial cronológico de su ruta.

- **URL:** `/api/tracking/{guia}`
- **Method:** `GET`

### Headers Requeridos

La API se encuentra protegida mediante token implementada en una capa `jakarta.servlet.Filter`. Se debe incluir el siguiente Header:

| Clave | Valor | Descripción |
| :--- | :--- | :--- |
| `Authorization` | `Bearer logistica2024` | Token de acceso |

### Parámetros de Ruta (URL Path)

| Parámetro | Tipo | Descripción |
| :--- | :--- | :--- |
| `guia` | `string` | Número de guía alfanumérico. Ej: `TRK-1001` |

---

## Respuestas

### 1. Respuesta Exitosa (`200 OK`)

Devuelve el objeto completo del envío con el historial ordenador cronológicamente.

```json
{
  "guia": "TRK-1001",
  "estadoActual": "En Tránsito",
  "ubicacionActual": "Bodega Central Mixco",
  "historial": [
    {
      "estado": "Recolección",
      "ubicacion": "Centro de Acopio Zona 1",
      "fechaHora": "2024-03-24T08:30:00",
      "nota": null
    },
    {
      "estado": "Clasificación",
      "ubicacion": "Bodega Central Mixco",
      "fechaHora": "2024-03-24T14:45:00",
      "nota": null
    }
  ]
}
```

### 2. Error: Guía no encontrada (`404 Not Found`)

Cuando la guía enviada no existe en la estructura de datos.

```json
{
  "error": "La guía XYZ-999 no fue encontrada en el sistema."
}
```

### 3. Error: Parámetro Inválido (`400 Bad Request`)

Cuando se envían caracteres especiales no permitidos en el campo de la guía, gracias al Regex Validator en el Controller.

```json
{
  "error": "El número de guía contiene caracteres no válidos."
}
```

### 4. Error: No Autorizado (`401 Unauthorized`)

Cuando no se envía el Header `Authorization` o el token proporcionado es inválido.

```json
{
  "error": "No autorizado. Token inválido o ausente."
}
```

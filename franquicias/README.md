# Proyecto Franquicias (Spring WebFlux + R2DBC + MySQL)

## Ejecucion rapida con Docker
```bash
docker compose up -d --build
```

## Endpoints principales
- `POST /api/franquicias` -> `{"nombre": "Mi Franquicia"}`
- `GET /api/franquicias`
- `POST /api/franquicias/{franquiciaId}/sucursales` -> `{"nombre": "Sucursal Norte"}`
- `POST /api/sucursales/{sucursalId}/productos` -> `{"nombre": "Jean Clasico", "stock": 15}`
- `DELETE /api/productos/{productoId}`
- `PATCH /api/productos/{productoId}/stock` -> `{"stock": 20}`
- `GET /api/franquicias/{franquiciaId}/productos/mayor-stock`

# Purple Sky Ecommerce Microservicios

## Servicios incluidos
- **product-service**: Catálogo de productos.
- **order-service**: Pedidos y checkout de invitado.
- **payment-service**: Pagos para invitados.
- **user-service**: Gestión de usuarios (opcional).
- **email-service**: Envíos de correo (opcional).

## Ejecución rápida
1. Configura tu `docker-compose.yaml` con las contraseñas y puertos correctos.
2. Inicia con `docker-compose up`.
3. Cada servicio se expone en un puerto diferente (8081-productos, 8082-pedidos, etc.)

## Endpoints destacados

- Productos: `GET|POST /api/products`
- Pedidos (Guest): `POST /api/orders/guest`
- Pagos (Guest): `POST /api/payments/guest`

_Modifica los modelos y controladores según la lógica de negocio que necesites._
# Campo Fresco - Aplicación Android (Java)

Aplicación móvil para la verdulería **Campo Fresco**: ofertas, pedidos y retiro con GPS.

## Requisitos
- Android Studio (Hedgehog o superior)
- SDK 34, minSdk 24
- API Key de Google Maps (reemplazar en `AndroidManifest.xml`)

## Credenciales de prueba
- Usuario: `cliente`
- Contraseña: `campo123`

## Estructura
| Archivo | Descripción |
|---|---|
| `LoginActivity` | Seguridad: inicio de sesión con SharedPreferences |
| `MainActivity` | Menú principal (LinearLayout, Buttons) |
| `OfertasActivity` + `ProductoAdapter` | RecyclerView con CardViews (ConstraintLayout) |
| `PedidoActivity` | TableLayout + Spinner + ScrollView, guarda en SQLite |
| `MapaActivity` | GPS y Google Maps, marca punto de retiro |
| `SensoresActivity` | Acelerómetro y sensor de luz |
| `DBHelper` | Base de datos SQLite (productos y pedidos) |

## Flujo
1. Login -> 2. Menú -> 3. Ver ofertas / Realizar pedido / Marcar retiro en mapa / Sensores / Historial

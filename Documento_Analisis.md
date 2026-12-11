# Análisis de Requisitos - Verdulería "Campo Fresco"

## 1. Objetivo
Desarrollar una aplicación móvil Android (Java) que permita a los clientes de la
verdulería Campo Fresco conocer ofertas, visualizar productos con imágenes,
realizar pedidos e indicar mediante GPS el punto de retiro.

## 2. Requisitos funcionales
| ID | Requisito | Componente |
|---|---|---|
| RF1 | Inicio de sesión seguro | LoginActivity (validación + SharedPreferences) |
| RF2 | Visualizar ofertas con imágenes | OfertasActivity (RecyclerView + CardView) |
| RF3 | Realizar pedidos | PedidoActivity (Spinner + TableLayout + Firestore) |
| RF4 | Indicar ubicación de retiro con GPS | MapaActivity (Google Maps + FusedLocation) |
| RF5 | Lectura de sensores | SensoresActivity (acelerómetro, luz) |
| RF6 | Historial de pedidos | HistorialPedidosActivity (Firestore) |

## 3. Requisitos no funcionales
- Lenguaje: Java, minSdk 24, targetSdk 34.
- Base de datos en la nube: Firebase Firestore.
- Interfaz coherente: paleta verde/blanco, CardViews redondeados.

## 4. Arquitectura
Patrón MVC simplificado: Activities (vista/controlador) + Firebase Firestore (persistencia).

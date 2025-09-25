# Contact Test (Android Kotlin)

Este proyecto implementa el “Ejercicio Práctico: Android Nativo (Kotlin)” solicitado. A continuación se detalla cómo se cumplieron los requerimientos, el stack técnico utilizado y cómo ejecutar la app.

## ✅ Requerimientos Completados

1) Pantalla de creación de contactos (Jetpack Compose)
- Barra superior con botón "Cancelar" y título centrado.
- Imagen cargada desde internet usando una API pública (https://picsum.photos).
- Campos: Nombre, Apellido, Teléfono.
- Botón "Guardar".
- Al presionar la imagen (o el botón de recarga sobre la imagen), se carga una nueva imagen aleatoria desde la API.

2) Pantalla de listado de contactos (Jetpack Compose)
- Barra superior con botón "Nuevo", título y botón "Borrar" (este último se muestra cuando hay elementos seleccionados).
- Barra de búsqueda que filtra por todos los campos del contacto (nombre, apellido y teléfono).
- Lista de contactos con sus imágenes y datos. Soporta:
  - Selección múltiple para borrar varios contactos a la vez.
  - Borrado rápido de un contacto mediante gesto de swipe-to-delete en cada ítem.

## 📐 Arquitectura y criterios técnicos


Puntos opcionales abordados
- Persistencia: En esta versión los datos viven en memoria (InMemoryContactRepository). Se puede cambiar fácilmente a Room si se desea (no implementado).
- Principios SOLID: Separación clara entre capas (UI, ViewModel, Repositorio/Modelo) y responsabilidades.
- Manejo básico de estados de UI: loading durante el guardado, control de habilitación de inputs/botones.
- Tests unitarios: Se agregaron pruebas unitarias para lógica de ViewModel y utilidades de dominio.

## 🧩 Principales componentes

- UI (Compose):
  - CreateContactScreen: formulario de creación con imagen aleatoria y formateo del teléfono.
  - ContactListScreen: listado con búsqueda, selección múltiple y swipe-to-delete.
- ViewModels:
  - CreateContactViewModel: estado del formulario, recarga de imagen y guardado.
  - ContactListViewModel: búsqueda, selección y borrado (individual y múltiple).
- Dominio/Datos:
  - Contact (modelo).
  - ContactRepository (contrato).
  - InMemoryContactRepository (impl. en memoria con Flow).

## 🧪 Tests incluidos
- ContactMatchesTest: búsqueda en todos los campos y casos borde.
- ContactListViewModelTest: selección, limpiar selección y borrado de seleccionados.
- PhoneFormatterTest: formateo progresivo en estilo NANP (EE. UU. y RD).

## 🛠️ Stack técnico
- Kotlin + Coroutines + Flows.
- Jetpack Compose + Material 3.
- Hilt para DI.
- Navigation Compose (Navigation 3 APIs).
- Coil 3 (coil-compose + coil-network-okhttp) para carga de imágenes.
- AndroidX y librerías modernas (ver gradle/libs.versions.toml).

## 📱 Requisitos de ejecución
- Android Studio actual (Electric Eel o superior recomendado) con Gradle y Kotlin según el catálogo de versiones del proyecto.
- minSdk 31, target/compileSdk 36.
- Permiso de internet declarado en AndroidManifest.xml.

## ▶️ Cómo ejecutar
1. Clonar el repositorio.
2. Abrir en Android Studio y esperar a que sincronicen las dependencias.
3. Ejecutar la app en un emulador o dispositivo físico con conexión a internet.

## 📌 Notas de uso
- El campo Teléfono se formatea automáticamente al estilo NANP; no bloquea la acción de “Guardar”.
- Las imágenes se cargan desde Picsum usando URLs con semillas aleatorias para variar la foto.
- El ícono de “Borrar” en la barra superior del listado aparece sólo cuando hay elementos seleccionados.

## 📂 Estructura relevante
- app/src/main/java/com/romeodev/contact_test/
  - create/ (pantalla y ViewModel de creación, formateador de teléfono)
  - list/ (pantalla y ViewModel de listado)
  - data/ (modelo y repositorio)
  - di/ (módulos Hilt)
  - navigation/ (navegación entre pantallas)

## 📄 Licencia
MIT. Ver LICENSE.md.

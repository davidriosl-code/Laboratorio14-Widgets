# Laboratorio 14 · Widgets Android

**Alumno:** David Nikolas Rios Luque · Grupo D · Programación en Móviles

Proyecto académico autónomo. No comparte código, repositorio, identificador ni credenciales con la aplicación AMPARA. El ejercicio final está inspirado en su temática de preparación ante emergencias; no es una integración con la aplicación original.

## Funcionalidades
- Widget guiado: texto y dos botones que abren MainActivity y WorkActivity.
- Widget de preparación: indicador de avance de mochila, accesos a lista y consejos, adaptación a tamaño disponible.
- Lista persistente de seis elementos, actualización explícita de los widgets instalados y reinicio.
- Pantallas Compose con diseño oscuro y acentos ámbar; funcionamiento sin conexión.
- Cuatro pruebas unitarias del cálculo de avance; flujo de CI para compilación y pruebas.

## Instalación en Windows
1. Extraer la carpeta, abrir PowerShell dentro de `Laboratorio14-Widgets`.
2. Tener Android Studio, SDK 35 y JDK 17 disponibles. Ejecutar `powershell -ExecutionPolicy Bypass -File .\INSTALAR_WRAPPER.ps1` para obtener el wrapper oficial de Gradle 8.9 (requiere Internet).
3. Abrir esta carpeta en Android Studio. Sincronizar Gradle y ejecutar `app` en un emulador con launcher compatible (API 35 recomendado).
4. Opcional: `powershell -ExecutionPolicy Bypass -File .\COMPILAR.ps1` compila APK y ejecuta pruebas.
5. Mantener presionado el escritorio de Android, seleccionar Widgets, buscar Lab 14 Widgets, agregar el guiado y el de preparación.
6. Probar los botones; marcar tres elementos en Mochila y regresar al escritorio para comprobar 3/6 y 50% en tamaño ampliado. Reiniciar la lista, verificar persistencia y redimensionar.

## Entrega
- `docs/COMMITS.md`: plan de commits reales, con verificación de cuenta.
- `docs/EVIDENCIAS.md`: pruebas y videos requeridos.
- `docs/DISENO.md`: análisis de buenas prácticas y referencias.
- `docs/INFORME.md` y `docs/Informe_Lab14.docx`: borradores de informe y reflexión; completar con resultados propios y enlaces reales.
- `PUBLICAR.ps1`: publicación exclusivamente en davidriosl-code/Laboratorio14-Widgets (privado por defecto, `-Publico` para público).

## Estado de verificación
Código preparado y revisión estática de recursos. Este entorno no dispone de Android SDK ni acceso de red para obtener Gradle: **compilación, pruebas en emulador, videos y commits aún deben realizarse**. El ZIP no trae el JAR binario de Gradle; el instalador lo genera y verifica la descarga de la distribución. No se incluye APK precompilado ni evidencia simulada.

# Evidencias y pruebas de aceptación

Completar con resultados reales: pendiente hasta ejecutar en Android.

| ID | Prueba | Resultado esperado | Resultado obtenido |
|---|---|---|---|
| P01 | Gradle assembleDebug + testDebugUnitTest | Build exitoso, 4 pruebas unitarias | Pendiente |
| P02 | Agregar widget guiado al escritorio | Aparece texto y dos botones | Pendiente |
| P03 | Tocar Inicio | Abre MainActivity | Pendiente |
| P04 | Tocar Trabajo | Abre WorkActivity | Pendiente |
| P05 | Agregar widget de preparación | Muestra el conteo real y barra | Pendiente |
| P06 | Marcar 3 elementos de mochila | 3/6 y barra al 50% | Pendiente |
| P07 | Cerrar y reabrir aplicación | Mantiene elementos marcados | Pendiente |
| P08 | Tocar Consejos y Abrir panel en tamaño grande | Abren sus respectivas pantallas | Pendiente |
| P09 | Redimensionar widget | Ajusta contenido según ancho y alto | Pendiente |
| P10 | Reiniciar lista | 0/6 y barra vacía | Pendiente |

## Grabaciones requeridas
Video 1, parte guiada (20–40 s): escritorio, agregar widget, tocar Inicio, regresar, tocar Trabajo. Mostrar que las pantallas son distintas.

Video 2, ejercicio final (30–60 s): agregar widget de preparación, abrir Mochila, marcar tres elementos, regresar al escritorio para ver 3/6, abrir Consejos, ampliar/redimensionar y mostrar el panel, reiniciar lista. Evitar cortes que oculten el cambio real.

Android Studio: ventana Running Devices, grabación de pantalla; alternativamente `adb shell screenrecord /sdcard/lab14.mp4` y `adb pull /sdcard/lab14.mp4` después de detener con Ctrl+C. Grabar cada video por separado.

Adjuntar capturas del emulador, código, historial `git log --oneline`, compilación y enlace a los videos (Drive con permiso de lectura o medio que indique el profesor). No entregar imágenes conceptuales como pruebas reales.

## Evidencia adicional del paso 7 (un botón)
La guía muestra primero un widget con «Página Principal» y luego pide añadir la segunda vista. Si el docente exige evidencia separada, conserva el archivo final y sustituye temporalmente `app/src/main/java/com/example/lab14widgets/SimpleWidgetContent.kt` por `docs/etapas/SimpleWidgetContent_un_boton.kt.txt`. Compila, instala y graba el widget con un botón. Restaura el archivo final de dos botones, recompila y graba la navegación a ambas vistas. Hazlo antes de entregar y registra los cambios reales si decides incorporarlos en tu historial. No borres el archivo final.

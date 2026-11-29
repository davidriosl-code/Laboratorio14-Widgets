# Laboratorio 14: Widgets — borrador de informe

Alumno: David Nikolas Rios Luque · Grupo D
Profesor: Benjamín Pareja

## Objetivo
Implementar widgets de pantalla de inicio con Kotlin, Jetpack Compose y Jetpack Glance, incluyendo navegación a diferentes actividades y un widget personalizado con datos persistentes.

## Desarrollo guiado
Se preparó la configuración de Gradle, el receptor SimpleWidget, los metadatos XML y SimpleWidgetContent. Se corrigió la ubicación del layout inicial a res/layout y la versión del compilador Compose a 1.5.13 para Kotlin 1.9.23. El segundo botón usa actionStartActivity para abrir WorkActivity.

## Ejercicio final
El widget de preparación sintetiza los elementos marcados de una mochila de emergencia. La lista se almacena localmente, y se sincronizan las instancias del widget con el conteo. El diseño usa contraste, accesos directos y adaptación al tamaño. La aplicación es una demostración independiente de una función de mi proyecto final, no el proyecto AMPARA original.

## Reflexión (personalizar después de probar)
Los widgets reducen los pasos necesarios para acceder a información y funciones frecuentes. En una aplicación de preparación ante emergencias, el progreso de la mochila se puede consultar sin navegar por varios menús. La persistencia permite retomar la lista y los accesos directos favorecen la rapidez de interacción.

## Preguntas de observación (borrador; ajustar a lo que realmente ocurrió)
1. ¿Qué parte resultó más desafiante? La sincronización del estado de la mochila con un widget independiente de la interfaz Compose es el reto técnico identificado. La solución propuesta guarda los datos de forma local, actualiza el estado de Glance y solicita la actualización de las instancias. Después de ejecutar, describir aquí el error o dificultad concreta que encontraste y cómo lo solucionaste.
2. ¿Cómo usaste IA? Utilicé ChatGPT para interpretar la guía, proponer la arquitectura, generar una base de código, identificar incompatibilidades en el XML y Gradle, y planificar pruebas. Debo revisar, ejecutar y validar el código, documentando los cambios que realice personalmente.

## Evidencias pendientes
- Repositorio: [pegar enlace real]
- Video guiado: [pegar enlace real]
- Video final: [pegar enlace real]
- Pruebas: [registrar resultados y capturas reales]
- Figma: [adjuntar captura y análisis propio]

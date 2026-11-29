# Git: avances verificables

El código se entrega completo para revisión. Registra los avances auténticos de integración y prueba sin alterar fechas ni afirmar haber hecho pruebas que no ejecutaste. Los grupos siguientes separan incorporación real de archivos; el proyecto no compilará necesariamente en todos los commits intermedios porque se entrega como snapshot final.

Desde la raíz, confirma cuenta y crea un repositorio local independiente:

```powershell
gh auth status
gh api user --jq '.login'
git init -b main
git config user.name "David Nikolas Rios Luque"
git config user.email "TU_CORREO_VERIFICADO_EN_GITHUB"
```

Sustituye el correo antes de ejecutar. Confirma `davidriosl-code`. Instala wrapper antes del primer commit. Cada bloque debe ejecutarse después de revisar los archivos del grupo; no copies todos los bloques de una vez.

```powershell
# 1. Configuración y dependencias
 git add .gitignore settings.gradle.kts build.gradle.kts gradle.properties app/build.gradle.kts gradle gradlew gradlew.bat INSTALAR_WRAPPER.ps1 COMPILAR.ps1
 git commit -m "build: configura Android y Jetpack Glance"
# 2. Recursos del widget guiado
 git add app/src/main/res/layout/simple_widget_layout.xml app/src/main/res/xml/simple_widget_info.xml
 git commit -m "feat: agrega metadatos y layout del widget guiado"
# 3. Implementación del widget guiado (revisar también la variante de un botón en docs/etapas)
 git add app/src/main/java/com/example/lab14widgets/SimpleWidget.kt app/src/main/java/com/example/lab14widgets/SimpleWidgetContent.kt
 git commit -m "feat: implementa widget guiado con dos accesos"
# 4. Actividades de la parte guiada
 git add app/src/main/java/com/example/lab14widgets/MainActivity.kt app/src/main/java/com/example/lab14widgets/WorkActivity.kt
 git commit -m "feat: incorpora pantallas de navegacion guiada"
# 5. Persistencia y pantalla personalizada
 git add app/src/main/java/com/example/lab14widgets/ChecklistStore.kt app/src/main/java/com/example/lab14widgets/PreparednessActivities.kt
 git commit -m "feat: guarda y muestra el progreso de la mochila"
# 6. Widget personalizado y registro
 git add app/src/main/java/com/example/lab14widgets/PreparednessWidget.kt app/src/main/java/com/example/lab14widgets/PreparednessWidgetReceiver.kt app/src/main/res/xml/preparedness_widget_info.xml app/src/main/res/drawable/ic_lab.xml app/src/main/AndroidManifest.xml
 git commit -m "feat: integra widget de preparacion adaptable"
# 7. Pruebas y CI
 git add app/src/test .github
 git commit -m "test: agrega pruebas unitarias y CI Android"
# 8. Documentación inicial
 git add README.md docs PUBLICAR.ps1
 git commit -m "docs: documenta instalacion diseno y evidencias pendientes"
```

A partir de aquí compila, prueba y realiza commits adicionales por cada corrección o evidencia/documentación real. Después de registrar resultados, usa:

```powershell
git status
git log --oneline
powershell -ExecutionPolicy Bypass -File .\PUBLICAR.ps1 -Publico
```

Quita `-Publico` si el profesor admite repositorio privado. El script comprueba la cuenta y rechaza un remoto que no sea el repositorio del laboratorio. Nunca hace force push ni usa AMPARA.

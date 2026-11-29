# Revisión de diseño de widgets

El ejercicio final representa una función del proyecto final (mochila de emergencia) mediante una aplicación académica independiente. Se inspira en los principios de Material y en la estética de AMPARA, sin copiar ni modificar su repositorio original.

| Principio | Aplicación al diseño |
|---|---|
| Información a primera vista | Conteo de elementos preparados y barra de progreso. |
| Acciones relevantes | Mochila, consejos y panel de preparación; las dos últimas aparecen según el espacio. |
| Adaptación al tamaño | SizeMode.Exact y LocalSize: se reduce la cantidad de acciones en espacios estrechos y se muestra información adicional en espacios altos. |
| Claridad visual | Superficie oscura #172F38, texto claro y acento ámbar #F2CA87. |
| Persistencia | Preferencias locales y actualización explícita de Glance por cada instancia. |
| Limitaciones | No hay desenfoque dinámico ni animación Liquid Glass: Glance renderiza RemoteViews. No se inventa información meteorológica o alertas en tiempo real. |

## Referencias oficiales para revisar antes de la entrega
- Android UI Kit / Figma: https://www.figma.com/community/file/1237551184114564748/android-ui-kit (revisión visual personal pendiente).
- Canonical widget layouts: https://developer.android.com/design/ui/mobile/guides/widgets/layouts
- Sizing: https://developer.android.com/design/ui/mobile/guides/widgets/sizing
- Widget quality: https://developer.android.com/docs/quality-guidelines/widget-quality
- Create an app widget: https://developer.android.com/develop/ui/compose/glance/create-app-widget
- User interaction: https://developer.android.com/develop/ui/compose/glance/user-interaction
- State and updates: https://developer.android.com/develop/ui/compose/glance/glance-app-widget

Agregar al informe una captura real del recurso de Figma revisado por el alumno y explicar las decisiones observadas. No se afirma haber inspeccionado el archivo interactivo de Figma desde este entorno.

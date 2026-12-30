NEXUS PANEL ANDROID
Proyecto Android Studio independiente con imagen integrada.

Correcciones:
- Añadido el plugin de Kotlin en el proyecto y en el módulo app.
- Configurado Kotlin para usar Java 17, compatible con el flujo de compilación.
- Se mantienen los controles visuales locales: no interactúan con otros juegos o aplicaciones.

Compilar:
1. Abrir la carpeta del proyecto en Android Studio.
2. Esperar a que termine Gradle Sync.
3. Ejecutar Build > Build Bundle(s) / APK(s) > Build APK(s).

También se puede compilar en GitHub Actions al subir el proyecto a una rama main o master.

# AltOque - Captura de Pantalla con Botón Flotante

AltOque es una aplicación Android que proporciona un botón flotante similar al AssistiveTouch de iPhone para tomar capturas de pantalla de forma rápida y sencilla.

## Características

- ✨ Botón flotante personalizable que se puede mover por la pantalla
- 📸 Captura de pantalla con un solo toque
- 💾 Guarda las capturas en formato PNG
- 📁 Organiza las capturas en una carpeta dedicada (Pictures/AltOque)
- 🔔 Notificaciones de confirmación cuando se guarda una captura
- 🎨 Interfaz moderna y fácil de usar

## Requisitos

- Android 5.0 (API 21) o superior
- Permisos de almacenamiento
- Permiso de superposición de ventanas (System Alert Window)

## Instalación

1. Clona este repositorio
2. Abre el proyecto en Android Studio
3. Compila e instala la aplicación en tu dispositivo

## Uso

1. **Otorgar Permisos**: Al abrir la aplicación por primera vez, otorga los permisos necesarios:
   - Permiso de almacenamiento para guardar las capturas
   - Permiso de superposición para mostrar el botón flotante

2. **Iniciar Servicio**: Toca el botón "Iniciar Servicio" para activar el botón flotante

3. **Tomar Capturas**: 
   - El botón flotante aparecerá en la pantalla
   - Puedes arrastrarlo a cualquier posición
   - Toca el botón para tomar una captura de pantalla
   - La primera vez te pedirá permiso para capturar la pantalla

4. **Ver Capturas**: Las capturas se guardan en:
   ```
   /storage/emulated/0/Pictures/AltOque/
   ```

## Permisos Utilizados

- `SYSTEM_ALERT_WINDOW`: Para mostrar el botón flotante sobre otras aplicaciones
- `WRITE_EXTERNAL_STORAGE`: Para guardar las capturas (Android ≤ 10)
- `READ_MEDIA_IMAGES`: Para acceder a las imágenes (Android ≥ 13)
- `FOREGROUND_SERVICE`: Para mantener el servicio activo
- `FOREGROUND_SERVICE_MEDIA_PROJECTION`: Para la captura de pantalla

## Estructura del Proyecto

```
altoque/
├── app/
│   ├── src/main/
│   │   ├── java/com/altoque/app/
│   │   │   ├── MainActivity.kt              # Actividad principal
│   │   │   ├── FloatingButtonService.kt     # Servicio del botón flotante
│   │   │   └── MediaProjectionActivity.kt   # Manejo de permisos de captura
│   │   ├── res/
│   │   │   ├── layout/                      # Layouts de la UI
│   │   │   ├── drawable/                    # Recursos gráficos
│   │   │   ├── values/                      # Strings, colores, temas
│   │   │   └── mipmap/                      # Íconos de la aplicación
│   │   └── AndroidManifest.xml
│   └── build.gradle
├── build.gradle
├── settings.gradle
└── README.md
```

## Funcionalidades Técnicas

### Botón Flotante
- Implementado como un servicio en primer plano
- Utiliza `WindowManager` para la superposición
- Soporte para arrastrar y soltar
- Detección de toques vs. arrastres

### Captura de Pantalla
- Utiliza `MediaProjection` API
- Guarda en formato PNG con marca de tiempo
- Actualiza la galería automáticamente
- Manejo de errores robusto

### Compatibilidad
- Soporte para Android 5.0 - 14+
- Manejo de permisos dinámicos
- Adaptación a cambios en APIs de almacenamiento

## Compilación

```bash
# Clonar el repositorio
git clone <repository-url>
cd altoque

# Compilar con Gradle
./gradlew assembleDebug

# Instalar en dispositivo conectado
./gradlew installDebug
```

## Contribuciones

Las contribuciones son bienvenidas. Por favor:

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## Licencia

Este proyecto está bajo la Licencia MIT. Ver el archivo `LICENSE` para más detalles.

## Notas Importantes

- La aplicación requiere permisos especiales que deben ser otorgados manualmente
- En algunos dispositivos, puede ser necesario deshabilitar la optimización de batería
- Las capturas se guardan automáticamente sin confirmación para una experiencia fluida

## Solución de Problemas

### El botón flotante no aparece
- Verifica que el permiso de superposición esté otorgado
- Reinicia el servicio desde la aplicación

### No se pueden guardar las capturas
- Verifica los permisos de almacenamiento
- Asegúrate de que hay espacio disponible en el dispositivo

### La calidad de las capturas es baja
- Esto puede depender del dispositivo y la resolución de pantalla
- La aplicación captura a la resolución nativa del dispositivo
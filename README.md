# Taller_PM_Ejercicios

Taller práctico de Plataformas Móviles sobre interfaces en Android Studio con Kotlin y XML, ubicación y almacenamiento local con SQLite.

## Ejecutar el proyecto

1. Abre la carpeta `Taller1` en Android Studio.
2. Sincroniza Gradle con JDK 25 y Android SDK 37. El proyecto incluye el Gradle Wrapper.
3. Ejecuta el módulo `app` en un emulador o dispositivo con Android 7.0 (API 24) o superior.
4. Abre cada ejercicio desde el menú principal.

| Ejercicio | Pantalla | Layout |
| --- | --- | --- |
| 1 | Tarjeta de perfil | `LinearLayout` |
| 2 | Tarjeta de noticia | `RelativeLayout` |
| 3 | Inicio de sesión | `ConstraintLayout` |
| 4 | Notificación y banner | `FrameLayout` |
| 5 | Calculadora | `GridLayout` |
| 6 | Registro e historial de medidores | Formulario con `ScrollView` y lista con `ListView` |

## Registro de medidores con GPS y SQLite

1. En el menú principal, abre **GPS** e ingresa el código, el número del medidor y el barrio.
2. Pulsa **Obtener ubicación** y concede el permiso de ubicación. En un emulador, puedes establecer una posición desde sus controles de ubicación. El proveedor usado por la app requiere Google Play Services.
3. Cuando aparezcan la latitud y la longitud, pulsa **Guardar**. La app registra la fecha y hora del guardado, junto con el formulario, en la base local `medidores.db`.
4. Abre **Ver historial** para consultar el código y la fecha de cada registro, del más reciente al más antiguo.

| Registro de medidor | Historial de medidores |
| :---: | :---: |
| <img src="entregables/evidencias/registro-medidor.jpg" alt="Formulario de registro con las coordenadas del medidor" width="280"> | <img src="entregables/evidencias/historial-medidores.jpg" alt="Historial con el código y la fecha de cada medidor" width="280"> |

## Capturas en el emulador

La aplicación se ejecutó en emuladores de Android Studio con API 37.

| Menú principal | Tarjeta de perfil |
| :---: | :---: |
| <img src="entregables/evidencias/emulador-menu.png" alt="Menú principal con los botones del taller" width="280"> | <img src="entregables/evidencias/emulador-perfil.png" alt="Tarjeta de perfil con los botones Seguir, Compartir y Mensaje" width="280"> |

| Notificación y banner | Calculadora |
| :---: | :---: |
| <img src="entregables/evidencias/emulador-notificacion.png" alt="Ícono con insignia de notificación y banner" width="280"> | <img src="entregables/evidencias/emulador-calculadora.png" alt="Calculadora con teclado de cuatro columnas" width="280"> |

### Inicio de sesión en horizontal

![Pantalla de inicio de sesión con la casilla Recuérdame en el emulador en horizontal](entregables/evidencias/emulador-login-horizontal.png)

## Entregables

- [Informe del taller en PDF](entregables/Informe_Taller_PM.pdf) con las respuestas de verificación, las conclusiones, las recomendaciones y las imágenes de los cinco ejercicios.
- [Informe de registro de medidores en Word](entregables/Informe_Registro_Medidores.docx) con el flujo de ubicación, el esquema SQLite y las capturas del formulario y del historial.
- [Capturas y fragmentos XML del taller](entregables/evidencias)

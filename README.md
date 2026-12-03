# 🎮 Firebase 3 en Raya (Tic Tac Toe Online)

Aplicación Android del clásico **3 en raya (Tic Tac Toe)** para jugar **online entre dos dispositivos en tiempo real**, usando **Firebase Realtime Database** para sincronizar las partidas.

Un jugador crea la partida, comparte el código con su rival y ambos juegan por turnos desde su propio teléfono. Cada movimiento se ve en el dispositivo del otro jugador al instante.

---

## ✨ Características

- 🌐 **Multijugador online** en tiempo real con Firebase Realtime Database.
- 🔑 **Crear o unirse a una partida** mediante un código único.
- 📋 **Copiar el código** de la partida con un toque para compartirlo fácilmente.
- 🔄 **Control de turnos**: solo puedes jugar cuando es tu turno.
- ⏳ Indicador de estado: *Esperando por el jugador 2*, *Tu turno* o *Turno rival*.
- 🏆 **Detección automática del ganador** (filas, columnas y diagonales).
- 🎨 Interfaz moderna hecha con **Jetpack Compose** y animaciones.

---

## 🕹️ Cómo jugar

### 1. Crear una partida (Jugador 1)
1. Abre la app.
2. Deja el interruptor (switch) **activado**.
3. Pulsa **"Create Game"**.
4. En la parte superior de la pantalla aparecerá el **código de la partida**. Tócalo para copiarlo (verás el mensaje *"Copiado!"*).
5. Envía ese código a tu rival (WhatsApp, Telegram, etc.).
6. Verás el mensaje **"Esperando por el jugador 2"** hasta que tu rival se una.

### 2. Unirse a una partida (Jugador 2)
1. Abre la app en otro dispositivo.
2. **Desactiva** el interruptor (switch) para cambiar al modo "unirse".
3. Pega el código de la partida en el campo de texto.
4. Pulsa **"Join to game"**.

### 3. ¡A jugar!
- El **Jugador 1** juega con **X** y el **Jugador 2** con **O**.
- El Jugador 1 empieza la partida.
- Toca una casilla vacía del tablero para colocar tu ficha cuando aparezca **"Tu turno"**.
- Gana el primero que consiga **3 fichas en línea**: horizontal, vertical o diagonal.
- Al terminar aparece la pantalla de **"¡FELICIDADES!"** con el ganador y el botón **"Volver al inicio"**.

---

## 🛠️ Tecnologías utilizadas

| Tecnología | Uso |
|---|---|
| **Kotlin** | Lenguaje principal |
| **Jetpack Compose** (Material) | Interfaz de usuario |
| **Navigation Compose** | Navegación entre pantallas |
| **Hilt (Dagger)** | Inyección de dependencias |
| **Firebase Realtime Database** | Sincronización de partidas en tiempo real |
| **Kotlin Coroutines & Flow** | Programación reactiva y asíncrona |
| **MVVM** | Arquitectura (ViewModel + StateFlow) |

---

## 📁 Estructura del proyecto

```
app/src/main/java/com/example/tictactoe/
├── MainActivity.kt              # Punto de entrada de la app
├── TicTacToeApp.kt              # Clase Application (Hilt)
├── data/network/
│   ├── FirebaseService.kt       # Crear, escuchar y actualizar partidas en Firebase
│   └── model/GameData.kt        # Modelos de datos que se guardan en Firebase
├── di/
│   └── DataModule.kt            # Módulo de Hilt (provee la referencia de Firebase)
└── ui/
    ├── core/Navigator.kt        # Rutas y navegación (Home / Game)
    ├── home/                    # Pantalla de inicio: crear o unirse a partida
    ├── game/                    # Pantalla del tablero y lógica del juego
    ├── model/GameModel.kt       # Modelos de UI (jugadores, tablero, turnos)
    └── theme/                   # Colores, tipografía y tema
```

---

## 🚀 Cómo ejecutar el proyecto

### Requisitos
- [Android Studio](https://developer.android.com/studio) (versión reciente)
- JDK 11 o superior
- Dispositivo o emulador con **Android 7.0 (API 24)** o superior
- Una cuenta de [Firebase](https://firebase.google.com/)

### Pasos
1. **Clona el repositorio**
   ```bash
   git clone https://github.com/<tu-usuario>/TicTacToe.git
   ```
2. **Configura Firebase**
   - Crea un proyecto en la [consola de Firebase](https://console.firebase.google.com/).
   - Añade una app Android con el paquete `com.example.tictactoe`.
   - Descarga el archivo `google-services.json` y colócalo en la carpeta `app/`.
   - Activa **Realtime Database** en tu proyecto de Firebase.
3. **Abre el proyecto** en Android Studio y deja que Gradle sincronice las dependencias.
4. **Ejecuta la app** en dos dispositivos o emuladores para probar el modo multijugador.

> 💡 **Tip:** puedes probar el juego con dos emuladores abiertos al mismo tiempo, o con un emulador y tu teléfono físico.

---

## 🔮 Mejoras futuras

- [ ] Detectar **empates** cuando el tablero se llena sin ganador.
- [ ] Opción de **revancha** sin salir de la partida.
- [ ] Marcador de partidas ganadas.
- [ ] Modo de juego contra la máquina (IA).
- [ ] Eliminar partidas terminadas de la base de datos.

---

## 👤 Autor

Desarrollado por **Cheke** 🚀

Si te gustó el proyecto, ¡no olvides dejar una ⭐ en el repositorio!

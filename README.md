# Sistema de Gestión de Colas Bancarias

Aplicación de escritorio en **Java (Swing)** con arquitectura **cliente-servidor mediante Sockets TCP**, diseñada para gestionar turnos de atención en un banco con múltiples ventanillas y una pantalla de visualización en tiempo real.

## Funcionalidades principales
- **Servidor central multihilo (`FrmServidor`):** Gestiona la cola de atención, las conexiones simultáneas y la persistencia en archivo de texto (`clientes_cuenta.txt`).
- **Módulo de usuario (`FrmPrincipal_Usuario` / `FrmInsertar`):** Registro de clientes nuevos o búsqueda por DNI de clientes existentes, asignando tickets según prioridad (`VIP` → `MEDIO` → `COMÚN`).
- **Módulo de ventanilla (`FrmEmpleado` / `FrmCola` / `FrmMovimientos`):** Inicio de sesión de empleados, visualización de la cola ordenada, llamado de tickets, apertura de cuentas, depósitos, retiros y reportes.
- **Pantalla de visualización (`Televisor`):** Muestra en tiempo real la ventanilla y el ticket llamado, junto con un reproductor de video integrado (`vlcj`).

## Tecnologías utilizadas
- **Java** (Swing, Sockets TCP, multihilo)
- **FlatLaf** (estilizado de interfaz)
- **vlcj** (reproducción de video en la pantalla de turnos)
- **Persistencia:** Archivo plano (`clientes_cuenta.txt`)

## Requisitos previos
- JDK compatible con el proyecto (NetBeans)
- **VLC Media Player** instalado en `C:\Program Files\VideoLAN\VLC` (para el módulo `Televisor`)
- Colocar un video de prueba en `src/videos/videobbva.mp4`

## Cómo ejecutar el proyecto
1. Clona o descarga este repositorio y ábrelo en **Apache NetBeans**.
2. Ejecuta los archivos en este orden (clic derecho → *Run File* / `Shift + F6`):
   1. `Servidor_Front_End/FrmServidor.java`
   2. `TicketVentanilla/Televisor.java`
   3. `Usuario_Front_End/FrmPrincipal_Usuario.java`
   4. `Ventanilla_Front_End/FrmEmpleado.java`

### Credenciales de prueba (Ventanilla)
- **Usuario:** `admin` | **Contraseña:** `1234`

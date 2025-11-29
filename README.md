# Sistema de Reportes Universitario - Cliente

Cliente de escritorio para el Sistema de Reportes Universitario desarrollado con Spring Boot y Swing.

## 🚀 Características

- **Interfaz Web Moderna**: Interfaz web profesional y responsive en `http://localhost:8081/web`
- **Interfaz de Escritorio**: Aplicación Swing para gestión de reportes
- **Consumo de APIs**: Utiliza Feign Client para consumir las APIs del servidor
- **Gestión de Reportes**: Crear y listar reportes desde la interfaz gráfica
- **Gestión de Usuarios**: Visualización de usuarios disponibles
- **Diseño Profesional**: CSS moderno con iconos Font Awesome y diseño universitario

## 🛠️ Tecnologías

- **Framework**: Spring Boot 3.5.7
- **Cliente HTTP**: Spring Cloud OpenFeign
- **Interfaz Gráfica**: Java Swing
- **Java**: 17

## 📋 Requisitos Previos

1. **Java 17** o superior
2. **Maven 3.6+**
3. **Servidor API**: El proyecto `sistema-reportes-universitario` debe estar ejecutándose en `http://localhost:8080`

## ⚙️ Configuración

### 1. Configuración de la Aplicación

El archivo `src/main/resources/application.properties` ya está configurado:

```properties
spring.application.name=Sistema Reportes Client
server.port=8081

# URL del servidor API
api.reportes.url=http://localhost:8080
```

Si el servidor API está en otro puerto o URL, modifica `api.reportes.url`.

### 2. Ejecución

```bash
# Compilar el proyecto
mvn clean compile

# Ejecutar la aplicación
mvn spring-boot:run
```

**Interfaz Web**: `http://localhost:8081/web` - Interfaz moderna y profesional para gestión de reportes

**Nota**: La aplicación también abrirá automáticamente una ventana de escritorio Swing con la interfaz gráfica.

## 🖥️ Uso de la Interfaz

### Crear Reporte

1. Selecciona un usuario del menú desplegable
2. Ingresa la descripción del problema
3. Selecciona la prioridad (Baja, Media, Alta)
4. Selecciona el estado inicial (Abierto, En Proceso, Resuelto)
5. Selecciona la ubicación (Campus Central, Campus Norte)
6. Haz clic en "Crear Reporte"

### Listar Reportes

1. Haz clic en "Actualizar Lista" para ver todos los reportes
2. Los reportes se mostrarán en una tabla con:
   - ID del reporte
   - Nombre del usuario
   - Descripción (truncada si es muy larga)
   - Estado
   - Prioridad

## 🔧 Arquitectura

### Estructura del Proyecto

```
reportes-client/
├── src/main/java/com/universidad/reportes_client/
│   ├── dto/                    # DTOs para transferencia de datos
│   │   ├── ReporteDto.java
│   │   ├── UsuarioDto.java
│   │   ├── CrearReporteRequest.java
│   │   └── ActualizarEstadoRequest.java
│   ├── feign/                  # Feign Clients para consumo de APIs
│   │   ├── ReportesClient.java
│   │   └── UsuariosClient.java
│   ├── ui/                     # Interfaz gráfica
│   │   └── MainFrame.java
│   └── SistemaReportesClientApplication.java
└── src/main/resources/
    └── application.properties
```

### Feign Clients

El proyecto utiliza Feign Client para consumir las APIs del servidor:

- **ReportesClient**: Endpoints relacionados con reportes
- **UsuariosClient**: Endpoints relacionados con usuarios

## 🐛 Solución de Problemas

### Error: No se puede conectar al servidor

- Verifica que el servidor API esté ejecutándose en `http://localhost:8080`
- Revisa la configuración de `api.reportes.url` en `application.properties`
- Asegúrate de que CORS esté configurado en el servidor

### Error: La ventana no se abre

- Verifica que tengas Java 17 instalado: `java -version`
- Asegúrate de que el sistema tenga soporte para GUI (no esté en modo headless)
- Revisa los logs de la aplicación para ver errores específicos

### Error de compilación

- Verifica que tengas Java 17 instalado: `java -version`
- Ejecuta `mvn clean compile` para limpiar y recompilar
- Asegúrate de que todas las dependencias estén descargadas: `mvn dependency:resolve`

## 📝 Notas

- El cliente se ejecuta en el puerto **8081** mientras que el servidor en **8080**
- CORS está configurado en el servidor para permitir comunicación desde el cliente
- La interfaz se actualiza automáticamente después de crear un reporte

## 👥 Autores

1. Angie Carolina Pareja Villa
2. Felipe Osorio Restrepo
3. Juan Manuel Arias Guarin


# Usuario CRUD Spring Boot

Este proyecto es una API REST de ejemplo en Spring Boot para la gestión de usuarios, con autenticación JWT y soporte para MySQL y H2 (en tests).

## Requisitos
- Java 17
- MySQL (opcional, solo si quieres persistencia real)
- Gradle (incluido wrapper)

## Instalación y ejecución

1. **Clona el repositorio**
   ```
   git clone <url-del-repo>
   cd demo-spring-boot/demo
   ```

2. **Configura la base de datos**
   - Edita `src/main/resources/application.properties` con tus credenciales de MySQL.
   - Por defecto, los tests usan H2 en memoria, no necesitas configurar nada para probar.

3. **Compila y ejecuta**
   ```
   ./gradlew build
   ./gradlew bootRun
   ```

4. **Probar la API**
   - Accede a `http://localhost:8080/api/usuarios` para el CRUD de usuarios (requiere JWT).
   - Autenticación: `POST /api/auth/login` con JSON `{ "username": "usuario", "password": "clave" }` para obtener un token JWT.
   - Usa el token en el header `Authorization: Bearer <token>` para acceder a los endpoints protegidos.

## Ejemplo de flujo completo JWT

1. **Registrar un usuario**
   ```sh
   curl --location 'http://localhost:8080/api/usuarios' \
   --header 'Content-Type: application/json' \
   --data '{
       "username": "usuario3",
       "password": "clave",
       "email": "usuario3@email.com"
   }'
   ```

2. **Obtener un token JWT**
   ```sh
   curl --location 'http://localhost:8080/api/auth/login' \
   --header 'Content-Type: application/json' \
   --data '{
       "username": "usuario3",
       "password": "clave"
   }'
   ```
   El resultado será algo como:
   ```json
   { "token": "eyJhbGciOiJIUzI1NiJ9..." }
   ```

3. **Usar el token en endpoints protegidos**
   ```sh
   curl --location 'http://localhost:8080/api/usuarios' \
   --header 'Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...'
   ```

## Endpoints principales
- `POST /api/auth/login` — Login y obtención de JWT
- `GET /api/usuarios` — Listar usuarios
- `POST /api/usuarios` — Crear usuario
- `PUT /api/usuarios/{id}` — Actualizar usuario
- `DELETE /api/usuarios/{id}` — Eliminar usuario

## Compartir la aplicación como JAR

1. **Construye el JAR ejecutable:**
   ```sh
   ./gradlew bootJar
   ```
   El archivo JAR se generará en `build/libs/`.

2. **Envía el archivo JAR** a la otra persona (por ejemplo, `usuario_crud-0.0.1-SNAPSHOT.jar`).

3. **Cómo ejecutar el JAR:**
   ```sh
   java -jar usuario_crud-0.0.1-SNAPSHOT.jar
   ```
   - Se requiere Java 17 o superior.
   - Por defecto, usará la configuración de `application.properties` incluida en el JAR.
   - Si se desea usar MySQL, se debe editar el archivo de configuración y tener el servidor MySQL disponible.
   - Para usar H2 (en memoria), no se necesita configuración adicional.

4. **Incluye el README y un ejemplo de `application.properties`** para facilitar el uso a otros usuarios.

## Notas
- Los tests (`./gradlew test`) usan H2 y no requieren MySQL.
- Si tienes problemas de conexión, revisa la configuración de `application.properties`.
- Si cambias el nombre de usuario o lo eliminas, el token JWT anterior dejará de funcionar. Debes volver a iniciar sesión con el nuevo nombre de usuario para obtener un nuevo token válido.

## Licencia
MIT

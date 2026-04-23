# Configuración de Correo (Gmail)

## Problema Solucionado
El error `jakarta.mail.AuthenticationFailedException: 534-5.7.9 Application-specific password required` se debía a que las credenciales de Gmail estaban hardcodeadas en el archivo de configuración con una contraseña personal, lo cual no es permitido por Google.

## Solución Implementada
Las credenciales ahora se leen desde **variables de entorno**, lo que mejora la seguridad y evita exponer datos sensibles en el código.

## Cómo Configurar

### Opción 1: Variables de Entorno (Recomendado para desarrollo y producción)

1. **Desde CMD/PowerShell (Windows):**
   ```powershell
   setx MAIL_HOST smtp.gmail.com
   setx MAIL_PORT 587
   setx MAIL_USERNAME tu_email@gmail.com
   setx MAIL_PASSWORD tu_contraseña_de_aplicación
   ```

2. **Desde Linux/macOS:**
   ```bash
   export MAIL_HOST=smtp.gmail.com
   export MAIL_PORT=587
   export MAIL_USERNAME=tu_email@gmail.com
   export MAIL_PASSWORD=tu_contraseña_de_aplicación
   ```

3. **En Docker (docker-compose.yml):**
   ```yaml
   environment:
     - MAIL_HOST=smtp.gmail.com
     - MAIL_PORT=587
     - MAIL_USERNAME=tu_email@gmail.com
     - MAIL_PASSWORD=tu_contraseña_de_aplicación
   ```

### Opción 2: Archivo .env (Desarrollo local)

Crea un archivo `.env` en la raíz del proyecto:
```properties
MAIL_HOST=smtp.gmail.com
MAIL_PORT=587
MAIL_USERNAME=tu_email@gmail.com
MAIL_PASSWORD=tu_contraseña_de_aplicación
```

Luego usa un plugin de Maven o Spring Boot para leerlo (por ejemplo, spring-dotenv).

## Cómo Obtener una Contraseña de Aplicación en Gmail

1. Ve a https://myaccount.google.com/apppasswords
2. Selecciona "Mail" y "Windows Computer" (o tu dispositivo/OS)
3. Google te generará una contraseña de 16 caracteres
4. Usa esa contraseña en `MAIL_PASSWORD` (sin espacios)

**Nunca uses tu contraseña personal de Gmail en las aplicaciones.**

## Comportamiento sin Configurar

Si las variables de entorno `MAIL_USERNAME` y `MAIL_PASSWORD` están vacías:
- ✅ El PDF del reporte se genera correctamente
- ⚠️ El correo NO se envía (se loguea un warning)
- ✅ La aplicación NO fallará

## Verificación

Después de configurar las variables de entorno:

```bash
# Verifica en PowerShell
echo $env:MAIL_USERNAME

# Verifica en Linux/macOS
echo $MAIL_USERNAME
```

Luego ejecuta la aplicación y verifica los logs para confirmar que el correo se envió exitosamente.

## Seguridad

✅ Las credenciales NO están hardcodeadas en `application.yaml`
✅ Se usan variables de entorno (mejor práctica)
✅ El envío de correo NO bloquea la generación del reporte
✅ Los errores de correo se registran pero no causan fallos de la aplicación

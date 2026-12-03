# Cine Luciérnaga
Proyecto de referencia para el Caso Práctico 2.

## Requisitos
Java 17+, Maven 3.9+, MySQL 8+, acceso a Internet para dependencias y Bootstrap.

## Ejecutar
1. Importar `cine.sql` en MySQL Workbench (esquema nuevo).
2. Configurar DB_USER y DB_PASSWORD como variables de entorno o ajustar valores locales sin publicar secretos.
3. Abrir la carpeta con pom.xml en NetBeans como proyecto Maven o ejecutar `mvn spring-boot:run`.
4. Abrir http://localhost:95.

Cuentas del anexo: admin@cine.example y usuario@cine.example; contraseña Cine2026! para ambas.

## Repositorio
Crear un repositorio público EJERCICIOPRACTICO2_SHANNEN (ajustar el nombre si corresponde), subir todos los archivos en main y entregar su enlace.

## Verificación manual pendiente
Probar login por rol, usuario desactivado, registro, CRUD, filtros, reserva concurrente con último cupo, cancelación y acceso a reserva ajena. Probar importación y arranque antes de entregar. El tráiler es de ejemplo y puede reemplazarse por uno autorizado.

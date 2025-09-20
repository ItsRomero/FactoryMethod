**Factory Method para Conexiones MariaDB**

Este proyecto demuestra el uso del patrón de diseño Factory Method para manejar conexiones a distintas bases de datos MariaDB (Producción, Desarrollo y Pruebas).
La estructura permite centralizar la configuración, facilitar la adición de nuevos tipos de conexiones y ofrecer un menú interactivo para que el usuario elija el entorno de conexión.

**Características**

Factory Method: Cada tipo de conexión tiene su propia clase y fábrica.
Configuración centralizada: La clase ConfigConexion contiene los datos de host, puerto y nombre de base de datos.
Extensible: Para agregar una nueva conexión, solo necesitas:
Crear una clase que implemente ConexionBD.
Crear una fábrica que extienda FabricaConexion.
Agregar la opción en ProveedorFabrica y en el menú.
Menú interactivo: Permite elegir el entorno y repetir la selección sin reiniciar el programa.

**Estructura de Archivos**
├─ ConfigConexion.java        # Datos de configuración centralizada
├─ ConexionBD.java            # Interfaz principal
├─ ConexionProduccion.java    # Conexión a Producción
├─ ConexionDesarrollo.java    # Conexión a Desarrollo
├─ ConexionPruebas.java       # Conexión a Pruebas
├─ FabricaConexion.java       # Clase abstracta para las fábricas
├─ FabricaProduccion.java     # Fábrica para Producción
├─ FabricaDesarrollo.java     # Fábrica para Desarrollo
├─ FabricaPruebas.java        # Fábrica para Pruebas
├─ ProveedorFabrica.java      # Devuelve la fábrica según la opción
└─ MenuPrincipal.java         # Menú principal interactivo

**Requisitos**

Java JDK 8 o superior
Consola/terminal para compilar y ejecutar
Instrucciones de Uso
Compilar todos los archivos dentro de la carpeta del proyecto:
javac *.java
Ejecutar el programa:
java MenuPrincipal

**Seleccionar una de las opciones del menú:**
1 → Producción
2 → Desarrollo
3 → Pruebas
4 → Salir

Después de conectarse, el programa preguntará si deseas elegir otra conexión.

**Ejemplo de Ejecución**
===== MENU DE CONEXIONES =====
1. Produccion
2. Desarrollo
3. Pruebas
4. Salir
Seleccione una opcion: 2
Conectado a MariaDB de DESARROLLO en dev.db.servidor:3306/dev_db
Desea elegir otra conexion? (s/n): s
Agrega la configuración en ConfigConexion.

Añade la nueva opción en ProveedorFabrica y en el menú.

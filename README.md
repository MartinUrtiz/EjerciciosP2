# Ejercicios P2

Proyecto organizado por guia y por ejercicio:

- `swing/ejercicio1`: formulario basico con saludo.
- `swing/ejercicio2`: mini editor con menu Archivo.
- `swing/ejercicio3`: panel de preferencias con `JDialog`.
- `swing/ejercicio4`: pantalla de login con `JPasswordField`.
- `swing/ejercicio6`: ejemplo estilo NetBeans GUI Designer con `GroupLayout`.
- `jdbc/ejercicio5_basico`: conexion JDBC y operaciones insert/update/delete.
- `jdbc/ejercicio5_mvc`: version MVC con modelo, DAO e interfaz.
- `jdbc/ejercicio6`: vista con `JTable`, seleccion por mouse, update y delete.
- `jdbc/ejercicio7`: CRUD avanzado con `JComboBox`, `JFileChooser` y foto.

## Base de datos

1. Ejecuta `jdbc/sql/empresa_db_basico.sql` para los ejercicios 5 y 6.
2. Ejecuta `jdbc/sql/empresa_db_avanzado.sql` para el ejercicio 7.
3. Cambia `PASSWORD = "root123"` por tu clave real de MySQL en las clases `ConexionDB`.

## Compilar

Desde esta carpeta:

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName })
```

Para ejecutar Swing, por ejemplo:

```powershell
java -cp out swing.ejercicio1.FormularioBasico
```

Para ejecutar JDBC con el conector:

```powershell
java -cp "out;lib/mysql-connector-j-9.7.0.jar" jdbc.ejercicio5_mvc.Main
```

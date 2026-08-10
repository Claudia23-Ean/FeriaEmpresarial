# Feria Empresarial

Aplicación de consola en Java que simula la gestión de una feria empresarial:
registro de empresas, asignación de stands, registro de visitantes, comentarios
y calificaciones, y generación de reportes.

Proyecto desarrollado de forma individual para la actividad "Programación
Orientada por Objetos básica en Java" — Universidad EAN.

## Estructura del proyecto

```
FeriaEmpresarial/
├── src/
│   └── com/feriaempresarial/
│       ├── modelo/
│       │   ├── Empresa.java
│       │   ├── Stand.java
│       │   ├── TamanoStand.java
│       │   ├── Visitante.java
│       │   └── Comentario.java
│       ├── servicio/
│       │   └── GestorFeria.java
│       └── app/
│           └── Main.java
├── diagrama/
│   └── diagrama_clases_feria_empresarial.png
└── README.md
```

## Modelo de clases

- **Empresa**: nombre, sector, correo electrónico y el stand que tiene asignado.
- **Stand**: número único, ubicación, tamaño (PEQUENO/MEDIANO/GRANDE), la empresa
  que lo ocupa (si aplica) y el listado de comentarios recibidos.
- **Visitante**: nombre, identificación, correo y los stands que ha visitado.
- **Comentario**: visitante que lo escribió, fecha, calificación (1 a 5) y texto.
- **GestorFeria**: clase gestora equivalente a "FeriaEmpresarial" en el diagrama,
  centraliza el registro/edición/eliminación de empresas y visitantes, la
  asignación de stands, el registro de comentarios y los tres reportes.

El diagrama de clases completo (con las relaciones de herencia, asociación,
agregación y composición) está en `diagrama/diagrama_clases_feria_empresarial.png`.

## Cómo ejecutar el proyecto

### Opción 1: desde un IDE (Eclipse, IntelliJ o NetBeans)

1. Importar el proyecto como "Java Project" existente (carpeta `FeriaEmpresarial`).
2. Ejecutar la clase `com.feriaempresarial.app.Main`.

### Opción 2: desde la línea de comandos

Requiere JDK 17 o superior instalado.

```bash
cd FeriaEmpresarial
javac -d bin $(find src -name "*.java")
java -cp bin com.feriaempresarial.app.Main
```

Al iniciar, el programa carga automáticamente algunos datos de ejemplo
(2 empresas, 2 stands, 1 visitante y 1 comentario) para que los reportes
puedan probarse de inmediato sin necesidad de registrar todo manualmente.

## Funcionalidades disponibles en el menú

1. Registrar / editar / eliminar empresas
2. Crear stands y asignarlos a una empresa
3. Listar stands disponibles y ocupados
4. Registrar / editar / eliminar visitantes
5. Dejar un comentario y calificación (1 a 5 estrellas) sobre un stand visitado
6. Generar reporte de empresas y sus stands asignados
7. Generar reporte de visitantes y los stands que han visitado
8. Generar reporte de calificación promedio por stand

## Decisiones de diseño

- Se usó un **enum `TamanoStand`** en vez de `String` para el tamaño del stand,
  evitando valores inválidos como "grnade" o "Grande "/"grande" inconsistentes.
- **Comentario** guarda una referencia completa al objeto `Visitante` (no solo
  su nombre como texto suelto), lo que refleja mejor la relación de
  composición del diagrama de clases y evita duplicar/desincronizar datos.
- La sincronización de la asociación bidireccional `Empresa` ↔ `Stand`
  (cada uno conoce al otro) se maneja siempre desde `GestorFeria.asignarStand()`,
  para que nunca queden desincronizados.
- Se separó el código en tres paquetes (`modelo`, `servicio`, `app`) siguiendo
  el patrón de capas: modelo de datos, lógica de negocio, y punto de entrada.

## Autor

Proyecto individual — Actividad 2, Programación Orientada por Objetos básica en Java.

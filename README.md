# 🚀 GMM-Java - Gestor Multiproceso Multiplataforma

Proyecto desarrollado para la asignatura **Programación de Servicios y Procesos (PSP)**.

GMM-Java es una aplicación de consola desarrollada en Java que permite gestionar procesos, ejecutar comandos del sistema, supervisar programas, registrar resultados, procesar ficheros en paralelo, analizar dependencias mediante el algoritmo de Bernstein y comparar diferentes algoritmos de planificación de CPU.

---

# 📋 Descripción del Proyecto

El objetivo de este proyecto es construir una herramienta multiplataforma capaz de funcionar tanto en entornos Windows como Linux, permitiendo estudiar y gestionar distintos aspectos relacionados con la programación de procesos y servicios.

La aplicación está organizada en módulos independientes accesibles desde un menú principal.

---

# ✅ Funcionalidades Implementadas

## 🖥️ Módulo 1 - Monitor de Entorno y Sistema

Obtención de información del sistema:

- Nombre del sistema operativo.
- Versión y arquitectura.
- Versión de Java.
- Directorio de trabajo.
- Directorio del usuario.
- Directorio temporal.
- Procesadores disponibles.
- Memoria de la JVM.
- Variables de entorno.
- Compatibilidad multiplataforma.

---

## 💻 Módulo 2 - Ejecutor de Comandos Multiplataforma

Ejecución controlada de comandos mediante `ProcessBuilder`.

Comandos disponibles:

- Listado de archivos.
- Información de red.
- Nombre del equipo.
- Versión de Java.

---

## ⚙️ Módulo 3 - Control del Ciclo de Vida de Procesos

Permite:

- Lanzar procesos.
- Esperar su finalización.
- Obtener el PID.
- Ejecutar procesos largos.
- Cancelar procesos en ejecución.
- Consultar códigos de salida.

---

## 📝 Módulo 4 - Gestión de Entrada, Salida y Logs

Incluye:

- Captura de salida estándar.
- Lectura de flujos de procesos.
- Generación de registros.
- Almacenamiento en archivos de log.

---

## 📂 Módulo 5 - Procesamiento Paralelo de Ficheros

Implementado mediante las clases:

- `Lanzador`
- `ProcesadorFichero`

Características:

- Creación automática de ficheros de prueba.
- Procesamiento paralelo mediante procesos hijos.
- Transformación de contenido a mayúsculas.
- Generación de archivos de salida.
- Medición del tiempo de ejecución.

---

## 🔗 Módulo 6 - Analizador de Dependencias de Bernstein

Permite:

- Definir tareas.
- Analizar lecturas y escrituras.
- Detectar dependencias.
- Comprobar compatibilidad entre tareas.
- Mostrar una matriz de compatibilidad.
- Mostrar un grafo sencillo de dependencias.

---

## 🧠 Módulo 7 - Simulador de Planificación de CPU

Implementa los algoritmos:

### FCFS (First Come First Served)

- Tiempo de espera.
- Tiempo de retorno.
- Diagrama de Gantt.

### SJF (Shortest Job First)

- Ordenación por ráfaga.
- Tiempo de espera.
- Tiempo de retorno.
- Cálculo de medias.

### Round Robin

- Quantum configurable.
- Distribución equitativa de CPU.
- Tiempo de espera.
- Tiempo de retorno.

### Comparador de algoritmos

Permite comparar:

- Tiempo medio de espera.
- Tiempo medio de retorno.
- Rendimiento de cada algoritmo.

---

# 🛠️ Tecnologías Utilizadas

- Java 21
- Maven
- ProcessBuilder
- Runtime API
- Scanner
- BufferedReader
- FileReader
- FileWriter
- PrintWriter

---

# 📁 Estructura del Proyecto

```text
com.gmm
│
├── Main
│
├── menu
│   └── MenuPrincipal
│
├── modulo1
│   └── MonitorSistema
│
├── modulo2
│   └── EjecutorComandos
│
├── modulo3
│   └── ControlProcesos
│
├── modulo4
│   └── GestorLogs
│
├── modulo5
│   ├── Lanzador
│   └── ProcesadorFichero
│
├── modulo6
│   ├── AnalizadorBernstein
│   └── Tarea
│
└── modulo7
    ├── ProcesoCPU
    ├── FCFS
    ├── SJF
    ├── RoundRobin
    └── SimuladorCPU
```

---

# ▶️ Ejecución

Clonar el repositorio:

```bash
git clone URL_DEL_REPOSITORIO
```

Acceder al proyecto:

```bash
cd GMM-Java
```

Ejecutar el proyecto:

```bash
mvn exec:java
```

---

# 📸 Evidencias

El proyecto ha sido probado correctamente en todos los módulos:

- Información del sistema.
- Ejecución de comandos.
- Gestión de procesos.
- Procesamiento paralelo.
- Generación de logs.
- Análisis de Bernstein.
- Planificación de CPU.

---

# 🎯 Resultados

El proyecto permite estudiar y practicar los conceptos fundamentales de la Programación de Servicios y Procesos mediante una aplicación modular desarrollada íntegramente en Java.

Se han implementado mecanismos de gestión de procesos, comunicación mediante flujos, ejecución paralela, análisis de dependencias y simulación de algoritmos de planificación.

---

# 👨‍💻 Autor

**Carlos Romero Godino**

Proyecto académico desarrollado para la asignatura **Programación de Servicios y Procesos (PSP)**.

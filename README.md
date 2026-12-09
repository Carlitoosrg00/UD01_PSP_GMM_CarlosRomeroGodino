🚀 GMM-Java - Gestor Multiproceso Multiplataforma

Proyecto desarrollado para la asignatura Programación de Servicios y Procesos (PSP).

GMM-Java es una aplicación de consola desarrollada en Java que permite analizar, ejecutar y gestionar procesos, supervisar la ejecución de programas, procesar ficheros en paralelo, estudiar dependencias mediante el algoritmo de Bernstein y comparar distintos algoritmos de planificación de CPU.

📋 Funcionalidades
✅ Módulo 1 - Monitor de entorno y sistema
Permite obtener información detallada sobre el entorno de ejecución:

Sistema operativo.
Versión y arquitectura.
Versión de Java.
Directorio de trabajo.
Directorio personal del usuario.
Directorio temporal.
Procesadores disponibles.
Memoria de la JVM.
Variables de entorno.
Compatibilidad Windows/Linux.
✅ Módulo 2 - Ejecutor de comandos multiplataforma
Permite ejecutar comandos del sistema operativo mediante ProcessBuilder.

Operaciones disponibles:

Listar archivos.
Mostrar información de red.
Obtener nombre del equipo.
Consultar versión de Java.
✅ Módulo 3 - Control del ciclo de vida de procesos
Incluye herramientas para la gestión de procesos:

Lanzamiento de procesos.
Espera de finalización.
Obtención de PID.
Procesos largos.
Cancelación de procesos.
Registro de códigos de salida.
✅ Módulo 4 - Gestión de entrada, salida y logs
Permite trabajar con la salida de los procesos:

Captura de salida estándar.
Lectura de flujos.
Registro de resultados.
Generación de ficheros de log.
✅ Módulo 5 - Procesamiento paralelo de ficheros
Implementado mediante:

Clase Lanzador
Clase ProcesadorFichero
Características:

Creación automática de archivos de prueba.
Procesamiento paralelo mediante procesos hijos.
Generación de archivos de salida.
Medición del tiempo de ejecución.
✅ Módulo 6 - Analizador de dependencias de Bernstein
Permite determinar si varias tareas pueden ejecutarse simultáneamente.

Incluye:

Análisis de lecturas y escrituras.
Detección de dependencias.
Diagnóstico de compatibilidad.
Matriz de compatibilidad.
Grafo de dependencias.
✅ Módulo 7 - Simulador de planificación de CPU
Implementa diferentes algoritmos de planificación:

FCFS (First Come First Served)
Tiempo de espera.
Tiempo de retorno.
Diagrama de Gantt.
SJF (Shortest Job First)
Ordenación por ráfaga.
Tiempo de espera.
Tiempo de retorno.
Cálculo de medias.
Round Robin
Quantum configurable.
Reparto equitativo de CPU.
Tiempo de espera.
Tiempo de retorno.
Comparador de algoritmos
Permite comparar:

Tiempo medio de espera.
Tiempo medio de retorno.
Rendimiento de cada algoritmo.
🛠 Tecnologías utilizadas
Java 21
Maven
ProcessBuilder
Runtime API
Scanner
FileReader
FileWriter
BufferedReader
PrintWriter
📂 Estructura del proyecto
com.gmm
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
├── modulo7
│   ├── ProcesoCPU
│   ├── FCFS
│   ├── SJF
│   ├── RoundRobin
│   └── SimuladorCPU
│
└── Main
▶️ Ejecución
Clonar el repositorio:

git clone URL_DEL_REPOSITORIO
Acceder al proyecto:

cd GMM-Java
Ejecutar:

mvn exec:java
📸 Evidencias
El proyecto incluye pruebas de funcionamiento de todos los módulos:

Información del sistema.
Ejecución de comandos.
Gestión de procesos.
Procesamiento paralelo.
Registros de ejecución.
Análisis de Bernstein.
Planificación de CPU.
👨‍💻 Autor
Carlos Romero Godino

Proyecto académico desarrollado para la asignatura Programación de Servicios y Procesos (PSP).

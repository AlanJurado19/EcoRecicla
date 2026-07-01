# EcoRecicla - Sistema de Gestion de Reciclaje Comunitario

Proyecto Final - ISWZ1103 Programacion II
Group 3: Andrew Arcos, Miguel Torres, Mathias Zea, Alan Martin

## Descripcion

Aplicacion de escritorio con interfaz grafica (Java Swing) que gestiona un
sistema de reciclaje comunitario: recicladores que acumulan puntos al
entregar material en contenedores, y que pueden canjear esos puntos por
recompensas.

## Estructura del proyecto

```
src/
├── Main.java              (punto de entrada)
├── modelo/                (clases de datos: Reciclador, Contenedor,
│                            Recoleccion, Recompensa, Canje, TipoMaterial)
├── negocio/                (logica de negocio: 5 Gestores + 2 excepciones
│                            personalizadas)
└── interfaz/               (interfaz grafica Swing: VentanaPrincipal +
                             4 paneles, uno por modulo)
```

## Como compilar y ejecutar

### Opcion 1: Desde IntelliJ IDEA
1. Abrir la carpeta del proyecto con "Open".
2. Verificar que el Project SDK sea Java 17 o superior.
3. Click derecho sobre `src/Main.java` > Run 'Main.main()'.

### Opcion 2: Desde la terminal
```bash
javac -d out $(find src -name "*.java")
java -cp out Main
```

## Modulos y responsables

| Modulo | Responsable | Regla de negocio principal |
|---|---|---|
| Recicladores | Andrew Arcos | Consulta de historial de puntos |
| Contenedores | Miguel Torres | Calculo de % de llenado y alerta al 80% |
| Recolecciones | Mathias Zea | Calculo de puntos (kg x valor material) y validacion de capacidad |
| Recompensas y Canjes | Alan Martin | Validacion de saldo de puntos y stock antes de canjear |

## Puntos por tipo de material (kg)

- Vidrio: 5 pts/kg
- Papel: 3 pts/kg
- Plastico: 4 pts/kg
- Metal: 8 pts/kg

## Excepciones personalizadas

- `CapacidadExcedidaException`: se lanza al intentar registrar una recoleccion
  que excede la capacidad restante del contenedor.
- `SaldoInsuficienteException`: se lanza al intentar canjear una recompensa
  sin puntos o stock suficientes.

## Evidencias de funcionamiento

Las capturas `evidencia1` a `evidencia7` corresponden a los casos de prueba
documentados en la seccion 8 del PDF del proyecto (`Plan de Pruebas y
Evidencias de Funcionamiento`), incluyendo los flujos exitosos y los dos
escenarios de error controlados por excepciones.

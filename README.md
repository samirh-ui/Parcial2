# Parcial2

Este proyecto es un juego de batallas entre criaturas usando polimorfismo, interfaces y composición en Java.

## Estructura del proyecto

- `src/com/parcial2/creatures` - Clases de criaturas y su lógica de ataque/defensa.
- `src/com/parcial2/interfaces` - Interfaces `Volador` y `Magico`.
- `src/com/parcial2/gear` - Clase `Arma` para composición de equipamiento.
- `src/com/parcial2/battle` - Simulador de combate.
- `src/com/parcial2/Main.java` - Entrada principal del programa.

## Dependencias y compilación

Este proyecto usa Maven como gestor de dependencias. El archivo principal del proyecto es `pom.xml`.

### Compilar

```bash
mvn clean package
```

### Ejecutar

```bash
java -jar target/parcial2-1.0-SNAPSHOT.jar
```


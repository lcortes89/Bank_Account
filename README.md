# Cuenta Bancaria en Java

🔗 [Repositorio en GitHub](https://github.com/lcortes89/Cuenta_bancaria)

Ejercicio donde se modela una cuenta bancaria genérica y dos variantes por herencia (cuenta de ahorros y cuenta corriente), con tests unitarios y cobertura verificada con JaCoCo.

[![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)](https://www.oracle.com/java/technologies/downloads/) [![Maven](https://img.shields.io/badge/build-Maven-C71A36?logo=apachemaven&logoColor=white)](https://maven.apache.org/) [![JUnit5](https://img.shields.io/badge/tested%20with-JUnit%205-25A162?logo=junit5&logoColor=white)](https://junit.org/junit5/) [![Hamcrest](https://img.shields.io/badge/matchers-Hamcrest-6E4C13)](https://hamcrest.org/JavaHamcrest/) [![JaCoCo](https://img.shields.io/badge/coverage-JaCoCo-D2232A)](https://www.jacoco.org/jacoco/)

<a id="indice"></a>

# 📑 Índice

- [📖 Descripción](#descripcion)
- [🚀 Demo](#demo)
- [✨ Características](#caracteristicas)
- [🛠 Tecnologías](#tecnologias)
- [⚙ Instalación](#instalacion)
- [▶ Uso](#uso)
- [🗺 Diagrama UML](#diagrama)
- [🧪 Testing y cobertura](#testing)
- [📂 Estructura del proyecto](#estructura)
- [👩‍💻 Autora](#autora)

<a id="descripcion"></a>

## Descripción

`Cuenta`  clase padre, con `CuentaAhorros` y `CuentaCorriente` clases hijas que heredan el comportamiento común (consignar, retirar, calcular interés, generar extracto) y añaden la regla propia de cada tipo de cuenta.

[↑ Índice](#indice) • [Demo →](#demo)

<a id="demo"></a>

## Demo

```java
Cuenta cuenta = new Cuenta(100000f, 12f);
cuenta.consignar(5000f);
cuenta.retirar(2000f);
cuenta.extractoMensual();
System.out.println(cuenta.imprimir());
```

[← Descripción](#descripcion) • [↑ Índice](#indice) • [Características →](#caracteristicas)

<a id="caracteristicas"></a>

## Características

- `Cuenta`: consignar, retirar (no permite superar el saldo), calcular interés mensual, generar extracto e imprimir. Atributos protegidos.
- `CuentaAhorros`: se activa/inactiva automáticamente según el saldo (mínimo $10000); cobra $1000 de comisión por cada retiro que exceda de 4 al mes.
- `CuentaCorriente`: permite sobregiro al retirar más del saldo disponible; las consignaciones lo reducen automáticamente.
- 27 tests unitarios con JUnit 5 + Hamcrest.
- 100% de cobertura verificada con JaCoCo (mínimo exigido: 70%).

[← Demo](#demo) • [↑ Índice](#indice) • [Tecnologías →](#tecnologias)

<a id="tecnologias"></a>

<a id="tecnologias"></a>

## Tecnologías

- <img src="https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white" alt="Java 21" align="middle"> — Lenguaje de programación del proyecto
- <img src="https://img.shields.io/badge/build-Maven-C71A36?logo=apachemaven&logoColor=white" alt="Maven" align="middle"> — Gestor de dependencias y construcción del proyecto
- <img src="https://img.shields.io/badge/tested%20with-JUnit%205-25A162?logo=junit5&logoColor=white" alt="JUnit 5" align="middle"> — Framework de tests unitarios
- <img src="https://img.shields.io/badge/matchers-Hamcrest-6E4C13" alt="Hamcrest" align="middle"> — Librería de matchers para aserciones legibles
- <img src="https://img.shields.io/badge/coverage-JaCoCo-D2232A" alt="JaCoCo" align="middle"> — Medición de la cobertura de tests
- <img src="https://img.shields.io/badge/Visual%20Studio%20Code-007ACC?logo=visualstudiocode&logoColor=white" alt="VS Code" align="middle"> — Editor usado para desarrollar y gestionar el proyecto
- <img src="https://img.shields.io/badge/Markdown-000000?logo=markdown&logoColor=white" alt="Markdown" align="middle"> — Lenguaje de marcado para el README
- <img src="https://img.shields.io/badge/Git-F05032?logo=git&logoColor=white" alt="Git" align="middle"> <img src="https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white" alt="GitHub" align="middle"> — Control de versiones y alojamiento del proyecto

[← Características](#caracteristicas) • [↑ Índice](#indice) • [Instalación →](#instalacion)

<a id="instalacion"></a>

## Instalación

```bash
git clone https://github.com/lcortes89/Cuenta_bancaria.git
cd Cuenta_bancaria
```

[← Tecnologías](#tecnologias) • [↑ Índice](#indice) • [Uso →](#uso)

<a id="uso"></a>

## Uso

```java
CuentaAhorros ahorros = new CuentaAhorros(15000f, 3f);
ahorros.consignar(2000f);
ahorros.retirar(1000f);
ahorros.extractoMensual();
System.out.println(ahorros.imprimir());

CuentaCorriente corriente = new CuentaCorriente(10000f, 5f);
corriente.retirar(15000f); // genera sobregiro de 5000
corriente.consignar(8000f); // reduce el sobregiro
System.out.println(corriente.imprimir());
```

[← Instalación](#instalacion) • [↑ Índice](#indice) • [Diagrama UML →](#diagrama)

<a id="diagrama"></a>

## Diagrama UML

![Diagrama de clases](docs/img/diagram.png)

[← Uso](#uso) • [↑ Índice](#indice) • [Testing y cobertura →](#testing)

<a id="testing"></a>

## Testing y cobertura

```bash
mvn clean verify
```

Se realizaron 27 pruebas divididas en tres archivos, uno por cada clase (`CuentaTest`, `CuentaAhorrosTest` y `CuentaCorrienteTest`). Con ellas se comprueba que la cuenta se cree bien, que consignar y retirar funcionen correctamente (también cuando se intenta retirar más del saldo, que debe marcar error), que el interés y el extracto mensual calculen bien, que la cuenta de ahorros se active o desactive según el saldo, y que la cuenta corriente maneje bien el sobregiro. Se configuró el proyecto para que, si la cobertura de las pruebas llega a bajar del 70%, la construcción del proyecto falle sola ( JaCoCo, que es la que mide qué tanto del código quedó realmente probado).

![Tests en VSCode](docs/img/testing.png)

![Cobertura JaCoCo — 100%](docs/img/testing-coverage.png)

[← Diagrama UML](#diagrama) • [↑ Índice](#indice) • [Estructura del proyecto →](#estructura)

<a id="estructura"></a>

## Estructura del proyecto

```
Cuenta_bancaria/
├── docs/
│   ├── diagrama-uml.mmd
│   └── img/
│       ├── diagram.png
│       ├── testing.png
│       └── testing-coverage.png
├── src/
│   ├── main/java/luisa/banco/
│   │   ├── Cuenta.java
│   │   ├── CuentaAhorros.java
│   │   └── CuentaCorriente.java
│   └── test/java/luisa/banco/
│       ├── CuentaTest.java
│       ├── CuentaAhorrosTest.java
│       └── CuentaCorrienteTest.java
├── pom.xml
└── README.md
```

[← Testing y cobertura](#testing) • [↑ Índice](#indice) • [Autora →](#autora)

<a id="autora"></a>

## Autora

**[Luisa Cortés](https://github.com/lcortes89)**

[← Estructura del proyecto](#estructura) • [↑ Índice](#indice)
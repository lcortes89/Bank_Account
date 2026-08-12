# Bank Account in Java

🔗 [Repository on GitHub](https://github.com/lcortes89/Bank_Account)

Exercise modeling a generic bank account and two variants through inheritance (savings account and checking account), organized into model and service layers, with unit tests and coverage verified with JaCoCo.

[![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)](https://www.oracle.com/java/technologies/downloads/) [![Maven](https://img.shields.io/badge/build-Maven-C71A36?logo=apachemaven&logoColor=white)](https://maven.apache.org/) [![JUnit5](https://img.shields.io/badge/tested%20with-JUnit%205-25A162?logo=junit5&logoColor=white)](https://junit.org/junit5/) [![Hamcrest](https://img.shields.io/badge/matchers-Hamcrest-6E4C13)](https://hamcrest.org/JavaHamcrest/) [![JaCoCo](https://img.shields.io/badge/coverage-JaCoCo-D2232A)](https://www.jacoco.org/jacoco/)

<a id="index"></a>

# 📑 Index

- [📖 Description](#description)
- [🚀 Demo](#demo)
- [✨ Features](#features)
- [🛠 Technologies](#technologies)
- [⚙ Installation](#installation)
- [▶ Usage](#usage)
- [🗺 UML Diagram](#diagram)
- [🧪 Testing and coverage](#testing)
- [📂 Project structure](#structure)
- [👩‍💻 Author](#author)

<a id="description"></a>

## Description

`Account` is the parent class, with `SavingsAccount` and `CheckingAccount` as child classes that inherit the common behavior (deposit, withdraw, calculate interest, generate the statement) and add each account type's own rule. `AccountService` is an additional layer that orchestrates account creation and operations, without duplicating the business logic that lives in the model.

[↑ Index](#index) • [Demo →](#demo)

<a id="demo"></a>

## Demo

```java
Account account = new Account(100000f, 12f);
account.deposit(5000f);
account.withdraw(2000f);
account.monthlyStatement();
System.out.println(account.print());
```

[← Description](#description) • [↑ Index](#index) • [Features →](#features)

<a id="features"></a>

## Features

- `Account`: deposit, withdraw (does not allow exceeding the balance), calculate monthly interest, generate statement and print. Protected attributes.
- `SavingsAccount`: automatically activates/deactivates based on the balance (minimum $10000); charges a $1000 fee for each withdrawal beyond 4 per month.
- `CheckingAccount`: allows overdraft when withdrawing more than the available balance; deposits reduce it automatically.
- `AccountService`: service layer that creates accounts and orchestrates their operations through the model's public API.
- 33 unit tests with JUnit 5 + Hamcrest.
- 100% coverage verified with JaCoCo (minimum required: 70%).

[← Demo](#demo) • [↑ Index](#index) • [Technologies →](#technologies)

<a id="technologies"></a>

## Technologies

- <img src="https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white" alt="Java 21" align="middle"> — Programming language used for the project
- <img src="https://img.shields.io/badge/build-Maven-C71A36?logo=apachemaven&logoColor=white" alt="Maven" align="middle"> — Dependency management and build tool
- <img src="https://img.shields.io/badge/tested%20with-JUnit%205-25A162?logo=junit5&logoColor=white" alt="JUnit 5" align="middle"> — Unit testing framework
- <img src="https://img.shields.io/badge/matchers-Hamcrest-6E4C13" alt="Hamcrest" align="middle"> — Matcher library for readable assertions
- <img src="https://img.shields.io/badge/coverage-JaCoCo-D2232A" alt="JaCoCo" align="middle"> — Test coverage measurement
- <img src="https://img.shields.io/badge/Visual%20Studio%20Code-007ACC?logo=visualstudiocode&logoColor=white" alt="VS Code" align="middle"> — Editor used to develop and manage the project
- <img src="https://img.shields.io/badge/Markdown-000000?logo=markdown&logoColor=white" alt="Markdown" align="middle"> — Markup language for the README
- <img src="https://img.shields.io/badge/Git-F05032?logo=git&logoColor=white" alt="Git" align="middle"> <img src="https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white" alt="GitHub" align="middle"> — Version control and project hosting

[← Features](#features) • [↑ Index](#index) • [Installation →](#installation)

<a id="installation"></a>

## Installation

```bash
git clone https://github.com/lcortes89/Bank_Account.git
cd Bank_Account
```

[← Technologies](#technologies) • [↑ Index](#index) • [Usage →](#usage)

<a id="usage"></a>

## Usage

```java
SavingsAccount savings = new SavingsAccount(15000f, 3f);
savings.deposit(2000f);
savings.withdraw(1000f);
savings.monthlyStatement();
System.out.println(savings.print());

CheckingAccount checking = new CheckingAccount(10000f, 5f);
checking.withdraw(15000f); // generates an overdraft of 5000
checking.deposit(8000f); // reduces the overdraft
System.out.println(checking.print());
```

[← Installation](#installation) • [↑ Index](#index) • [UML Diagram →](#diagram)

<a id="diagram"></a>

## UML Diagram

![Class diagram](docs/img/diagram.png)

[← Usage](#usage) • [↑ Index](#index) • [Testing and coverage →](#testing)

<a id="testing"></a>

## Testing and coverage

```bash
mvn clean verify
```

33 tests were written across four files: `AccountTest`, `SavingsAccountTest` and `CheckingAccountTest` for the model, and `AccountServiceTest` for the service layer. They verify that the account is created correctly, that deposits and withdrawals work as expected (including when trying to withdraw more than the balance, which must throw an error), that interest and the monthly statement are calculated correctly, that the savings account activates/deactivates based on the balance, that the checking account handles overdraft correctly, and that `AccountService` correctly delegates to the model using only its public API. The project is configured so that, if test coverage drops below 70%, the build fails automatically (that's done by a tool called JaCoCo, which measures how much of the code was actually tested).

![Tests in VSCode](docs/img/testing.png)

![JaCoCo coverage — 100%](docs/img/testing-coverage.png)

[← UML Diagram](#diagram) • [↑ Index](#index) • [Project structure →](#structure)

<a id="structure"></a>

## Project structure

```
BANCK_ACCOUNT
├── docs/
│   ├── diagrama-uml.mmd
│   └── img/
│       ├── diagram.png
│       ├── testing.png
│       └── testing-coverage.png
├── src/
│   ├── main/java/luisa/bank/
│   │   ├── model/
│   │   │   ├── Account.java
│   │   │   ├── SavingsAccount.java
│   │   │   └── CheckingAccount.java
│   │   └── service/
│   │       └── AccountService.java
│   └── test/java/luisa/bank/
│       ├── model/
│       │   ├── AccountTest.java
│       │   ├── SavingsAccountTest.java
│       │   └── CheckingAccountTest.java
│       └── service/
│           └── AccountServiceTest.java
├── pom.xml
└── README.md
```

[← Testing and coverage](#testing) • [↑ Index](#index) • [Author →](#author)

<a id="author"></a>

## Author

**[Luisa Cortés](https://github.com/lcortes89)**

[← Project structure](#structure) • [↑ Index](#index)
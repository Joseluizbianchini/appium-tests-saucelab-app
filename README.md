# Appium — My Demo App (Sauce Labs)

Projeto de testes de automação mobile Android com **Appium** e **Java**, usando o aplicativo de demonstração da **Sauce Labs**: [My Demo App Android](https://github.com/saucelabs/my-demo-app-android).

O app sob teste é o **My Demo App** (package `com.saucelabs.mydemoapp.android`), um e-commerce de exemplo mantido pela Sauce Labs para fins de aprendizado e demonstração.

## Stack

| Item | Versão / detalhe |
|------|------------------|
| Java | 11 |
| Build | Maven |
| Testes | JUnit 4 |
| Cliente | Appium Java Client `10.1.1` |
| Automação | UiAutomator2 |
| App | `mda-2.2.0-25.apk` (Sauce Labs My Demo App) |

## Pré-requisitos

- JDK 11+
- Maven
- Android SDK / emulador (ou device físico via USB com depuração USB)
- [Appium Server](https://appium.io/) (ex.: Appium 2) com driver **UiAutomator2**
- Appium rodando em `http://127.0.0.1:4723/`

## App sob teste (Sauce Labs)

1. Baixe o APK nas [releases do My Demo App Android](https://github.com/saucelabs/my-demo-app-android/releases).
2. Coloque o arquivo em:

```text
apps/mda-2.2.0-25.apk
```

Os testes apontam para esse caminho relativo ao root do projeto.

Credenciais de exemplo usadas no app (usuário padrão da Sauce Labs):

| Campo | Valor |
|-------|--------|
| Email | `bod@example.com` |
| Senha | `10203040` |

## Como rodar

1. Suba o emulador/device Android.
2. Inicie o Appium Server na porta `4723`.
3. Execute os testes:

```bash
mvn test
```

Ou uma classe específica:

```bash
mvn test -Dtest=LoginTest
mvn test -Dtest=CicloCompraTest
```

## Testes

| Classe | Cenário |
|--------|---------|
| `LoginTest` | Login pelo menu lateral e retorno ao catálogo de produtos |
| `CicloCompraTest` | Fluxo de compra: produto → carrinho → login → checkout → pagamento → confirmação |

Pacote dos testes:

```text
src/test/java/org/appium/saucelabs/tests/
```

## Estrutura

```text
appium/
├── apps/                          # APK do My Demo App (Sauce Labs)
├── src/test/java/org/appium/saucelabs/tests/
│   ├── LoginTest.java
│   └── CicloCompraTest.java
├── pom.xml
└── README.md
```

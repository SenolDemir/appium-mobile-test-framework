# Mobile App Test Framework (Appium, Java, TestNG)

[![Java 21](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Maven](https://img.shields.io/badge/Maven-3.9%2B-C71A36?logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![Appium](https://img.shields.io/badge/Appium-3-EE376D?logo=appium&logoColor=white)](https://appium.io/)
[![TestNG](https://img.shields.io/badge/TestNG-7.10-DC143C)](https://testng.org/)
[![Android](https://img.shields.io/badge/Android-Automation-3DDC84?logo=android&logoColor=white)](https://www.android.com/)
[![iOS](https://img.shields.io/badge/iOS-Automation-000000?logo=apple&logoColor=white)](https://www.apple.com/ios/)
![SauceLabs](https://img.shields.io/badge/Sauce%20Labs-Cloud%20Testing-E2231A?logo=saucelabs&logoColor=white)
[![Mobile App Tests (CI Emulator)](https://github.com/SenolDemir/appium-mobile-test-framework/actions/workflows/ci-android-emulator-test.yml/badge.svg)](https://github.com/SenolDemir/appium-mobile-test-framework/actions/workflows/ci-android-emulator-test.yml)

A config-driven mobile test automation framework built with **Appium 3**, **Java 21**, **TestNG** and the **Page Object Model**. One setting (`PROFILE`) switches the same tests between an Android emulator, a real device, an iOS simulator and cloud providers.

The app under test is the [Sauce Labs My Demo App](https://github.com/saucelabs/my-demo-app-android).

## Status

| Area | State |
|---|---|
| Android emulator | Working |
| Local Appium server start/stop from code | Working |
| Config-driven capabilities (profiles) | Working |
| Page Object Model (products, product details) | Working |
| Android real device | Profile ready, needs `ANDROID_UDID` |
| iOS simulator | Working|
| Cart flow (`CartPage`) | Planned |
| Sauce Labs | Working (Sauce Labs) |
| GitHub Actions CI | Working|
| Reporting and screenshots on failure (ExtentReports) | Working |

## Tech stack

- Java 21, Maven
- Appium Java client 10.1.1, Appium server 3 (UiAutomator2 / XCUITest)
- TestNG 7.10
- ExtentReports 5.1.2 for HTML reporting
- dotenv-java for managing local environment variables
- IntelliJ IDEA, GitHub Copilot, and the optional Appium MCP development integration
- GitHub Actions CI (Sauce Labs workflow, Android emulator CI workflow)

Appium MCP is an optional IDE aid for exploring the app and generating tests. Its reusable Android and iOS capability presets are in `src/test/resources/config/mcp-capabilities.json`. Update the device identifiers and local app paths in that file to match your machine before using the presets. MCP is separate from the framework's Maven test execution, which uses the Appium Java client and profile properties.

## How it works

```
Test -> BaseTest -> DriverFactory -> CapabilitiesFactory -> ConfigReader -> config/<profile>.properties
                 -> AppiumServerManager (local profiles only)
```

1. `ConfigReader` picks a profile and loads `config/<profile>.properties`.
2. `CapabilitiesFactory` turns every `cap.*` line into an Appium capability (adds the `appium:` prefix, converts numbers and booleans, resolves the app path).
3. `DriverFactory` creates an `AndroidDriver` or `IOSDriver` based on the `platform` value.
4. `BaseTest` starts the local Appium server once per run (`@BeforeSuite`), creates the driver per class and quits it afterwards.
5. Tests only talk to page objects, so they contain no locators, waits or device values.

## Project structure

```
.
├── pom.xml
├── testng.xml
├── .github/
│   ├── copilot-instructions.md   # Repository-specific guidance for GitHub Copilot
│   └── workflows/
│       ├── ci-android-emulator-test.yml  # CI on a GitHub Actions Android emulator
│       └── saucelabs-mobile-test.yml     # CI on Sauce Labs devices (profile matrix)
├── .env.example                 # Template for local settings
├── apps/
│   ├── mda-2.3.0-27.apk         # Android app
│   ├── SauceLabs-Demo-App.ipa   # iOS app
│   └── My Demo App.app/         # iOS simulator app
└── src/test/
    ├── java/
    │   ├── pages/               # BasePage, ProductsPage, ProductDetailsPage, etc.
    │   ├── tests/               # BaseTest and platform tests
    │   └── utils/
    │       ├── ConfigReader.java
    │       ├── CapabilitiesFactory.java
    │       ├── DriverFactory.java
    │       ├── AppiumServerManager.java
    │       ├── ExtentManager.java          # reporting
    │       ├── ExtentTestManager.java       # reporting
    │       └── TestListener.java            # reporting
    │  
    └── resources/config/
        ├── android-emulator.properties
        ├── android-emulator-ci.properties
        ├── android-real.properties
        ├── ios-simulator.properties
        ├── saucelabs-android-emulator.properties
        ├── saucelabs-android-real.properties
        ├── saucelabs-ios-simulator.properties
        └── mcp-capabilities.json # Optional Appium MCP Android/iOS session presets
```

## Prerequisites

- JDK 21
- Maven 3.9+
- Node.js 22 and Appium 3 (`npm install -g appium`)
- Appium drivers: `appium driver install uiautomator2` (and `xcuitest` for iOS)
- Android Studio with an emulator (Android 15 used here), `ANDROID_HOME` set
- Xcode with a simulator (iOS profile only)

## Setup

1. Clone the repository.
2. Put the app in `apps/` (the file name must match `cap.app` in the profile).
3. Copy the environment template and edit it:

   ```bash
   cp .env.example .env
   ```

4. Find your local paths:

   ```bash
   which node
   npm root -g      # APPIUM_MAIN_JS = <this path>/appium/index.js
   ```

### Appium MCP in IntelliJ

Appium MCP is for IDE-based app exploration; it is not needed to build or run the Maven tests. For MCP sessions, start an Appium server manually at `http://127.0.0.1:4723`, then use the capability presets in `src/test/resources/config/mcp-capabilities.json`. The presets include machine-specific values, such as the Android emulator UDID and absolute app paths, so adjust them for your device and checkout. The repository's `.github/copilot-instructions.md` contains additional project guidance for Copilot-assisted MCP exploration.

**`.env` reference**

```
PROFILE=android-emulator
APPIUM_PORT=4723
APPIUM_MAIN_JS=/opt/homebrew/lib/node_modules/appium/index.js
NODE_PATH_BIN=/opt/homebrew/opt/node@22/bin/node
ANDROID_UDID=
DEMO_USERNAME=
DEMO_PASSWORD=
```

`APPIUM_MAIN_JS` and `NODE_PATH_BIN` are optional. If they are missing, the server manager falls back to auto-detection. This matters on macOS, where IntelliJ often does not inherit the terminal's `PATH`.
Set `DEMO_USERNAME` and `DEMO_PASSWORD` to a valid My Demo App account. Environment variables take precedence over `.env`; keep the values private.

## Running tests

See [Maven Test Commands](commands.md) for common commands to run the full suite, select a profile, run a test class, or override a capability. Start the target emulator or simulator before running UI tests.

### Test suites and groups

Tests are organized with TestNG groups, `regression` (full coverage) and `smoke` (a fast subset), selected via two suite files:

- `testng.xml` — full regression suite, runs every test class. This is the default (`<suiteXmlFile>` in `pom.xml`), used by `mvn test`.
- `testng-smoke.xml` — runs only tests tagged with the `smoke` group across the `tests` package. Select it with `mvn test -DsuiteXmlFile=testng-smoke.xml`.

Tag a `@Test` with `groups = {"smoke", "regression"}` to include it in both suites, or `groups = {"regression"}` to run it only in the full regression suite.


### Profile priority

The first match wins:

1. `-Dprofile=...` (command line or IntelliJ VM options)
2. `PROFILE` environment variable
3. `PROFILE` in `.env`
4. Default: `android-emulator`

## Profiles

A profile is a properties file in `src/test/resources/config/`.

```properties
platform=android
execution.mode=local

cap.platformName=Android
cap.automationName=UiAutomator2
cap.platformVersion=15
cap.deviceName=Pixel 7
cap.app=apps/mda-2.3.0-27.apk
cap.appWaitActivity=*
cap.autoGrantPermissions=true
```

- Every `cap.*` key becomes an Appium capability, so adding one never needs a Java change.
- `${NAME}` placeholders are filled from environment variables or `.env`, which keeps device ids and cloud credentials out of the repository.
- `execution.mode=local` starts Appium from code. `execution.mode=cloud` skips it and uses `server.url` from the profile.

Sauce Labs profiles run the suite on Sauce Labs

```properties
platform=android
execution.mode=cloud
server.url=https://ondemand.eu-central-1.saucelabs.com:443/wd/hub

cap.platformName=Android
cap.automationName=UiAutomator2
cap.deviceName=Android GoogleAPI Emulator
cap.platformVersion=12.0
cap.app=storage:filename=mda-2.3.0-27.apk
cap.appWaitActivity=*
cap.autoGrantPermissions=true

sauce.username=${SAUCE_USERNAME}
sauce.accessKey=${SAUCE_ACCESS_KEY}
sauce.build=local-build
sauce.name=MyDemoApp tests
sauce.deviceOrientation=PORTRAIT
```

## Locator Strategy

Page objects follow the same pattern across the codebase (see `pages/ProductDetailsPage.java`):

- Locators are `private static final By ANDROID_*` / `IOS_*` fields, never exposed outside the page object.
- The constructor picks the platform-specific locator once via `isAndroid()` and stores it in a `final By` field used by the page's methods.
- Preferred locator types, in order: accessibility id / resource id, then UiAutomator2 (`AppiumBy.androidUIAutomator`) on Android or iOS class chain (`AppiumBy.iOSClassChain`) on iOS. XPath, `Thread.sleep`, and implicit waits are avoided.
- Explicit waits live in `pages/BasePage` (`click`, `getText`, `isVisible`, `getPresentAttribute`); page objects reuse these helpers instead of duplicating wait logic.
- Where a locator needs extra context (e.g. the Android `UiScrollable` scroll-into-view workaround for the blue color swatch), the reasoning is documented with a short comment next to the locator.

## Test Data

Shared, static test data lives in `utils/TestData.java`:

- `PRODUCT_NAME`, `PRODUCT_PRICE`, `PRODUCT_COLOUR`, `QUANTITY` — the product used by the purchase journey test.
- `CARD` — demo card details from `CardDetails.demo()` (`utils/CardDetails.java`). Card numbers are never generated; this fixed demo value is reused everywhere a card is required.

Dynamic data uses JavaFaker instead of hardcoded values:

- `utils/ShippingAddress.random()` generates a full name, street, city, state, zip code, and country with JavaFaker (`Locale.US`). Generate it once per test and reuse the same instance for both filling the shipping form and asserting the Review Order page, so the assertions match what was entered.

## Reporting

Every run produces an ExtentReports HTML report, independent of the Surefire output:

- Report path: `target/extent-report/index.html`. Open it directly in a browser after the run.
- Each test entry logs the profile, device, platform version, automation engine and Appium session ID.
- On failure, `TestListener` attaches a screenshot (captured from the driver as base64) to the report in addition to the exception details.
- Default TestNG/Surefire reports (`target/surefire-reports/`) and `target/appium.log` are still produced alongside the Extent report.

## Continuous Integration (CI)

Two GitHub Actions workflows live in `.github/workflows/`. Both are currently manual (`workflow_dispatch`); the `push`/`pull_request` triggers are commented out until the suite is stable enough to gate merges.

| Workflow | Trigger | What it runs | Required secrets |
|---|---|---|---|
| `ci-android-emulator-test.yml` | Manual | Boots an Android emulator (`reactivecircus/android-emulator-runner`, API 35) and runs `mvn test -Dprofile=android-emulator-ci` | `APP_USER_NAME`, `APP_PASSWORD` |
| `saucelabs-mobile-test.yml` | Manual | Matrix job running `mvn test -Dprofile=<profile>` against `saucelabs-android-emulator` and `saucelabs-android-real` (sequential, `max-parallel: 1`) | `SAUCE_USERNAME`, `SAUCE_ACCESS_KEY`, `APP_USER_NAME`, `APP_PASSWORD` |

Both workflows set up JDK 21 via `actions/setup-java` and upload `target/surefire-reports` and `target/extent-report` as build artifacts on every run (pass or fail); the emulator workflow also uploads `target/appium.log`. Configure the secrets above under the repository's **Settings → Secrets and variables → Actions** before running either workflow.

## Troubleshooting

| Problem | Cause and fix |
|---|---|
| `SessionNotCreatedException: ... SplashActivity never started` | The splash screen hands off to another activity, so Appium's wait fails. Set `cap.appWaitActivity=*` in the profile. |
| Appium fails to start from code on macOS | IntelliJ does not see your shell `PATH`. Set `APPIUM_MAIN_JS` and `NODE_PATH_BIN` in `.env`. |
| `APPIUM_MAIN_JS` does not work with `/opt/homebrew/bin/appium` | That is a launcher symlink. Use `<npm root -g>/appium/index.js`. |
| `NullPointerException: driver is null` | A test class declares its own `driver` field or `@BeforeClass` method, hiding the one in `BaseTest`. Remove them and extend `BaseTest`. Also check the console above the error for a failed setup. |
| `Profile file not found on classpath` | The profile name does not match a file in `config/`, or Maven has not copied it. Rebuild the project. |
| `.env` change has no effect | A `-Dprofile=...` in the IntelliJ run configuration or a `PROFILE` environment variable is overriding it. |
| `SLF4J: Failed to load class StaticLoggerBinder` | Harmless. Add `slf4j-simple` to `pom.xml` to silence it. |

Appium server output is written to `target/appium.log`. The framework starts its server at warning level to avoid logging credential-bearing requests; separately managed Appium servers should also be configured not to log those requests. The iOS login/logout locators have not yet been verified on a simulator.

## Known issues

**My Demo App crashes when tapping product 7 or later**

**Summary:** In the Sauce Labs My Demo App, the catalog opens normally and products 1 to 6 open their detail pages. Tapping the 7th product or any later one crashes the app.

**Environment**

- App: `mda-2.3.0-27.apk` (an older version behaves the same way)
- Emulator: Android 15 (API 35), Google APIs, arm64-v8a
- Reproduces with a manual tap, so Appium and this framework are not involved

**Error** (from `adb logcat`)

```
java.lang.ArrayIndexOutOfBoundsException: length=6; index=21
  at ProductCatalogFragment.lambda$setAdapter$0 (ProductCatalogFragment.java:156)
  at ProductsAdapter$1.onClick (ProductsAdapter.java:57)
```

**Analysis:** The click handler reads a 6-element array (matching the 6 products in the store) with an index well outside its bounds. The catalog appears to show more than 6 rows, and the handler does not cope with them. The cause has not been confirmed yet.

**Impact on this project:** None for the current tests. `ProductsPage.openFirstProduct()` taps the first product, which works. New tests should stay within the first 6 products (`instance(0)` to `instance(5)`).

## Roadmap

- [ ] Sharded CI runs: split test classes across Sauce Labs matrix jobs. In-JVM TestNG parallelism
- [ ] `CartPage` and an add-to-cart flow with cross-screen assertions (Cart flow)
- [ ] Publishing report on Github Pages (currenty used) or any other provider.


---

## Contributing

This is primarily a personal portfolio project, but suggestions and PRs demonstrating alternative testing approaches are welcome.

- Follow the coding standards in [.github/copilot-instructions.md](.github/copilot-instructions.md)
- Make sure to update or add tests as appropriate

---
## License

[MIT License](LICENSE)




# Copilot instructions

## Project overview

- This is a config-driven mobile test automation framework using **Appium 3**, **Java 21**, **TestNG**
  with **Page Object Model**.
- Build tool: Maven 3.9+. IDE: IntelliJ IDEA. CI: GitHub Actions (planned). JavaFaker 1.0.2 (test data), dotenv-java 3.2.0 (local settings)
- Appium Java client **10.1.1** (`io.appium:java-client`), Appium server 3 with UiAutomator2 / XCUITest
- One setting (`PROFILE`) switches the same tests between an Android emulator, an Android real device, an iOS simulator, and (planned) BrowserStack and Sauce Labs.
- Appium MCP (`appium-mcp`) is configured in IntelliJ as a development aid for inspecting elements, exploring the app.
  App under test: **Sauce Labs My Demo App**, kept in `apps/` in three builds:
    - `mda-2.3.0-27.apk`: Android (emulator and real device). Package `com.saucelabs.mydemoapp.android`.
    - `My Demo App.app/`: iOS simulator build.
    - `SauceLabs-Demo-App.ipa`: iOS real-device build.

## Architecture

- The project is currently organized under `src/test/java` and `src/test/resources`; keep new test framework code and profile resources in those locations unless the build is intentionally changed.
- Main areas: `pages/` for screen objects, `tests/` for TestNG tests and lifecycle, `utils/` for configuration, capabilities, drivers, and Appium server setup.

## Appium MCP rules
- Check whether an Appium server is already running with
  GET http://127.0.0.1:4723/status. If it is, use it. If not, start it
  with `appium` and stop it when exploration is finished.
- Device and capabilities: if the prompt specifies them, use those. If not,
  use the active profile in src/test/resources/config/. Never invent
  device values.
- Before creating a session, list sessions. If one exists, ask before
  deleting it.
- Delete the MCP session when exploration is finished.
- If an MCP call fails, report the error first and ask before using any
  other tool.
- Do not add helper scripts (Python, shell) to the repo, and never print
  .env values.

## Implementation conventions

- Keep tests focused on user-visible behavior. Put locators and screen interactions in page objects, not test methods.
- Keep page-object locators private and reuse the explicit-wait helpers in `pages/BasePage` (`click`, `getText`, and `isVisible`) rather than adding sleeps or duplicating wait logic.
- Extend `tests/BaseTest` for driver and server lifecycle. Do not redeclare its `driver` field or override its setup/teardown methods without a clear lifecycle need.
- Put device- and run-specific values in `src/test/resources/config/*.properties`, not in Java code. Use `cap.*` keys for Appium capabilities; `CapabilitiesFactory` handles capability typing and app paths.
- Use `ConfigReader` for profile selection, property access, and `${NAME}` environment/`.env` placeholders. Keep credentials and machine-specific values out of committed files; use `.env.example` for documenting required local settings.
- Follow the existing Java style: lowercase package names, descriptive class/method names, four-space indentation, and TestNG `@Test` methods with clear assertions.
- Keep changes consistent across relevant profiles and tests. Do not assume planned features (such as cloud providers or reporting) are already implemented.
  Page objects: define locators as `private static final By ANDROID_*` / `IOS_*`, choose one in the constructor with
  `isAndroid()`, expose `isDisplayed()`, and return the next page object from navigation methods.
  Prefer accessibility id / resource id, then UiAutomator or iOS class chain. Avoid XPath, `Thread.sleep`, and implicit waits.
- The driver is created per test class (`@BeforeClass`), so methods in a class share app state. Keep tests independent.
- `-Dcap.<name>=...` overrides only capabilities already present in the profile. Add new capabilities to the profile file.
- Cloud profiles: `execution.mode=cloud`, `server.url`, and credentials as `${ENV_VAR}` placeholders documented in `.env.example`.
- appium-mcp is a development aid only. Never add it to `pom.xml` or test code.


## Build and test

- Run the suite with `mvn test`; the default profile is `android-emulator`.
- Select a profile with `mvn test -Dprofile=<profile>` and a test class with `mvn test -Dtest=<TestClass>`.
- Device UI tests require a configured Appium 3 server/driver and a running target device or simulator. Android local runs also require the configured app and Android tooling; iOS runs require the corresponding Xcode simulator setup.
- For config or framework changes, run the narrowest relevant TestNG tests first, then the full suite when the required device environment is available.
- Appium server logs are written to `target/appium.log`.

## Repository hygiene

- Do not commit `.env`, credentials, generated `target/` output, or local IDE state.
- Update `README.md` when changing setup, profile behavior, or test-running instructions.

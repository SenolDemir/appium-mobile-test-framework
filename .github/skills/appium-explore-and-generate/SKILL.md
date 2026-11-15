---
name: appium-explore-and-generate
description: Explore a mobile app through Appium MCP on an Android emulator/device or an iOS simulator/device, then generate Page Objects and a TestNG test. Use when asked to explore an app screen, find locators, or create a mobile test from a scenario.
---

# Explore with Appium MCP and generate tests

## Inputs
- Scenario: what to test. Ask if missing.
- Platform: `android` or `ios`. If not stated, use the platform of the active profile in `src/test/resources/config/`; if that is unclear, ask once. Emulator, simulator and real device all follow the same steps. The platform decides the locator strategy, not the device type.

## Server and session rules
1. Use the capabilities from the MCP server's configured capabilities file, which is generated from the active profile. Never invent device names, UDIDs, versions or app paths.
2. Before creating a session, list sessions. If one exists, ask before deleting it.
3. One session at a time. To explore both platforms, finish one, close its session, then start the other.
4. Close the session when exploration is finished.
5. If an MCP call fails, retry that exact call once. If it fails again, stop, report the tool name, arguments and the full error, and ask before using any other tool.

## Exploration rules
1. On each new screen, get the page source once and generate locators from it before interacting.
2. One action per MCP call.
3. After an action, rely on the returned result. Read the page source again only when the screen changed and the result does not show it.
4. No screenshots unless an action fails or I ask for visual evidence.

## Locator strategy (first match wins)
| Priority | Android | iOS |
|---|---|---|
| 1 | accessibility id | accessibility id |
| 2 | resource-id (`AppiumBy.id`) | iOS class chain |
| 3 | `UiSelector` | iOS predicate string |
| last resort | XPath, with a comment explaining why | XPath, with a comment explaining why |

- Prefer stable attributes over index-only locators. If an index is unavoidable, say so in a comment.
- Never copy a locator from one platform to the other. Each platform gets its own.

## Generating code
Follow the project conventions in `.github/copilot-instructions.md`.
- Page objects go in `src/test/java/pages/`, tests in `src/test/java/tests/`.
- Keep both platforms in one page class: `ANDROID_<NAME>` and `IOS_<NAME>` constants, chosen with `isAndroid()` in the constructor, like `ProductsPage`.
- Only write a locator for a platform you actually explored. For the other platform, add the constant with a `// TODO: not explored yet` comment instead of guessing.
- Tests extend `BaseTest` and use only page objects: no locators, waits or sleeps.
- Do not add helper scripts to the repo and never print `.env` values.

## Finish with
- The files created or changed.
- Locators you are unsure about, or that rely on XPath or an index.
- What was explored on which platform.
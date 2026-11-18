README
- Node.js badge
- BrowserStack badge (from old README.md)
- SauceLabs badge (from old README.md)
- appium-mcp addition


## Known issues

### My Demo App crashes when tapping product 7 or later (Android)

**Summary:** In the Sauce Labs My Demo App for Android, the catalog opens normally and products 1 to 6 open their detail pages. Tapping the 7th product or any later one crashes the app.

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

**Not yet verified**

- Whether the crash also happens on Android 14 (API 34)
- Why the list shows more than 6 rows (duplicated entries, or a bug in this build)




### appium mcp test generation prompt

Start an Appium session and launch the app on the Android Emulator.
Navigate to the login page of app via the menu
Login to the app by using the credentials stored in .env file
Verify login is done successfully
Then logout from app by clicking logout in the menu.
Again verify the logout is done successfully.
After completing these steps, generate tests for the login and logout actions with related page objects, locators.
Verify the actions accordingly within test.
End the session.
Follow guidelines in copilot-instructions.md.
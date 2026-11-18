

# Maven Test Commands

Run commands from the repository root. Start the required emulator or simulator first. 
For local UI tests, the framework starts Appium automatically; 
configure any required credentials and device-specific values in `.env` or the profile properties.

Runs the TestNG suite in `testng.xml` using the selected profile. 
The profile defaults to `android-emulator` unless overridden by `PROFILE` or `.env`.


# if you use appium inspector run appium with following command:
`appium --allow-cors`

run all tests with default profile (android emulator):
`mvn test`

run all tests with android emulator profile:
`mvn test -Dprofile=android-emulator`

run all tests with ios simulator profile:
`mvn test -Dprofile=ios-simulator`

run all tests with android real device profile:
`mvn test -Dprofile=android-real`

run a specific test class
`mvn test -Dtest=PurchaseJourneyTest`

run a test class with a profile
`mvn test -Dprofile=ios-simulator -Dtest=PurchaseJourneyTestt`


Other available local profiles include `android-emulator` and `android-real`.

## Override a capability

Overrides a capability that is already defined in the selected profile, without editing the profile file.
`mvn test -Dprofile=android-emulator -Dcap.platformVersion=14`


# install / uninstall demo app on the emulator
`adb uninstall com.saucelabs.mydemoapp.android`
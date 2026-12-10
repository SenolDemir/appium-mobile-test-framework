

# Maven Test Commands

Run commands from the repository root. Start the required emulator or simulator first. 
For local UI tests, the framework starts Appium automatically; 
configure any required credentials and device-specific values in `.env` or the profile properties.

Runs the TestNG suite in `testng.xml` using the selected profile. 
The profile defaults to `android-emulator` unless overridden by `PROFILE` or `.env`.


### if you use appium inspector run appium with following command:
`appium --allow-cors`

## run all tests with default profile (android emulator):
`mvn test`


## run tests with android emulator profile:
`mvn test -Dprofile=android-emulator`

`mvn test -Dprofile=android-emulator -Dtest=PurchaseJourneyTest`

## run tests with ios simulator profile:
`mvn test -Dprofile=ios-simulator`
`mvn test -Dprofile=ios-simulator -Dtest=PurchaseJourneyTest`

## run a specific test class
`mvn test -Dtest=PurchaseJourneyTest`

## run a test class with a profile
`mvn test -Dprofile=ios-simulator -Dtest=PurchaseJourneyTestt`

##  ---------------- SAUCE LABS ------------------------

### run tests on Sauce Labs Emulator
`mvn test -Dprofile=saucelabs-android-emulator -Dtest=PurchaseJourneyTest`

`mvn test -Dprofile=saucelabs-android-emulator`

### run tests on Sauce Labs Real Device
`mvn test -Dprofile=saucelabs-android-real -Dtest=PurchaseJourneyTest`

### run tests on Sauce Labs iOS Simulator
`mvn test -Dprofile=saucelabs-ios-simulator -Dtest=PurchaseJourneyTest`


## ------------------ RUNNING TESTS WITH TESTNG GROUPS ------------------------

### Full regression (default, uses testng.xml from <properties>)
`mvn test -Dprofile=android-emulator`

### Smoke only
`mvn test -DsuiteXmlFile=testng-smoke.xml -Dprofile=android-emulator`

`mvn test -DsuiteXmlFile=testng-smoke.xml -Dprofile=saucelabs-android-emulator`

`mvn test -DsuiteXmlFile=testng-smoke.xml -Dprofile=ios-emulator`



## ------------ Override a capability -------------------------------------------

Overrides a capability that is already defined in the selected profile, without editing the profile file.  
`mvn test -Dprofile=android-emulator -Dcap.platformVersion=14`


# install / uninstall demo app on the emulator
`adb uninstall com.saucelabs.mydemoapp.android`
# MiCTS

[![Stars](https://img.shields.io/github/stars/parallelcc/MiCTS)](https://github.com/parallelcc/MiCTS) [![Downloads](https://img.shields.io/github/downloads/mbv06/MiCTS/total)](https://github.com/mbv06/MiCTS/releases) [![Release](https://img.shields.io/github/v/release/mbv06/MiCTS)](https://github.com/mbv06/MiCTS/releases/latest)  [![DeepWiki](https://img.shields.io/badge/DeepWiki-parallelcc%2FMiCTS-blue.svg?logo=data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAACwAAAAyCAYAAAAnWDnqAAAAAXNSR0IArs4c6QAAA05JREFUaEPtmUtyEzEQhtWTQyQLHNak2AB7ZnyXZMEjXMGeK/AIi+QuHrMnbChYY7MIh8g01fJoopFb0uhhEqqcbWTp06/uv1saEDv4O3n3dV60RfP947Mm9/SQc0ICFQgzfc4CYZoTPAswgSJCCUJUnAAoRHOAUOcATwbmVLWdGoH//PB8mnKqScAhsD0kYP3j/Yt5LPQe2KvcXmGvRHcDnpxfL2zOYJ1mFwrryWTz0advv1Ut4CJgf5uhDuDj5eUcAUoahrdY/56ebRWeraTjMt/00Sh3UDtjgHtQNHwcRGOC98BJEAEymycmYcWwOprTgcB6VZ5JK5TAJ+fXGLBm3FDAmn6oPPjR4rKCAoJCal2eAiQp2x0vxTPB3ALO2CRkwmDy5WohzBDwSEFKRwPbknEggCPB/imwrycgxX2NzoMCHhPkDwqYMr9tRcP5qNrMZHkVnOjRMWwLCcr8ohBVb1OMjxLwGCvjTikrsBOiA6fNyCrm8V1rP93iVPpwaE+gO0SsWmPiXB+jikdf6SizrT5qKasx5j8ABbHpFTx+vFXp9EnYQmLx02h1QTTrl6eDqxLnGjporxl3NL3agEvXdT0WmEost648sQOYAeJS9Q7bfUVoMGnjo4AZdUMQku50McDcMWcBPvr0SzbTAFDfvJqwLzgxwATnCgnp4wDl6Aa+Ax283gghmj+vj7feE2KBBRMW3FzOpLOADl0Isb5587h/U4gGvkt5v60Z1VLG8BhYjbzRwyQZemwAd6cCR5/XFWLYZRIMpX39AR0tjaGGiGzLVyhse5C9RKC6ai42ppWPKiBagOvaYk8lO7DajerabOZP46Lby5wKjw1HCRx7p9sVMOWGzb/vA1hwiWc6jm3MvQDTogQkiqIhJV0nBQBTU+3okKCFDy9WwferkHjtxib7t3xIUQtHxnIwtx4mpg26/HfwVNVDb4oI9RHmx5WGelRVlrtiw43zboCLaxv46AZeB3IlTkwouebTr1y2NjSpHz68WNFjHvupy3q8TFn3Hos2IAk4Ju5dCo8B3wP7VPr/FGaKiG+T+v+TQqIrOqMTL1VdWV1DdmcbO8KXBz6esmYWYKPwDL5b5FA1a0hwapHiom0r/cKaoqr+27/XcrS5UwSMbQAAAABJRU5ErkJggg==)](https://deepwiki.com/parallelcc/MiCTS)

English&nbsp;&nbsp;|&nbsp;&nbsp;[简体中文](/README_zh.md)&nbsp;&nbsp;|&nbsp;&nbsp;[Русский](/README_ru.md)&nbsp;&nbsp;|&nbsp;&nbsp;[Türkçe](/README_tr.md)&nbsp;&nbsp;|&nbsp;&nbsp;[فارسی](/README_fa.md)

Trigger Circle to Search on any Android 9–16 device

*This app only aims to trigger Circle to Search and cannot handle issues that may occur after triggering successfully*

## About this fork

This is a fork of [parallelcc/MiCTS](https://github.com/parallelcc/MiCTS). It makes MiCTS work reliably **without root** on phones where the original only shows "Trigger failed!". It is developed and tested on OnePlus phones with ColorOS for China (Android 17).

What it adds to the original:

- **Restores the assistant service.** ColorOS for China can leave Google's assistant service unset, and then nothing triggers. MiCTS sets it up again by itself. It needs a permission granted over adb, see [how to grant it](#prompt-assistant-service-is-not-set-up)
- **Shows what is wrong and helps to fix it.** A status line in the settings shows what is missing, and "Fix" leads to the right system screen. The first launch does the same if Google is not the default assistant yet
- **Triggers by holding Home without root.** Works reliably with button navigation on ColorOS, and experimentally with gestures, see [the setup](#circle-to-search-by-holding-home-without-root)
- **Captures the right screen.** The Quick Settings tile waits until the shade has closed, and a launch with a delay no longer captures a black screen
- **Keeps working after Circle to Search is minimized.** Google can leave its old session open and ignore new launches, so MiCTS closes that session first

The LSPosed (root) features are the same as in the original.

Download: [latest release](https://github.com/mbv06/MiCTS/releases/latest). It is signed with a different key, so uninstall the original MiCTS first.

## How to Use

1. Install the latest version of [Google](https://play.google.com/store/apps/details?id=com.google.android.googlequicksearchbox), enable auto-start, disable background restrictions, and set Google as the default assistant app


2. Install and launch MiCTS
   - If you're lucky, Circle to Search will be triggered directly without root when launching MiCTS
   - If nothing happened, most likely it's because Google disabled Circle to Search for your device (you can confirm by checking the message `Omni invocation failed: not enabled` in Logcat). Try the following **with root**:
     - Activate the module in LSPosed, enable `Device spoof for Google` in the [MiCTS settings](#how-to-enter-settings), and force restart Google
     - If it still doesn't work, then change `com.google.android.apps.search.omnient.device` flag `45631784` to true using [GMS-Flags](https://github.com/polodarb/GMS-Flags)


3. Set up the trigger method
   - Launching MiCTS will trigger, so you can use other apps like Quick Ball, Xposed Edge, ShortX, etc., set launching MiCTS as the action to customize the trigger method
   - MiCTS provides a trigger tile, so you can add it to the Quick Settings panel and trigger by clicking it
   - Without root, MiCTS can trigger Circle to Search by holding Home: it works reliably with button navigation, and experimentally through Breeno Touch with gesture navigation on ColorOS. See [Circle to Search by holding Home without root](#circle-to-search-by-holding-home-without-root)
   - For Xiaomi devices, MiCTS has built-in support for `Trigger by long press gesture handle` and `Trigger by long press home button`, which can be enabled in the MiCTS settings (need to activate the module and restart the phone after installing MiCTS)
   - For Samsung devices running Android 13 and above, you can download and install "Routines+" from the [Galaxy Store](https://galaxystore.samsung.com/detail/com.samsung.android.app.routineplus) or [Good Lock](https://galaxystore.samsung.com/detail/com.samsung.android.goodlock). Then, go to Settings > Modes and Routines to create routines that launch MiCTS by Button action such as long-pressing the power button.
   

## Settings

### How to enter Settings
- Long press the MiCTS app icon to show the Settings option, then click to enter
- From the Modules page in LSPosed, click MiCTS, then click the settings icon to enter
- Long press the Quick Settings panel tile to enter

### App Settings
- Status: Whether the system has set up the assistant service, whether MiCTS may set it up itself, and whether the assistant may access the screen (without it Google refuses Circle to Search). Tap "i" for details; its "Assistant settings" button opens the assistant choice and screen access. A "Fix" button shows up when the service is missing and the permission is granted
- Circle to Search on hold: Triggers Circle to Search by holding Home (the gesture guide bar with gesture navigation), off by default. Below the switch: a note for the current navigation mode and checks for the accessibility service, auto launch, the guide bar and Breeno Touch. "Fix" switches Breeno Touch itself (with WRITE_SECURE_SETTINGS granted) or opens the right settings screen. See [Circle to Search by holding Home without root](#circle-to-search-by-holding-home-without-root)
- Default trigger delay: The delay when triggering by launching MiCTS. Best left at 0 ms (the default): Circle to Search then starts before the launcher's opening animation. A short delay can capture that animation
- Tile trigger delay: The delay when triggering by the Quick Settings panel tile. It is counted from the moment the shade has closed, so 0 ms (the default) is usually enough. Increase it only if the shade still gets captured
- Async trigger: Can be left off. Tile launches and launches with a delay don't block the screen anyway, and at 0 ms it makes no difference

### Module Settings
Need to activate the module in LSPosed
- System trigger service: The system service used by triggering. Only the services supported will be shown. Need to add System Framework to the scope in LSPosed
   - VIS: Supports on Android 9-16. Need to set Google as the default assistant app and the screen edge will flash when triggering for some devices. If the module is not activated, only this service will be used
   - CSHelper: Supports on Android 14 QPR3 and above. Don’t need to set Google as the default assistant app and the screen edge will not flash when triggering
   - CSService: Supports on Android 15 and above. A dedicated service for Circle to Search, same effect as CSHelper


- Trigger by long press gesture handle: Only supports on Xiaomi devices. Need to add System Launcher/POCO Launcher to the scope in LSPosed


- Trigger by long press home button: Only supports on Xiaomi devices. Need to add System Framework to the scope in LSPosed


- Device spoof for Google: Need to add Google to the scope in LSPosed
   - Manufacturer: Modify the `ro.product.manufacturer` value that Google reads
   - Brand: Modify the `ro.product.brand` value that Google reads
   - Model: Modify the `ro.product.model` value that Google reads
   - Device: Modify the `ro.product.device` value that Google reads

## FAQ

### Prompt "Trigger failed!"

Most likely because Google is not set as the default assistant, check it

### Prompt "Assistant service is not set up"

Google is the default assistant, but the system did not connect its service, as happens on ColorOS CN after a reboot. MiCTS can bring the service back itself once it gets a permission over adb:

```
adb shell pm grant com.parallelc.micts android.permission.WRITE_SECURE_SETTINGS
```

ColorOS CN rejects this command. There, run this command twice in a row; on a first install `-g` does not grant this permission, only on an update:

```
adb install -r -g MiCTS.apk
```

ColorOS CN drops this permission when MiCTS is updated to a new version, so install updates with the same `adb install -r -g MiCTS.apk` (once, since the app is already installed)

The "Status" line in the MiCTS settings shows the current state

### Circle to Search by holding Home without root

On ColorOS, holding Home does not call the default assistant, so MiCTS notices the hold itself through its accessibility service. The service reads nothing on the screen.

- **Button navigation** works reliably: holding Home opens Circle to Search right away, and a short press still goes home
- **Gesture navigation** is experimental and may be unreliable. ColorOS hands a hold on the gesture guide bar only to Breeno Touch, so MiCTS waits for it, closes it and opens Circle to Search: Breeno's animation shows first and Circle to Search follows a few seconds later. It works only where Breeno Touch opens: on the home screen, for example, Breeno Touch does not start, so neither does Circle to Search. If Google has not been used for a while, the first try may show nothing; try again

What it needs:

1. Turn on "Circle to Search on hold" in the MiCTS settings
2. Turn on the "Hold Home for Circle to Search" service: Settings → Accessibility → Downloaded apps. If Android refuses and mentions restricted settings, allow them on the MiCTS app info page (⋮ menu), or turn the service on over adb (below)
3. Button navigation on ColorOS:
   - allow MiCTS to auto launch: Settings → Apps → Auto launch. Without it ColorOS does not tell MiCTS about the hold while it is in the background
   - turn off "Press and hold the Home button to use Breeno Touch" (Settings → System navigation), or Breeno opens along with Circle to Search
4. Gesture navigation on ColorOS (Settings → System navigation):
   - turn off "Hide gesture guide bar"
   - turn on "Touch and hold the gesture guide bar to use Breeno Touch"

The MiCTS settings show below the switch what is still missing, and "Fix" leads to the next step.

The service and Breeno Touch can be set up from a computer over adb. Auto launch and the guide bar can only be changed in the ColorOS settings. The commands work in PowerShell and Linux/macOS terminals.

Turn on the service (accessibility services already on stay on):

```
adb shell 'c=com.parallelc.micts/com.parallelc.micts.HomeHoldService; v=$(settings get secure enabled_accessibility_services); case "$v" in *"$c"*) ;; ""|null) settings put secure enabled_accessibility_services "$c" ;; *) settings put secure enabled_accessibility_services "$v:$c" ;; esac; settings put secure accessibility_enabled 1'
```

Button navigation: holding Home no longer opens Breeno Touch:

```
adb shell settings put secure oplus_home_button_wake_up_ocr_enable 0
```

Gesture navigation: holding the guide bar opens Breeno Touch, which MiCTS replaces:

```
adb shell settings put secure oplus_home_handle_wake_up_ocr_enable 1
```

The "Circle to Search on hold" switch itself can only be turned on in MiCTS

### Google assistant appears instead of Circle to Search

Ensure that Google is the latest version

### Sometimes it doesn't trigger successfully, and the interface appears only after opening Google

This is likely due to the tombstone mechanism. Check if your device has related settings and add Google to the whitelist, such as selecting "No restrictions" in battery saver

This issue should not occur when the `System trigger service` is set to `CSHelper` in the Module Settings

### "Visit" and links in Circle to Search open nothing

This happens on ColorOS when Samsung Internet is the default browser. Google opens web links in a browser tab, and once Samsung Internet has been swiped away from recent apps, ColorOS does not let Google start it, so the link silently does nothing. Allowing the browser to auto launch does not help. Choose another default browser, such as Chrome or Vivaldi, or do not swipe Samsung Internet away. If the browser is running again, open Circle to Search anew

## Translation Contributing

You can contribute translation through [Crowdin](https://crowdin.com/project/micts)

If you need to contribute a new language, please submit an issue first

## Star History

<a href="https://star-history.com/#parallelcc/micts&Date">
 <picture>
   <source media="(prefers-color-scheme: dark)" srcset="https://api.star-history.com/svg?repos=parallelcc/micts&type=Date&theme=dark" />
   <source media="(prefers-color-scheme: light)" srcset="https://api.star-history.com/svg?repos=parallelcc/micts&type=Date" />
   <img alt="Star History Chart" src="https://api.star-history.com/svg?repos=parallelcc/micts&type=Date" />
 </picture>
</a>

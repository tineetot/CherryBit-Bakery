# Cherry Bit Bakery

A cute pixel-art cake maker for Android. Pick a sponge, frosting and topping, watch the cake change on screen, name it, and save it.

Built with Java and XML in Android Studio as an Android Development (AppDev) course project.

<p align="center">
  <img src="assets/cherrybit-poster.png" 
       alt="cherrybit bakery Android Application Showcase"
       width="100%">
</p>

## Features

- **Bottom navigation** between three screens: Home, Create and My Cakes
- **Cake lab:** choose a sponge, frosting and topping; the pixel cake updates instantly from stacked image layers
- **Explicit intent:** "Preview Cake" opens a separate preview screen and passes the cake name to it
- **Implicit intent:** "Find Recipes" opens a cherry cake recipe search in the browser
- **Save Cake:** stores the cake and shows it in My Cakes (saved cakes last until the app is closed)
- **Debugging:** `Log` messages for button taps, saves and the data received by the preview screen

## Android concepts demonstrated

| Concept | Where it is used |
|---|---|
| Fragments | `HomeFragment`, `CreateFragment` and `SavedFragment`, loaded inside `MainActivity` |
| Explicit Intent | `CreateFragment` to `CakePreview`, sending the cake name as an extra |
| Implicit Intent | `ACTION_VIEW` opens a web search for a recipe |
| Navigation | `BottomNavigationView` with `bottom_navbar.xml` |
| Debugging | Logcat tags `CreateFragment` and `CakePreview` |
| APK generation | Debug APK built from Android Studio |

## Project structure

```
app/src/main/
├── java/com/example/borres_simulation2/
│   ├── MainActivity.java      # bottom navigation and fragment switching
│   ├── HomeFragment.java
│   ├── CreateFragment.java    # cake choices, explicit and implicit intents
│   ├── SavedFragment.java
│   ├── CakeStore.java         # in-memory list of saved cakes
│   └── CakePreview.java       # preview screen opened by the explicit intent
└── res/
    ├── layout/                # activity and fragment layouts
    ├── drawable/              # pixel-art cake layers, icons, button styles
    ├── font/                  # Pixelify Sans and Nunito
    └── menu/bottom_navbar.xml
```

## How the cake changes

The cake is three transparent images stacked in one frame (sponge, frosting, topping). Tapping an option swaps the image on its layer and highlights the chosen button. Choosing "None" for the topping clears the topping layer.

## Run it

1. Clone the repository.
2. Open it in Android Studio and let Gradle sync.
3. Choose an emulator or a connected phone, then press **Run**.

## Build the APK

1. In Android Studio, choose **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
2. Click **locate** in the notification.
3. The file is in `app/build/outputs/apk/debug/app-debug.apk`. Copy it to a phone and open it to install.

## Limitations

- Saved cakes are kept in memory only, so they disappear when the app is fully closed.
- Cake choices reset when you switch tabs.
- The debug APK is meant for testing, not store release.

## Credits

- Fonts: [Pixelify Sans](https://fonts.google.com/specimen/Pixelify+Sans) and [Nunito](https://fonts.google.com/specimen/Nunito) from Google Fonts

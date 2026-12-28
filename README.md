# Shopping Cart (CSC 4802 Android Application Development)

Kotlin + XML app: product catalog, cart badge, cart screen, quantity dialog.

## Run
1. Android Studio > Open > select the `ShoppingCart` folder.
2. Wait for Gradle sync (Gradle JDK 17 or 21).
3. Run on an emulator or phone (Android 7.0+).

## Structure
- `CartManager.kt` - singleton cart state, saved in SharedPreferences
- `MainActivity.kt` / `ProductAdapter.kt` - catalog
- `CartActivity.kt` / `CartAdapter.kt` - cart and quantity dialog
- `BaseActivity.kt` - shared toolbar and badge

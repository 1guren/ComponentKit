# Part B: Dynamic Color

## Description
Implemented dynamic color support for ComponentKit.

## Files
- Theme.kt: Handles dynamic light and dark color schemes.
- MainActivity.kt: Stores the dynamic color switch state using rememberSaveable.

## Implementation
The application checks whether the device runs Android 12 (API 31) or newer.

When dynamic color is enabled, the application uses:
- dynamicLightColorScheme()
- dynamicDarkColorScheme()

When dynamic color is disabled or unsupported, the application uses the custom ComponentKit color schemes.

## State Management
The dynamic color setting is managed in MainActivity and passed to AppTheme through the dynamicColor parameter.

# Part C: Reusable Components

## Description
Created four reusable Jetpack Compose components using Material Design 3.

## Components

### 1. KitButton.kt
Provides three button styles:
- Filled
- Tonal
- Outlined

Supports text, click callbacks, optional leading icons, modifiers, and enabled states.

### 2. KitTextField.kt
Provides a reusable text input with:
- Customizable label
- Optional leading icon
- Error message support
- External state management

### 3. StatusChip.kt
Displays three status options:
- Pending
- Active
- Done

Uses MaterialTheme color roles for its background and content colors.

### 4. KitCard.kt
Provides an expandable card with:
- Title and subtitle
- Optional trailing content
- Expandable details
- External expansion state

## Component Design Rules

All four components follow these requirements:
- Accept modifier: Modifier = Modifier.
- Apply styling through MaterialTheme.
- Remain stateless.
- Receive values and report changes through callbacks.

## Previews

ThemePreviews.kt provides light and dark previews for the reusable components.

## Result
The four components are ready for reuse across different screens without changing their original implementations.

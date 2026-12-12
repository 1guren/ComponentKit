# Part E: Component Showcase Screen

## Description
Assembled the reusable components into one interactive showcase screen.

## File
ComponentShowcaseScreen.kt

## Implemented Features

### 1. Dynamic Color Switch
Allows users to enable or disable dynamic color on supported Android devices.

### 2. KitTextField
Accepts the user's name and displays an error when the input exceeds 20 characters.

### 3. Status Controls
The Next Status button cycles through:
- Pending
- Active
- Done

The Reset button returns the status to Pending.

### 4. KitCard
Displays an expandable card with additional details.

### 5. StatusChip
Displays the current status beside the expandable card title.

### 6. State Management
Uses rememberSaveable to manage:
- Name
- Card expansion state
- Current status
- Search query

## MainActivity Integration

MainActivity manages the dynamic color state and passes it to AppTheme and ComponentShowcaseScreen.

## Result
The showcase screen brings together the custom theme, reusable components, state management, and animations in one application.

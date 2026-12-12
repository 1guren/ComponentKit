# Part D: Animations

## Description
Added animations to the reusable components using Jetpack Compose animation APIs.

## 1. StatusChip.kt

Implemented animateColorAsState() to smoothly transition the chip background color whenever its status changes.

Supported statuses:
- Pending
- Active
- Done

## 2. KitCard.kt

Implemented the following animations:

### animateFloatAsState()
Rotates the expansion arrow between 0 and 180 degrees.

### AnimatedVisibility
Controls the appearance and disappearance of the card details.

### expandVertically()
Animates the card details when expanding.

### fadeIn()
Gradually displays the card details.

### shrinkVertically()
Animates the card details when collapsing.

### fadeOut()
Gradually hides the card details.

## Result
The status chip transitions smoothly between colors. The expandable card displays animated details and a rotating arrow.

## Implementation
The animation states follow the expanded and status values supplied by the parent screen.


package com.example.componentkit.ui

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

import com.example.componentkit.ui.components.*
import com.example.componentkit.ui.theme.AppTheme

@Preview(
    name = "Light",
    showBackground = true
)
@Preview(
    name = "Dark",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true
)
annotation class ThemePreviews


// KIT BUTTON

@ThemePreviews
@Composable
private fun KitButtonPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                KitButton("Filled", onClick = {})

                KitButton(
                    "Tonal",
                    onClick = {},
                    style = KitButtonStyle.Tonal
                )

                KitButton(
                    "Outlined",
                    onClick = {},
                    style = KitButtonStyle.Outlined
                )
            }
        }
    }
}


// KIT TEXT FIELD NORMAL

@ThemePreviews
@Composable
private fun KitTextFieldNormalPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitTextField(
                value = "Juan",
                onValueChange = {},
                label = "Your name",
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}


// KIT TEXT FIELD ERROR

@ThemePreviews
@Composable
private fun KitTextFieldErrorPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitTextField(
                value = "Juan",
                onValueChange = {},
                label = "Your name",
                errorMessage = "Maximum 20 characters",
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}


// STATUS CHIP

@ThemePreviews
@Composable
private fun StatusChipPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatusChip(Status.Pending)
                StatusChip(Status.Active)
                StatusChip(Status.Done)
            }
        }
    }
}


// KIT CARD COLLAPSED

@ThemePreviews
@Composable
private fun KitCardCollapsedPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitCard(
                title = "Lab 2-D",
                subtitle = "Tap to see details",
                expanded = false,
                onExpandedChange = {},
                modifier = Modifier.padding(16.dp)
            ) {
                Text("Hello, student!")
            }
        }
    }
}


// KIT CARD EXPANDED

@ThemePreviews
@Composable
private fun KitCardExpandedPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            KitCard(
                title = "Lab 2-D",
                subtitle = "Tap to see details",
                expanded = true,
                onExpandedChange = {},
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    "Hello! This card reads only from MaterialTheme."
                )
            }
        }
    }
}


// KIT SEARCH BAR

@ThemePreviews
@Composable
private fun KitSearchBarPreview() {
    AppTheme(dynamicColor = false) {

        var searchQuery by remember {
            mutableStateOf("")
        }

        Surface {
            KitSearchBar(
                value = searchQuery,
                onValueChange = {
                    searchQuery = it
                },
                modifier = Modifier.padding(16.dp),
                placeholder = "Search components..."
            )
        }
    }
}

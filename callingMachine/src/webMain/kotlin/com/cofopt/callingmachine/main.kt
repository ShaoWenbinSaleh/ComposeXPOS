package com.cofopt.callingmachine

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.FontFamily
import composexpos.callingmachine.generated.resources.Res
import composexpos.callingmachine.generated.resources.noto_sans_sc_regular
import org.jetbrains.compose.resources.Font
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport

@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    ComposeViewport {
        val font = FontFamily(Font(Res.font.noto_sans_sc_regular))
        MaterialTheme(typography = Typography(bodyLarge = Typography().bodyLarge.copy(fontFamily = font))) {
            WebCallingMachineApp()
        }
    }
}

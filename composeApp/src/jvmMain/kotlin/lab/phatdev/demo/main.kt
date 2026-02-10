package lab.phatdev.demo

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "demo",
        state = WindowState(
            width = 400.dp,
            height = 700.dp
        )
    ) {
        App()
    }
}
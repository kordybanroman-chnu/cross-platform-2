package kordyban.crossplatform2

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import kordyban.crossplatform2.di.appModule
import org.koin.core.context.startKoin

fun main() = application {
    startKoin {
        modules(appModule)
    }
    Window(
        onCloseRequest = ::exitApplication,
        title = "Crossplatform2",
    ) {
        App()
    }
}
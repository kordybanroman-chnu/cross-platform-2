package kordyban.crossplatform2

import android.content.res.Resources
import android.os.Build
import co.touchlab.kermit.Logger
import java.util.Locale
import java.util.TimeZone

private val logger = Logger.withTag("SystemInfo.Android")

actual fun getSystemInfo(): SystemInfo {
    logger.i { "Collecting Android system info" }

    val displayMetrics = Resources.getSystem().displayMetrics
    val config = Resources.getSystem().configuration

    val info = SystemInfo(
        platformName = "Android",
        sections = listOf(
            SystemInfoSection(
                title = "Пристрій",
                entries = listOf(
                    "Виробник" to Build.MANUFACTURER,
                    "Модель" to Build.MODEL,
                    "Бренд" to Build.BRAND,
                )
            ),
            SystemInfoSection(
                title = "Операційна система",
                entries = listOf(
                    "Версія Android" to Build.VERSION.RELEASE,
                    "Рівень API" to Build.VERSION.SDK_INT.toString(),
                )
            ),
            SystemInfoSection(
                title = "Екран",
                entries = listOf(
                    "Ширина (DP)" to "${config.screenWidthDp} dp",
                    "Висота (DP)" to "${config.screenHeightDp} dp",
                    "Щільність пікселів" to "${displayMetrics.density}x (${displayMetrics.densityDpi} dpi)",
                )
            ),
            SystemInfoSection(
                title = "Система",
                entries = listOf(
                    "Мова" to Locale.getDefault().displayName,
                    "Часовий пояс" to TimeZone.getDefault().id,
                )
            ),
        )
    )

    logger.d { "Android system info collected: ${info.sections.size} sections" }
    return info
}

actual fun currentIsoTimestamp(): String = java.time.Instant.now().toString()

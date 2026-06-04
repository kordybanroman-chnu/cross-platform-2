package kordyban.crossplatform2

import co.touchlab.kermit.Logger
import web.device.devicePixelRatio
import web.navigator.navigator
import web.screen.screen
import web.window.window

private val logger = Logger.withTag("SystemInfo.JS")

actual fun getSystemInfo(): SystemInfo {
  logger.i { "Collecting JS (Browser) system info" }

  val userAgent = navigator.userAgent
  val browserName = detectBrowserName(userAgent)
  val browserVersion = detectBrowserVersion(userAgent, browserName)

  val currentScreen = screen
  val cookiesEnabled = navigator.cookieEnabled

  val info = SystemInfo(
    platformName = "JS (Browser)",
    sections = listOf(
      SystemInfoSection(
        title = "Браузер",
        entries = listOf(
          "User Agent" to userAgent,
          "Браузер" to browserName,
          "Версія" to browserVersion,
        )
      ),
      SystemInfoSection(
        title = "Екран",
        entries = listOf(
          "Ширина вікна" to "${window.innerWidth} px",
          "Висота вікна" to "${window.innerHeight} px",
          "Роздільна здатність монітора" to "${currentScreen.width} × ${currentScreen.height} px",
          "Pixel Ratio" to "${devicePixelRatio}x",
        )
      ),
      SystemInfoSection(
        title = "Локалізація",
        entries = listOf(
          "Мова браузера" to navigator.language,
        )
      ),
      SystemInfoSection(
        title = "Оточення",
        entries = listOf(
          "Cookies дозволені" to if (cookiesEnabled) "Так" else "Ні",
          "Поточний URL" to window.location.href,
        )
      ),
    )
  )

  logger.d { "JS system info collected: browser=$browserName $browserVersion" }
  return info
}

private fun detectBrowserName(userAgent: String): String {
  val browsers = listOf("Edg", "OPR", "Chrome", "Firefox", "Safari")
  return browsers.firstOrNull { userAgent.contains(it, ignoreCase = true) }
    ?.let { if (it == "Edg") "Edge" else if (it == "OPR") "Opera" else it }
    ?: "Unknown"
}

private fun detectBrowserVersion(userAgent: String, browserName: String): String {
  val token = when (browserName) {
    "Edge" -> "Edg/"
    "Opera" -> "OPR/"
    "Chrome" -> "Chrome/"
    "Firefox" -> "Firefox/"
    "Safari" -> "Version/"
    else -> return "Unknown"
  }
  val idx = userAgent.indexOf(token)
  if (idx == -1) return "Unknown"
  return userAgent.substring(idx + token.length).substringBefore(" ").substringBefore(";")
}

actual fun currentIsoTimestamp(): String = js("new Date().toISOString()") as String

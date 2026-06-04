package kordyban.crossplatform2

import co.touchlab.kermit.Logger

private val logger = Logger.withTag("SystemInfo.WasmJS")

@JsFun("() => navigator.userAgent")
private external fun jsUserAgent(): String

@JsFun("() => navigator.language")
private external fun jsLanguage(): String

@JsFun("() => window.innerWidth")
private external fun jsInnerWidth(): Int

@JsFun("() => window.innerHeight")
private external fun jsInnerHeight(): Int

@JsFun("() => screen.width")
private external fun jsScreenWidth(): Int

@JsFun("() => screen.height")
private external fun jsScreenHeight(): Int

@JsFun("() => window.devicePixelRatio")
private external fun jsPixelRatio(): Double

@JsFun("() => navigator.cookieEnabled")
private external fun jsCookiesEnabled(): Boolean

@JsFun("() => window.location.href")
private external fun jsCurrentUrl(): String

actual fun getSystemInfo(): SystemInfo {
  logger.i { "Collecting WasmJS system info" }

  val userAgent = jsUserAgent()
  val browserName = detectBrowserName(userAgent)
  val browserVersion = detectBrowserVersion(userAgent, browserName)

  val info = SystemInfo(
    platformName = "WasmJS (Browser)",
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
          "Ширина вікна" to "${jsInnerWidth()} px",
          "Висота вікна" to "${jsInnerHeight()} px",
          "Роздільна здатність монітора" to "${jsScreenWidth()} × ${jsScreenHeight()} px",
          "Pixel Ratio" to "${jsPixelRatio()}x",
        )
      ),
      SystemInfoSection(
        title = "Локалізація",
        entries = listOf(
          "Мова браузера" to jsLanguage(),
        )
      ),
      SystemInfoSection(
        title = "Оточення",
        entries = listOf(
          "Cookies дозволені" to if (jsCookiesEnabled()) "Так" else "Ні",
          "Поточний URL" to jsCurrentUrl(),
        )
      ),
    )
  )

  logger.d { "WasmJS system info collected: browser=$browserName $browserVersion" }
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

@JsFun("() => new Date().toISOString()")
private external fun jsIsoTimestamp(): String

actual fun currentIsoTimestamp(): String = jsIsoTimestamp()

package kordyban.crossplatform2

import co.touchlab.kermit.Logger

private val logger = Logger.withTag("SystemInfo.JVM")

actual fun getSystemInfo(): SystemInfo {
  logger.i { "Collecting JVM system info" }

  val runtime = Runtime.getRuntime()
  val totalMemoryMb = runtime.totalMemory() / 1024 / 1024
  val freeMemoryMb = runtime.freeMemory() / 1024 / 1024
  val usedMemoryMb = totalMemoryMb - freeMemoryMb

  val info = SystemInfo(
    platformName = "JVM (Desktop)",
    sections = listOf(
      SystemInfoSection(
        title = "Операційна система",
        entries = listOf(
          "Назва" to (System.getProperty("os.name") ?: "N/A"),
          "Версія" to (System.getProperty("os.version") ?: "N/A"),
          "Архітектура" to (System.getProperty("os.arch") ?: "N/A"),
        )
      ),
      SystemInfoSection(
        title = "Java / JRE",
        entries = listOf(
          "Версія JRE" to (System.getProperty("java.version") ?: "N/A"),
          "Вендор" to (System.getProperty("java.vendor") ?: "N/A"),
        )
      ),
      SystemInfoSection(
        title = "Користувач",
        entries = listOf(
          "Ім'я користувача" to (System.getProperty("user.name") ?: "N/A"),
          "Домашня директорія" to (System.getProperty("user.home") ?: "N/A"),
        )
      ),
      SystemInfoSection(
        title = "Залізо",
        entries = listOf(
          "Кількість ядер CPU" to runtime.availableProcessors().toString(),
          "Всього пам'яті" to "$totalMemoryMb MB",
          "Використано пам'яті" to "$usedMemoryMb MB",
          "Вільна пам'ять" to "$freeMemoryMb MB",
        )
      ),
    )
  )

  logger.d { "JVM system info collected: ${info.sections.size} sections" }
  return info
}

actual fun currentIsoTimestamp(): String = java.time.Instant.now().toString()

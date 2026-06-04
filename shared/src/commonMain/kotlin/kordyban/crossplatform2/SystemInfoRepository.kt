package kordyban.crossplatform2

import com.russhwolf.settings.Settings

class SystemInfoRepository {
  private val settings = Settings()

  fun getSystemInfo(): SystemInfo {
    return kordyban.crossplatform2.getSystemInfo()
  }

  fun recordAppOpen() {
    val count = settings.getInt("open_count", 0) + 1
    settings.putInt("open_count", count)
    settings.putString("last_opened", currentIsoTimestamp())
  }

  fun getOpenCount(): Int = settings.getInt("open_count", 0)

  fun getLastOpened(): String = settings.getString("last_opened", "Ніколи")
}

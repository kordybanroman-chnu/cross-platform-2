package kordyban.crossplatform2

data class SystemInfo(
  val platformName: String,
  val sections: List<SystemInfoSection>
)

data class SystemInfoSection(
  val title: String,
  val entries: List<Pair<String, String>>
)

expect fun getSystemInfo(): SystemInfo

expect fun currentIsoTimestamp(): String

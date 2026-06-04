package kordyban.crossplatform2

import androidx.lifecycle.ViewModel
import co.touchlab.kermit.Logger
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

private val logger = Logger.withTag("AboutViewModel")

class AboutViewModel(
  private val repository: SystemInfoRepository
) : ViewModel() {

  private val _systemInfo = MutableStateFlow(loadSystemInfo())
  val systemInfo: StateFlow<SystemInfo> = _systemInfo.asStateFlow()

  private val _openCount = MutableStateFlow(repository.getOpenCount())
  val openCount: StateFlow<Int> = _openCount.asStateFlow()

  private val _lastOpened = MutableStateFlow(repository.getLastOpened())
  val lastOpened: StateFlow<String> = _lastOpened.asStateFlow()

  init {
    repository.recordAppOpen()
    _openCount.value = repository.getOpenCount()
    _lastOpened.value = repository.getLastOpened()
  }

  private fun loadSystemInfo(): SystemInfo {
    logger.i { "Loading system info" }
    return repository.getSystemInfo().also {
      logger.d { "System info loaded: ${it.platformName}, ${it.sections.size} sections" }
    }
  }
}

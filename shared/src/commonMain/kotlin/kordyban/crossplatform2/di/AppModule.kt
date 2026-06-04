package kordyban.crossplatform2.di

import kordyban.crossplatform2.AboutViewModel
import kordyban.crossplatform2.SystemInfoRepository
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
  single { SystemInfoRepository() }
  viewModel { AboutViewModel(get()) }
}

package kordyban.crossplatform2.di

import kordyban.crossplatform2.AboutViewModel
import kordyban.crossplatform2.createSqlDriver
import kordyban.crossplatform2.ReminderRepository
import kordyban.crossplatform2.RemindersViewModel
import kordyban.crossplatform2.SystemInfoRepository
import kordyban.crossplatform2.db.DbDataSource
import kordyban.crossplatform2.db.LocalDataSource
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
  single { SystemInfoRepository() }
  single<LocalDataSource> { DbDataSource(createSqlDriver()) }
  single { ReminderRepository(get()) }
  viewModel { AboutViewModel(get()) }
  viewModel { RemindersViewModel(get()) }
}

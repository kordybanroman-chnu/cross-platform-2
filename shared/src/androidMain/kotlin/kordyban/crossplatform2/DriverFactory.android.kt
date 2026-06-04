package kordyban.crossplatform2

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver

actual fun isDatabaseSupported(): Boolean = true

actual fun createSqlDriver(): SqlDriver {
  return AndroidSqliteDriver(AppDatabase.Schema, appContext, "reminders.db")
}

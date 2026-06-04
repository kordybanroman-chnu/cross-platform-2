package kordyban.crossplatform2

import app.cash.sqldelight.db.SqlDriver

actual fun isDatabaseSupported(): Boolean = false

actual fun createSqlDriver(): SqlDriver {
  throw UnsupportedOperationException("SQLDelight not supported on WasmJS target")
}

package kordyban.crossplatform2

import app.cash.sqldelight.db.SqlDriver

expect fun createSqlDriver(): SqlDriver

expect fun isDatabaseSupported(): Boolean

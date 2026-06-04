package kordyban.crossplatform2

import app.cash.sqldelight.Query
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.JdbcDriver
import java.sql.Connection
import java.sql.DriverManager

actual fun isDatabaseSupported(): Boolean = true

actual fun createSqlDriver(): SqlDriver {
  val driver = object : JdbcDriver() {
    override fun getConnection(): Connection {
      return DriverManager.getConnection("jdbc:sqlite:reminders.db")
    }

    override fun closeConnection(connection: Connection) {
      connection.close()
    }

    override fun addListener(vararg queryKeys: String, listener: Query.Listener) {}
    override fun removeListener(vararg queryKeys: String, listener: Query.Listener) {}
    override fun notifyListeners(vararg queryKeys: String) {}
  }
  AppDatabase.Schema.create(driver)
  return driver
}

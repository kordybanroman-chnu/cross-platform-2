package kordyban.crossplatform2.db

import app.cash.sqldelight.db.SqlDriver
import kordyban.crossplatform2.AppDatabase
import kordyban.crossplatform2.Task

class DbDataSource(driver: SqlDriver) : LocalDataSource {
  private val database = AppDatabase(driver)
  private val queries = database.tasksQueries

  override fun getAll(): List<Task> = queries.selectAll().executeAsList()

  override fun insert(title: String, createdAt: String) {
    queries.insert(task_desc = title, created_at = createdAt)
  }

  override fun markCompleted(id: Long) {
    queries.markCompleted(id)
  }

  override fun markPending(id: Long) {
    queries.markPending(id)
  }

  override fun delete(id: Long) {
    queries.deleteById(id)
  }
}

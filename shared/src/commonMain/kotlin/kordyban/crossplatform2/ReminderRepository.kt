package kordyban.crossplatform2

import kordyban.crossplatform2.db.LocalDataSource
import kordyban.crossplatform2.model.Reminder
import kordyban.crossplatform2.model.toReminder

class ReminderRepository(private val dataSource: LocalDataSource) {
  fun getAll(): List<Reminder> = dataSource.getAll().map { it.toReminder() }

  fun add(title: String) {
    dataSource.insert(title, currentIsoTimestamp())
  }

  fun toggle(id: Long) {
    val task = dataSource.getAll().find { it.id == id } ?: return
    if (task.is_completed == 0L) dataSource.markCompleted(id) else dataSource.markPending(id)
  }

  fun delete(id: Long) {
    dataSource.delete(id)
  }
}

package kordyban.crossplatform2.db

import kordyban.crossplatform2.Task

interface LocalDataSource {
  fun getAll(): List<Task>
  fun insert(title: String, createdAt: String)
  fun markCompleted(id: Long)
  fun markPending(id: Long)
  fun delete(id: Long)
}

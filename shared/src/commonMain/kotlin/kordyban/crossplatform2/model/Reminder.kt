package kordyban.crossplatform2.model

import kordyban.crossplatform2.Task

data class Reminder(
  val id: Long,
  val title: String,
  val isCompleted: Boolean,
  val createdAt: String,
)

fun Task.toReminder(): Reminder = Reminder(
  id = id,
  title = task_desc,
  isCompleted = is_completed != 0L,
  createdAt = created_at,
)

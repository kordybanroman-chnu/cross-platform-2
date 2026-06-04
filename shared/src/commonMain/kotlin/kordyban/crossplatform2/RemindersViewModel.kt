package kordyban.crossplatform2

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kordyban.crossplatform2.model.Reminder

class RemindersViewModel(private val repository: ReminderRepository) : ViewModel() {
  private val _reminders = MutableStateFlow(repository.getAll())
  val reminders: StateFlow<List<Reminder>> = _reminders.asStateFlow()

  fun addReminder(title: String) {
    repository.add(title)
    _reminders.value = repository.getAll()
  }

  fun toggleReminder(id: Long) {
    repository.toggle(id)
    _reminders.value = repository.getAll()
  }

  fun deleteReminder(id: Long) {
    repository.delete(id)
    _reminders.value = repository.getAll()
  }
}

package kordyban.crossplatform2.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kordyban.crossplatform2.RemindersViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RemindersScreen(viewModel: RemindersViewModel) {
  val reminders by viewModel.reminders.collectAsState()
  var newTitle by remember { mutableStateOf("") }

  Scaffold(
    topBar = {
      TopAppBar(title = { Text("Нагадування") })
    },
    floatingActionButton = {
      FloatingActionButton(onClick = {
        if (newTitle.isNotBlank()) {
          viewModel.addReminder(newTitle)
          newTitle = ""
        }
      }) {
        Text("+")
      }
    }
  ) { padding ->
    Column(
      modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)
    ) {
      OutlinedTextField(
        value = newTitle,
        onValueChange = { newTitle = it },
        label = { Text("Нове нагадування") },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true
      )

      Spacer(Modifier.height(12.dp))

      LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        items(reminders, key = { it.id }) { reminder ->
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Checkbox(
              checked = reminder.isCompleted,
              onCheckedChange = { viewModel.toggleReminder(reminder.id) }
            )

            Text(
              text = reminder.title,
              modifier = Modifier.weight(1f).padding(horizontal = 8.dp)
            )

            IconButton(onClick = { viewModel.deleteReminder(reminder.id) }) {
              Text("✕")
            }
          }
        }
      }
    }
  }
}

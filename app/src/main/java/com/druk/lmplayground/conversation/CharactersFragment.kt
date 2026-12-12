
package com.druk.lmplayground.conversation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.unit.dp
import androidx.fragment.app.Fragment
import com.d ruk.lmplayground.App
import com.d ruk.lmplayground.theme.PlaygroundTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.UUID

class CharactersFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val repository =
            (requireActivity().application as App).characterRepository

        return ComposeView(requireContext()).apply {
            setContent {
                PlaygroundTheme {
                    val characters by repository
                        .getAll()
                        .observeAsState(emptyList())

                    val scope = rememberCoroutineScope()

                    var showDialog by remember {
                        mutableStateOf(false)
                    }
                    var name by remember {
                        mutableStateOf("")
                    }
                    var description by remember {
                        mutableStateOf("")
                    }

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Characters",
                                style = MaterialTheme.typography.headlineSmall
                            )

                            Button(onClick = {
                                showDialog = true
                            }) {
                                Text("Add")
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        if (characters.isEmpty()) {
                            Text("No characters yet.")
                        }

                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(
                                items = characters,
                                key = { it.id }
                            ) { character ->
                                Card(
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(16.dp)
                                    ) {
                                        Text(
                                            text = character.name,
                                            style = MaterialTheme.typography.titleMedium
                                        )

                                        if (character.description.isNotBlank()) {
                                            Text(character.description)
                                        }

                                        TextButton(onClick = {
                                            scope.launch {
                                                withContext(Dispatchers.IO) {
                                                    repository.delete(character.id)
                                                }
                                            }
                                        }) {
                                            Text("Delete")
                                        }
                                    }
                                }
                            }
                        }
                    }

                    if (showDialog) {
                        AlertDialog(
                            onDismissRequest = {
                                showDialog = false
                            },
                            title = {
                                Text("New character")
                            },
                            text = {
                                Column {
                                    OutlinedTextField(
                                        value = name,
                                        onValueChange = { name = it },
                                        label = { Text("Character name") },
                                        singleLine = true
                                    )

                                    Spacer(modifier = Modifier.height(8.dp))

                                    OutlinedTextField(
                                        value = description,
                                        onValueChange = { description = it },
                                        label = { Text("Description") }
                                    )
                                }
                            },
                            confirmButton = {
                                TextButton(
                                    enabled = name.isNotBlank(),
                                    onClick = {
                                        val character = CharacterProfile(
                                            id = UUID.randomUUID().toString(),
                                            name = name.trim(),
                                            description = description.trim()
                                        )

                                        scope.launch {
                                            withContext(Dispatchers.IO) {
                                                repository.insert(character)
                                            }

                                            name = ""
                                            description = ""
                                            showDialog = false
                                        }
                                    }
                                ) {
                                    Text("Save")
                                }
                            },
                            dismissButton = {
                                TextButton(onClick = {
                                    showDialog = false
                                }) {
                                    Text("Cancel")
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

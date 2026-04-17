package com.example.aplicativofapet.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.aplicativofapet.repository.FirestoreRepository
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun <T : Any> GenericCrudScreen(
    title: String,
    repository: FirestoreRepository<T>,
    onBack: () -> Unit,
    itemContent: @Composable (T) -> Unit,
    editForm: @Composable (T?, (T) -> Unit, () -> Unit) -> Unit
) {
    val scope = rememberCoroutineScope()
    var items by remember { mutableStateOf(emptyList<T>()) }
    var editingItem by remember { mutableStateOf<T?>(null) }
    var isFormOpen by remember { mutableStateOf(false) }

    fun refresh() {
        scope.launch {
            items = repository.getAll()
        }
    }

    LaunchedEffect(Unit) {
        refresh()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                editingItem = null
                isFormOpen = true
            }) {
                Icon(Icons.Default.Add, contentDescription = "Adicionar")
            }
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).fillMaxSize()) {
            items(items) { item ->
                Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                    Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column(modifier = Modifier.weight(1f)) {
                            itemContent(item)
                        }
                        Row {
                            IconButton(onClick = {
                                editingItem = item
                                isFormOpen = true
                            }) {
                                Icon(Icons.Default.Edit, contentDescription = "Editar")
                            }
                            IconButton(onClick = {
                                scope.launch {
                                    val idField = item::class.java.getDeclaredField("id")
                                    idField.isAccessible = true
                                    val id = idField.get(item) as String
                                    repository.delete(id)
                                    refresh()
                                }
                            }) {
                                Icon(Icons.Default.Delete, contentDescription = "Excluir")
                            }
                        }
                    }
                }
            }
        }

        if (isFormOpen) {
            editForm(editingItem, { newItem ->
                scope.launch {
                    if (editingItem == null) {
                        repository.add(newItem)
                    } else {
                        val idField = editingItem!!::class.java.getDeclaredField("id")
                        idField.isAccessible = true
                        val id = idField.get(editingItem) as String
                        repository.update(id, newItem)
                    }
                    isFormOpen = false
                    refresh()
                }
            }, { isFormOpen = false })
        }
    }
}

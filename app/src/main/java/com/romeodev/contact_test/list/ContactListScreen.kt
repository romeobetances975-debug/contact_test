package com.romeodev.contact_test.list

import androidx.compose.foundation.background
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil3.compose.AsyncImage
import com.romeodev.contact_test.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactListScreen(
    onNew: () -> Unit,
    viewModel: ContactListViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.contacts_title)) },
                navigationIcon = {
                    IconButton(onClick = onNew) {
                        Icon(Icons.Default.Add, contentDescription = stringResource(R.string.action_new))
                    }
                },
                actions = {
                    if (state.hasSelection) {
                        IconButton(onClick = { viewModel.deleteSelected() }) {
                            Icon(Icons.Default.Delete, contentDescription = stringResource(R.string.action_delete_selected))
                        }
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            item {
                OutlinedTextField(
                    value = state.query,
                    onValueChange = viewModel::onQueryChange,
                    label = { Text(stringResource(R.string.search)) },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
            }
            items(state.contacts, key = { it.id }) { contact ->
                val selected = state.selectedIds.contains(contact.id)

                val swipeState = rememberSwipeToDismissBoxState(confirmValueChange = { value ->
                    if (value == SwipeToDismissBoxValue.EndToStart) {
                        viewModel.delete(contact.id)
                        true
                    } else {
                        false
                    }
                }, positionalThreshold = {
                    it / 2
                })

                SwipeToDismissBox(
                    state = swipeState,
                    enableDismissFromStartToEnd = false,
                    enableDismissFromEndToStart = true,

                    backgroundContent = {
                        Box(modifier = Modifier.fillMaxSize().background(Color.Red)) {
                            Text(
                                text = stringResource(id = R.string.action_delete),
                                modifier = Modifier.align(Alignment.Center)
                            )
                        }
                    }
                ) {
                    ListItem(
                        modifier = Modifier
                            .combinedClickable(
                                onClick = {
                                    if (state.hasSelection) viewModel.toggleSelect(contact.id)
                                },
                                onLongClick = { viewModel.toggleSelect(contact.id) }
                            ),
                        leadingContent = {
                            AsyncImage(
                                model = contact.imageUrl,
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .height(56.dp)
                                    .fillMaxWidth(0.2f)
                            )
                        },
                        headlineContent = { Text(stringResource(R.string.full_name_format, contact.firstName, contact.lastName)) },
                        supportingContent = { Text(contact.phone) },
                        trailingContent = {
                            if (state.hasSelection) {
                                Checkbox(checked = selected, onCheckedChange = { viewModel.toggleSelect(contact.id) })
                            }
                        }
                    )
                }
            }
        }
    }
}
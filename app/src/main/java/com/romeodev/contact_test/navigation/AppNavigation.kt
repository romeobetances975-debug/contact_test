package com.romeodev.contact_test.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entry
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSavedStateNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import androidx.navigation3.ui.rememberSceneSetupNavEntryDecorator
import com.romeodev.contact_test.create.CreateContactScreen
import com.romeodev.contact_test.list.ContactListScreen
import kotlinx.serialization.Serializable

@Serializable
data object ListRoute : NavKey

@Serializable
data object CreateRoute : NavKey

@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(ListRoute)

    NavDisplay(
        entryDecorators = listOf(
            rememberSceneSetupNavEntryDecorator(),
            rememberSavedStateNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<ListRoute> {
                ContactListScreen(
                    onNew = { backStack.add(CreateRoute) }
                )
            }
            entry<CreateRoute> {
                CreateContactScreen(
                    onCancel = { backStack.removeLastOrNull() },
                    onSaved = { backStack.removeLastOrNull() }
                )
            }
        }
    )
}
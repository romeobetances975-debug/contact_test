package com.romeodev.contact_test

import com.romeodev.contact_test.data.model.Contact
import com.romeodev.contact_test.data.repository.InMemoryContactRepository
import com.romeodev.contact_test.list.ContactListViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ContactListViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        kotlinx.coroutines.Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        kotlinx.coroutines.Dispatchers.resetMain()
    }

    private suspend fun buildVMWithData(): ContactListViewModel {
        val repo = InMemoryContactRepository(Dispatchers.Unconfined)
        val c1 = Contact(firstName = "Ana", lastName = "García", phone = "111", imageUrl = "u1")
        val c2 = Contact(firstName = "Beto", lastName = "López", phone = "222", imageUrl = "u2")
        val c3 = Contact(firstName = "Cora", lastName = "Z", phone = "333", imageUrl = "u3")
        repo.add(c1)
        repo.add(c2)
        repo.add(c3)
        return ContactListViewModel(repo)
    }

    @Test
    fun selection_toggle_and_clear_works() = runTest(testDispatcher) {
        val vm = buildVMWithData()
        testDispatcher.scheduler.advanceUntilIdle()
        assertFalse(vm.uiState.value.hasSelection)

        val id = vm.uiState.value.contacts.first().id
        vm.toggleSelect(id)
        testDispatcher.scheduler.advanceUntilIdle()
        assertTrue(vm.uiState.value.hasSelection)
        assertTrue(vm.uiState.value.selectedIds.contains(id))

        vm.toggleSelect(id)
        testDispatcher.scheduler.advanceUntilIdle()
        assertFalse(vm.uiState.value.hasSelection)
        assertTrue(vm.uiState.value.selectedIds.isEmpty())

        val ids = vm.uiState.value.contacts.take(2).map { it.id }
        ids.forEach { vm.toggleSelect(it) }
        testDispatcher.scheduler.advanceUntilIdle()
        assertEquals(2, vm.uiState.value.selectedIds.size)
        vm.clearSelection()
        testDispatcher.scheduler.advanceUntilIdle()
        assertTrue(vm.uiState.value.selectedIds.isEmpty())
    }

    @Test
    fun deleteSelected_removes_only_selected() = runTest(testDispatcher) {
        val vm = buildVMWithData()
        testDispatcher.scheduler.advanceUntilIdle()
        val initialCount = vm.uiState.value.contacts.size
        val toDelete = vm.uiState.value.contacts[1].id
        vm.toggleSelect(toDelete)
        vm.deleteSelected()
        testDispatcher.scheduler.advanceUntilIdle()
        assertEquals(initialCount - 1, vm.uiState.value.contacts.size)
        assertFalse(vm.uiState.value.contacts.any { it.id == toDelete })
        assertTrue(vm.uiState.value.selectedIds.isEmpty())
    }
}

package com.example.testingaviewmodel.viewmodel

import com.example.testingaviewmodel.MainDispatcherRule
import com.example.testingaviewmodel.domain.repository.UserRepository
import com.example.testingaviewmodel.presentation.viewmodel.UserViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito
import org.mockito.kotlin.times
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class UserTestViewModel {
    private val testDispatcher = StandardTestDispatcher()
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule(testDispatcher)


    // creating data members for
    // user repository - dependency
    // and viewmodel
    private lateinit var repo: UserRepository
    private lateinit var viewModel: UserViewModel
    private lateinit var realRepo: UserRepository

    @Before
    fun setup(){
        // Mock
        repo = Mockito.mock()
        viewModel = UserViewModel(repo)

        // Real
        realRepo= UserRepository()
    }


    // Load name test
    @Test
    fun loadName_updateStateFlowWithRepoValue() = runTest {
        // Arrange - Stub the dependency
        // go to Repo and take note of return type of method and return that type
        whenever(repo.getUserName()).thenReturn("John")

        // Act - call method in your viewModel being tested
        viewModel.loadName()
        advanceUntilIdle() // run the pending coroutine, loadName

        //Assert - Verify stateFlow output
        Assert.assertEquals("John", viewModel.name.value)
    }

    @Test
    fun loadName_updateStateFlowWithRepoValueEmpty() = runTest {
        // Arrange
        whenever(repo.getUserName()).thenReturn("")

        // Act
        viewModel.loadName()
        advanceUntilIdle()

        // Assert
        Assert.assertEquals("", viewModel.name.value)
    }

    @Test
    fun loadName_callsRepositoryExactlyOnce() = runTest {
        // Verify interaction with repository

        //Arrange
        whenever(repo.getUserName()).thenReturn("anything")

        // Act
        viewModel.loadName()
        advanceUntilIdle() // finish coroutine

        // Assert - repository method was hit exactly once
        // when loadName in VM was ran
        verify(repo, times(1)).getUserName()
    }

    @Test
    fun loadNumber_updateStateFlowWithValue()= runTest {
        // Arrange
        // here i use repo.doubleTheNumber(6) but we can pass in any() if
        // we want. I only care about result/return
        whenever(repo.doubleTheNumber(6)).thenReturn(12)

        // Act
        viewModel.loadNumber()
        advanceUntilIdle()

        // Assert
        Assert.assertEquals(12, viewModel.number.value)
    }

    @Test
    fun validateName_TestValidInput(){
         viewModel.validateName("Tim")

        // Assert
        Assert.assertEquals("Tim", viewModel.name.value)
        Assert.assertEquals("", viewModel.error.value)

    }

}
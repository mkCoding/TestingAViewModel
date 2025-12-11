package com.example.testingaviewmodel.repository

import com.example.testingaviewmodel.domain.repository.UserRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert
import org.junit.Before
import org.junit.Test

class UserRepositoryTest {
    private lateinit var realRepo: UserRepository

    @Before
    fun setup() {
        // Real
        realRepo = UserRepository()
    }


    // Repository must be tested with Real Repo

    @Test
    fun getUserName_NonEmptyString() = runTest {
        val result = realRepo.getUserName()
        Assert.assertEquals("Real Name", result)
    }

    @Test
    fun doubleTheNumber_PositiveNumber() = runTest {
        // repositories must be tested with real repo not mocked ones
        val result = realRepo.doubleTheNumber(9)
        Assert.assertEquals(18, result)
    }

    @Test
    fun doubleTheNumber_negativeNumber() = runTest {
        // repositories must be tested with real repo not mocked ones
        val result = realRepo.doubleTheNumber(-1)
        Assert.assertEquals(-2, result)
    }

    @Test
    fun doubleTheNumber_ZeroNumber() = runTest {
        // repositories must be tested with real repo not mocked ones
        val result = realRepo.doubleTheNumber(0)
        Assert.assertEquals(0, result)
    }



}
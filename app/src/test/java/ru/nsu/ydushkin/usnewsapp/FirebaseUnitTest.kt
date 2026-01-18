package ru.nsu.ydushkin.usnewsapp

import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.test.runTest
import org.junit.Test
import ru.nsu.ydushkin.usnewsapp.data.local.AuthDataSource

// Это неправильный тест. Он не может работать вне ОС андроид, и запускать его можно
// только на устройстве, вроде как.
class FirebaseUnitTest {
    @Test
    fun testFirebaseAuth () = runTest {
        val firebaseAuth =  AuthDataSource()
        firebaseAuth.login("email@mail.com", "password")

        val user = firebaseAuth.currentUser()
        assert(user != null)

    }
}
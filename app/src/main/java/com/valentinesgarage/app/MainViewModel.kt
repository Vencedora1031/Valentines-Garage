package com.valentinesgarage.app

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.valentinesgarage.app.data.GarageRepository
import com.valentinesgarage.app.model.Booking
import com.valentinesgarage.app.model.CheckInRecord
import com.valentinesgarage.app.model.Role
import com.valentinesgarage.app.model.User

class MainViewModel : ViewModel() {
    private val repo = GarageRepository()
    var currentUser: User? by mutableStateOf(null)
        private set

    val users: List<User> get() = repo.users
    val bookings: List<Booking> get() = repo.bookings
    val checkIns: List<CheckInRecord> get() = repo.checkIns

    fun signUp(name: String, email: String, password: String): Boolean {
        if (repo.users.any { it.email == email }) return false
        currentUser = repo.signUp(name, email, password)
        return true
    }

    fun login(email: String, password: String): Boolean {
        currentUser = repo.login(email, password)
        return currentUser != null
    }

    fun logout() {
        currentUser = null
    }

    fun createBooking(plate: String, date: String, issue: String): Boolean {
        val client = currentUser ?: return false
        if (client.role != Role.CLIENT) return false
        if (plate.isBlank() || date.isBlank() || issue.isBlank()) return false
        repo.createBooking(client.id, plate, date, issue)
        return true
    }

    fun checkInTruck(bookingId: String, condition: String, kmText: String): Boolean {
        val km = kmText.toIntOrNull() ?: return false
        if (condition.isBlank() || bookingId.isBlank()) return false
        return repo.checkInTruck(bookingId, condition, km)
    }

    fun assignTask(checkInId: String, title: String, employeeId: String): Boolean {
        if (checkInId.isBlank()) return false
        return repo.assignTask(checkInId, title, employeeId)
    }

    fun completeTask(checkInId: String, taskId: String, note: String): Boolean {
        if (checkInId.isBlank() || taskId.isBlank()) return false
        return repo.completeTask(checkInId, taskId, note)
    }

    fun addEmployee(name: String, email: String, password: String): Boolean {
        if (currentUser?.role != Role.ADMIN) return false
        if (name.isBlank() || email.isBlank() || password.isBlank()) return false
        return repo.addEmployee(name, email, password)
    }

    fun deleteEmployee(employeeId: String): Boolean {
        if (currentUser?.role != Role.ADMIN) return false
        return repo.deleteEmployee(employeeId)
    }

    fun clientNameForBooking(clientId: String): String =
        repo.users.firstOrNull { it.id == clientId }?.name ?: "Client"
}

package com.valentinesgarage.app.data

import androidx.compose.runtime.mutableStateListOf
import com.valentinesgarage.app.model.Booking
import com.valentinesgarage.app.model.BookingStatus
import com.valentinesgarage.app.model.CheckInRecord
import com.valentinesgarage.app.model.Role
import com.valentinesgarage.app.model.TaskItem
import com.valentinesgarage.app.model.User
import java.util.UUID

class GarageRepository {
    val users = mutableStateListOf<User>()
    val bookings = mutableStateListOf<Booking>()
    val checkIns = mutableStateListOf<CheckInRecord>()

    init {
        users += User("admin-1", "Valentine", "admin@garage.com", "admin123", Role.ADMIN)
        users += User("emp-1", "Sam Mechanic", "sam@garage.com", "emp123", Role.EMPLOYEE)
        users += User("emp-2", "Nia Mechanic", "nia@garage.com", "emp123", Role.EMPLOYEE)
        users += User("client-1", "Alex Driver", "client@garage.com", "client123", Role.CLIENT)
    }

    fun signUp(name: String, email: String, password: String): User {
        val user = User(UUID.randomUUID().toString(), name, email, password, Role.CLIENT)
        users += user
        return user
    }

    fun login(email: String, password: String): User? {
        return users.firstOrNull { it.email == email && it.password == password }
    }

    fun addEmployee(name: String, email: String, password: String): Boolean {
        if (users.any { it.email == email }) return false
        users += User(UUID.randomUUID().toString(), name, email, password, Role.EMPLOYEE)
        return true
    }

    fun deleteEmployee(employeeId: String): Boolean {
        val idx = users.indexOfFirst { it.id == employeeId }
        if (idx < 0) return false
        if (users[idx].role != Role.EMPLOYEE) return false
        users.removeAt(idx)
        return true
    }

    fun createBooking(clientId: String, plate: String, date: String, issue: String): Booking {
        val booking = Booking(
            id = UUID.randomUUID().toString(),
            clientId = clientId,
            truckPlate = plate,
            preferredDate = date,
            issueDescription = issue
        )
        bookings += booking
        return booking
    }

    fun checkInTruck(bookingId: String, condition: String, km: Int): Boolean {
        val booking = bookings.firstOrNull { it.id == bookingId } ?: return false
        if (checkIns.any { it.bookingId == bookingId }) return false
        checkIns += CheckInRecord(
            id = UUID.randomUUID().toString(),
            bookingId = bookingId,
            plate = booking.truckPlate,
            conditionAtCheckIn = condition,
            kilometers = km,
            kilometersLocked = true
        )
        updateBookingStatus(bookingId, BookingStatus.CHECKED_IN)
        return true
    }

    fun updateBookingStatus(bookingId: String, status: BookingStatus) {
        val index = bookings.indexOfFirst { it.id == bookingId }
        if (index >= 0) {
            bookings[index] = bookings[index].copy(status = status)
        }
    }

    fun assignTask(checkInId: String, title: String, employeeId: String): Boolean {
        val idx = checkIns.indexOfFirst { it.id == checkInId }
        if (idx < 0 || title.isBlank()) return false
        val updated = checkIns[idx].tasks + TaskItem(
            id = UUID.randomUUID().toString(),
            title = title,
            assignedEmployeeId = employeeId
        )
        checkIns[idx] = checkIns[idx].copy(tasks = updated)
        updateBookingStatus(checkIns[idx].bookingId, BookingStatus.IN_SERVICE)
        return true
    }

    fun completeTask(checkInId: String, taskId: String, note: String): Boolean {
        val idx = checkIns.indexOfFirst { it.id == checkInId }
        if (idx < 0) return false
        if (checkIns[idx].tasks.none { it.id == taskId }) return false
        val allDone = checkIns[idx].tasks.map {
            if (it.id == taskId) it.copy(done = true, note = note) else it
        }
        checkIns[idx] = checkIns[idx].copy(tasks = allDone)
        if (allDone.isNotEmpty() && allDone.all { it.done }) {
            updateBookingStatus(checkIns[idx].bookingId, BookingStatus.DONE)
        }
        return true
    }
}

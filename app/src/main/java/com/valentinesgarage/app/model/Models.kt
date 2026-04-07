package com.valentinesgarage.app.model

enum class Role { CLIENT, EMPLOYEE, ADMIN }

enum class BookingStatus { BOOKED, CHECKED_IN, IN_SERVICE, DONE }

data class User(
    val id: String,
    val name: String,
    val email: String,
    val password: String,
    val role: Role
)

data class Booking(
    val id: String,
    val clientId: String,
    val truckPlate: String,
    val preferredDate: String,
    val issueDescription: String,
    val status: BookingStatus = BookingStatus.BOOKED
)

data class TaskItem(
    val id: String,
    val title: String,
    val assignedEmployeeId: String,
    val done: Boolean = false,
    val note: String = ""
)

data class CheckInRecord(
    val id: String,
    val bookingId: String,
    val plate: String,
    val conditionAtCheckIn: String,
    val kilometers: Int,
    val kilometersLocked: Boolean = true,
    val tasks: List<TaskItem> = emptyList()
)

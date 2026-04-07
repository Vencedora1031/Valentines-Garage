package com.valentinesgarage.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.HomeRepairService
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.valentinesgarage.app.model.BookingStatus
import com.valentinesgarage.app.model.Role
import com.valentinesgarage.app.ui.theme.ValentinesGarageTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ValentinesGarageTheme {
                val vm: MainViewModel = viewModel()
                AppRoot(vm)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppRoot(vm: MainViewModel) {
    var welcomeDone by rememberSaveable { mutableStateOf(false) }
    if (vm.currentUser == null && !welcomeDone) {
        WelcomeScreen(onContinue = { welcomeDone = true })
        return
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.Build, contentDescription = null, tint = Color.White)
                        Text("Valentine's Garage")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            val user = vm.currentUser
            if (user == null) {
                AuthScreen(vm)
            } else {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Default.Person, contentDescription = null)
                            Column {
                                Text(user.name, fontWeight = FontWeight.Bold)
                                Text(user.role.name, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                        OutlinedButton(onClick = vm::logout) { Text("Logout") }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                when (user.role) {
                    Role.CLIENT -> ClientScreen(vm)
                    Role.EMPLOYEE -> EmployeeScreen(vm)
                    Role.ADMIN -> AdminScreen(vm)
                }
            }
        }
    }
}

@Composable
fun WelcomeScreen(onContinue: () -> Unit) {
    val gradient = Brush.verticalGradient(
        colors = listOf(
            MaterialTheme.colorScheme.primary,
            MaterialTheme.colorScheme.secondary,
            Color(0xFF1A1A1A)
        )
    )
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
    ) {
        Image(
            painter = painterResource(R.drawable.illustration_service_bay),
            contentDescription = null,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(bottom = 8.dp)
        )
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item { Spacer(modifier = Modifier.height(28.dp)) }
            item {
                Icon(
                    imageVector = Icons.Default.Handshake,
                    contentDescription = null,
                    modifier = Modifier.size(88.dp),
                    tint = Color.White
                )
            }
            item {
                Text(
                    "Welcome",
                    color = Color.White,
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            item {
                Text(
                    "Book service, follow repairs live, and keep every truck on the road.",
                    color = Color.White.copy(alpha = 0.92f),
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )
            }
            item {
                Image(
                    painter = painterResource(R.drawable.ic_truck_service),
                    contentDescription = null,
                    modifier = Modifier.size(120.dp)
                )
            }
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.16f)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        WelcomeFeatureRow(
                            icon = { Icon(Icons.Default.CalendarMonth, null, tint = Color.White) },
                            title = "Book in seconds",
                            subtitle = "Pick a date, describe the issue, and you're queued."
                        )
                        WelcomeFeatureRow(
                            icon = { Icon(Icons.Default.DirectionsCar, null, tint = Color.White) },
                            title = "Live shop floor",
                            subtitle = "Mechanics see new bookings as soon as you submit."
                        )
                        WelcomeFeatureRow(
                            icon = { Icon(Icons.Default.Groups, null, tint = Color.White) },
                            title = "Full team visibility",
                            subtitle = "Admins track every task and every technician in one place."
                        )
                        WelcomeFeatureRow(
                            icon = { Icon(Icons.Default.HomeRepairService, null, tint = Color.White) },
                            title = "Quality notes",
                            subtitle = "Check-ins lock mileage; tasks capture what was done."
                        )
                    }
                }
            }
            item {
                Button(
                    onClick = onContinue,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Default.Build, contentDescription = null)
                        Text("Continue to sign in")
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun WelcomeFeatureRow(
    icon: @Composable () -> Unit,
    title: String,
    subtitle: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(Modifier.padding(top = 2.dp)) { icon() }
        Column {
            Text(title, color = Color.White, fontWeight = FontWeight.SemiBold)
            Text(
                subtitle,
                color = Color.White.copy(alpha = 0.85f),
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
fun AuthScreen(vm: MainViewModel) {
    var mode by remember { mutableStateOf("login") }
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    var msg by remember {
        mutableStateOf(
            "Demo: client@garage.com / client123 · sam@garage.com / emp123 · admin@garage.com / admin123 — or sign up as client."
        )
    }

    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(188.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        Brush.linearGradient(
                            listOf(
                                MaterialTheme.colorScheme.primary,
                                MaterialTheme.colorScheme.secondary
                            )
                        )
                    )
            ) {
                Image(
                    painter = painterResource(id = R.drawable.ic_truck_service),
                    contentDescription = null,
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(12.dp)
                        .size(108.dp)
                )
                Column(
                    Modifier
                        .align(Alignment.CenterStart)
                        .padding(20.dp)
                ) {
                    Text(
                        "Valentine's Garage",
                        color = Color.White,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        "Book service, track repairs, see the shop floor.",
                        color = Color.White.copy(alpha = 0.92f),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Default.DirectionsCar, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Text("Sign in", style = MaterialTheme.typography.headlineSmall)
            }
        }
        item {
            if (mode == "signup") {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Name") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            }
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            OutlinedTextField(
                value = pass,
                onValueChange = { pass = it },
                label = { Text("Password") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = {
                        msg = if (mode == "login") {
                            if (vm.login(email, pass)) "Welcome back!" else "Invalid credentials"
                        } else {
                            if (vm.signUp(name, email, pass)) "Account ready — you're logged in." else "Email already exists"
                        }
                    }
                ) { Text(if (mode == "login") "Log in" else "Sign up") }
                OutlinedButton(onClick = { mode = if (mode == "login") "signup" else "login" }) {
                    Text(if (mode == "login") "Need account?" else "Have account?")
                }
            }
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(msg, modifier = Modifier.padding(12.dp), style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
fun ClientScreen(vm: MainViewModel) {
    var plate by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var issue by remember { mutableStateOf("") }
    var condition by remember { mutableStateOf("") }
    var km by remember { mutableStateOf("") }
    var selectedBookingId by remember { mutableStateOf("") }
    var msg by remember { mutableStateOf("Create a booking — staff see it on their dashboard right away.") }
    val clientId = vm.currentUser?.id
    val myBookings = vm.bookings.filter { it.clientId == clientId }

    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Default.DirectionsCar, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Text("Book a truck service", style = MaterialTheme.typography.titleLarge)
            }
            OutlinedTextField(value = plate, onValueChange = { plate = it }, label = { Text("Truck plate") })
            OutlinedTextField(value = date, onValueChange = { date = it }, label = { Text("Preferred date") })
            OutlinedTextField(value = issue, onValueChange = { issue = it }, label = { Text("Issue description") })
            Button(onClick = {
                if (vm.createBooking(plate, date, issue)) {
                    msg = "Booking sent — employees can see it under Live bookings."
                    plate = ""
                    date = ""
                    issue = ""
                } else {
                    msg = "Fill all booking fields first."
                }
            }) { Text("Create booking") }
        }
        item { HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp)) }
        item {
            Text("Check-in at the garage", style = MaterialTheme.typography.titleLarge)
            Text(
                if (selectedBookingId.isBlank()) "Tap a booking below to select it for check-in."
                else "Selected: ${selectedBookingId.take(8)}…"
            )
            val selectableBookings = myBookings.filter { it.status == BookingStatus.BOOKED }
            if (selectableBookings.isEmpty()) {
                Text("No open bookings to check in yet.")
            } else {
                selectableBookings.forEach { b ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(b.truckPlate, fontWeight = FontWeight.SemiBold)
                                Text(b.preferredDate, style = MaterialTheme.typography.bodySmall)
                            }
                            Button(onClick = { selectedBookingId = b.id }) { Text("Select") }
                        }
                    }
                }
            }
            OutlinedTextField(value = condition, onValueChange = { condition = it }, label = { Text("Truck condition") })
            OutlinedTextField(value = km, onValueChange = { km = it }, label = { Text("Kilometers") })
            Button(onClick = {
                if (vm.checkInTruck(selectedBookingId, condition, km)) {
                    msg = "Truck checked in — employees can now add tasks."
                    condition = ""
                    km = ""
                    selectedBookingId = ""
                } else {
                    msg = "Select a booking and enter valid condition + kilometers."
                }
            }) { Text("Check in truck") }
        }
        item { HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp)) }
        item {
            Text(msg, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
        }
        item { Text("My bookings", style = MaterialTheme.typography.titleLarge) }
        if (myBookings.isEmpty()) {
            item { Text("No bookings yet.") }
        }
        items(myBookings) { b ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Booking: ${b.id.take(8)}…", fontWeight = FontWeight.SemiBold)
                    Text("Plate: ${b.truckPlate}")
                    Text("Status: ${b.status}")
                    Text("Issue: ${b.issueDescription}")
                }
            }
        }
    }
}

@Composable
fun EmployeeScreen(vm: MainViewModel) {
    var taskTitle by remember { mutableStateOf("") }
    var selectedCheckInId by remember { mutableStateOf("") }
    var selectedTaskId by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var msg by remember { mutableStateOf("New client bookings appear above in real time.") }
    val employees = vm.users.filter { it.role == Role.EMPLOYEE }
    val currentEmployee = vm.currentUser
    val selectedCheckIn = vm.checkIns.firstOrNull { it.id == selectedCheckInId }
    val liveBookings = vm.bookings.filter { it.status == BookingStatus.BOOKED }

    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Default.DirectionsCar, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Text("Live bookings", style = MaterialTheme.typography.titleLarge)
            }
            Text(
                "Shows as soon as a client submits — before check-in.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        if (liveBookings.isEmpty()) {
            item { Text("No incoming bookings right now.") }
        }
        items(liveBookings) { b ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(b.truckPlate, fontWeight = FontWeight.Bold)
                        Text(vm.clientNameForBooking(b.clientId), style = MaterialTheme.typography.labelLarge)
                    }
                    Text("Date: ${b.preferredDate}")
                    Text("Issue: ${b.issueDescription}")
                    Text(
                        "Booking ID: ${b.id.take(8)}…",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                    )
                }
            }
        }
        item { HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp)) }
        item {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Default.Build, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Text("Checked-in trucks", style = MaterialTheme.typography.titleLarge)
            }
        }
        if (vm.checkIns.isEmpty()) {
            item { Text("No checked-in trucks yet.") }
        }
        items(vm.checkIns) { c ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Check-In: ${c.id.take(8)}…", fontWeight = FontWeight.SemiBold)
                    Text("Plate: ${c.plate}")
                    Text("Condition: ${c.conditionAtCheckIn}")
                    Text("Kilometers locked: ${c.kilometers}")
                    Text("Tasks done: ${c.tasks.count { it.done }} / ${c.tasks.size}")
                    Button(onClick = { selectedCheckInId = c.id }) { Text("Work on this check-in") }
                    c.tasks.forEach { t ->
                        val emp = employees.firstOrNull { it.id == t.assignedEmployeeId }?.name ?: "Unknown"
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("- ${t.title} | $emp | ${if (t.done) "Done" else "Pending"}")
                            if (!t.done) {
                                Button(onClick = { selectedTaskId = t.id }) { Text("Select") }
                            }
                        }
                    }
                }
            }
        }
        item { HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp)) }
        item {
            Text("Assign task", style = MaterialTheme.typography.titleLarge)
            Text(if (selectedCheckInId.isBlank()) "No check-in selected." else "Selected check-in: ${selectedCheckInId.take(8)}…")
            OutlinedTextField(value = taskTitle, onValueChange = { taskTitle = it }, label = { Text("Task title") })
            Button(onClick = {
                if (currentEmployee != null) {
                    if (vm.assignTask(selectedCheckInId, taskTitle, currentEmployee.id)) {
                        msg = "Task assigned to you."
                        taskTitle = ""
                    } else {
                        msg = "Select a check-in and type a task title."
                    }
                }
            }) { Text("Add task (assigned to me)") }
        }
        item {
            Text("Complete task + note", style = MaterialTheme.typography.titleLarge)
            Text(if (selectedTaskId.isBlank()) "No task selected." else "Selected task: ${selectedTaskId.take(8)}…")
            selectedCheckIn?.tasks?.filter { !it.done }?.forEach { task ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(task.title)
                        Button(onClick = { selectedTaskId = task.id }) { Text("Use") }
                    }
                }
            }
            OutlinedTextField(value = note, onValueChange = { note = it }, label = { Text("Work note") })
            Button(onClick = {
                if (vm.completeTask(selectedCheckInId, selectedTaskId, note)) {
                    msg = "Task marked done."
                    note = ""
                    selectedTaskId = ""
                } else {
                    msg = "Pick a check-in and task before completing."
                }
            }) { Text("Tick off task") }
        }
        item { Text(msg) }
    }
}

@Composable
fun AdminScreen(vm: MainViewModel) {
    var tab by remember { mutableIntStateOf(0) }
    var newName by remember { mutableStateOf("") }
    var newEmail by remember { mutableStateOf("") }
    var newPass by remember { mutableStateOf("") }
    var teamMsg by remember { mutableStateOf("Add mechanics here. They can log in immediately.") }

    val employees = vm.users.filter { it.role == Role.EMPLOYEE }

    val taskRows = vm.checkIns.flatMap { c ->
        c.tasks.map { t ->
            Triple(
                c.plate,
                t,
                vm.users.firstOrNull { it.id == t.assignedEmployeeId }?.name ?: "Unassigned"
            )
        }
    }

    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item {
            TabRow(selectedTabIndex = tab) {
                Tab(selected = tab == 0, onClick = { tab = 0 }, text = { Text("Operations") })
                Tab(selected = tab == 1, onClick = { tab = 1 }, text = { Text("Team") })
                Tab(selected = tab == 2, onClick = { tab = 2 }, text = { Text("Trucks & stats") })
            }
        }

        if (tab == 0) {
            item {
                Text(
                    "Every task, every employee, every truck — one list.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (taskRows.isEmpty()) {
                item { Text("No tasks yet. When employees add tasks on check-ins, they appear here.") }
            }
            items(taskRows) { (plate, task, worker) ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                ) {
                    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(plate, fontWeight = FontWeight.Bold)
                        Text(task.title, style = MaterialTheme.typography.titleSmall)
                        Text("Assigned: $worker · ${if (task.done) "Done" else "Pending"}")
                        if (task.note.isNotBlank()) Text("Note: ${task.note}", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }

        if (tab == 1) {
            item {
                Text("Add employee", style = MaterialTheme.typography.titleLarge)
                OutlinedTextField(
                    value = newName,
                    onValueChange = { newName = it },
                    label = { Text("Name") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = newEmail,
                    onValueChange = { newEmail = it },
                    label = { Text("Work email") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = newPass,
                    onValueChange = { newPass = it },
                    label = { Text("Temp password") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Button(onClick = {
                    if (vm.addEmployee(newName.trim(), newEmail.trim(), newPass)) {
                        teamMsg = "Added ${newName.trim()}. They can log in now."
                        newName = ""
                        newEmail = ""
                        newPass = ""
                    } else {
                        teamMsg = "Fill all fields and use a unique email."
                    }
                }) { Text("Add employee") }
                Text(teamMsg, style = MaterialTheme.typography.bodySmall)
            }
            item { HorizontalDivider() }
            item { Text("Current team", style = MaterialTheme.typography.titleLarge) }
            items(employees) { emp ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(emp.name, fontWeight = FontWeight.SemiBold)
                            Text(emp.email, style = MaterialTheme.typography.bodySmall)
                        }
                        OutlinedButton(onClick = {
                            teamMsg = if (vm.deleteEmployee(emp.id)) {
                                "Removed ${emp.name}."
                            } else {
                                "Could not remove employee."
                            }
                        }) { Text("Remove") }
                    }
                }
            }
        }

        if (tab == 2) {
            item { Text("Truck reports", style = MaterialTheme.typography.titleLarge) }
            items(vm.checkIns) { c ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Plate: ${c.plate}", fontWeight = FontWeight.Bold)
                        Text("Initial condition: ${c.conditionAtCheckIn}")
                        Text("Kilometers at check-in: ${c.kilometers}")
                        Text("Work completed:")
                        c.tasks.forEach { t ->
                            val worker = employees.firstOrNull { it.id == t.assignedEmployeeId }?.name ?: "Unknown"
                            Text("- ${t.title}: ${if (t.done) "Done" else "Pending"} by $worker")
                            if (t.note.isNotBlank()) Text("  Note: ${t.note}")
                        }
                    }
                }
            }
            item { HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp)) }
            item { Text("Employee performance", style = MaterialTheme.typography.titleLarge) }
            items(employees) { emp ->
                val total = vm.checkIns.flatMap { it.tasks }.count { it.assignedEmployeeId == emp.id }
                val done = vm.checkIns.flatMap { it.tasks }.count { it.assignedEmployeeId == emp.id && it.done }
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(emp.name, fontWeight = FontWeight.SemiBold)
                        Text("Completed tasks: $done / $total")
                    }
                }
            }
        }
    }
}

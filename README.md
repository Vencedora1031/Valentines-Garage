# Valentine's Garage Mobile App (Kotlin)

This is an Android app built with Kotlin + Jetpack Compose.

## Features implemented

- Client sign up and login
- Client booking creation
- Truck check-in capturing:
  - Initial truck condition
  - Locked kilometers at check-in
- Client booking status view
- Employee dashboard:
  - See all checked-in trucks
  - Assign tasks per truck
  - Tick off completed tasks
  - Add work notes
- Collaboration support:
  - Multiple employees can work on one truck
  - Pending/completed task visibility to avoid duplicate work
- Admin (Valentine) reports:
  - Initial condition
  - Check-in kilometers
  - Task completion state
  - Employee responsible for each task
  - Basic employee performance metrics

## Demo accounts

- Admin: `admin@garage.com` / `admin123`
- Employee: `sam@garage.com` / `emp123`
- Employee: `nia@garage.com` / `emp123`

Clients can create accounts from the sign-up tab.

## Notes

- The current build uses in-memory state (prototype mode).
- To persist data, plug in Room/Firebase and authentication tokens.
- Theme palette uses burnt orange, white, and black.

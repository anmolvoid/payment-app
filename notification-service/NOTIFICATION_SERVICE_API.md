# Notification Service API

## Endpoints

### Create Notification
- POST /notifications
- Body: {"userId": 1, "title": "Welcome", "message": "Thanks for signing up", "type": "info"}

### Get Notifications by User
- GET /notifications/user/{userId}

# Reward Service API

Base URL: http://localhost:8089

## 1. Get All Rewards
- Method: GET
- Path: /api/rewards
- Purpose: list all reward records.
- Why created: useful for admin or reporting purposes.

## 2. Get Rewards by User
- Method: GET
- Path: /api/rewards/user/{userId}
- Purpose: fetch rewards for a specific user.
- Why created: used to show reward history to the user.

# Wallet Service API Documentation

Base URL:
- Through gateway: http://localhost:8080
- Direct wallet service: http://localhost:8088

All wallet APIs are under:
- /api/v1/wallets

---

## 1. Create Wallet

- Method: POST
- Endpoint: /api/v1/wallets
- Description: Create a new wallet for a user.

Request body:
```json
{
  "userId": 101,
  "currency": "INR"
}
```

Response:
```json
{
  "id": 1,
  "userId": 101,
  "currency": "INR",
  "balance": 0,
  "availableBalance": 0
}
```

---

## 2. Credit Money to Wallet

- Method: POST
- Endpoint: /api/v1/wallets/credit
- Description: Add money to the wallet.

Request body:
```json
{
  "userId": 101,
  "currency": "INR",
  "amount": 500
}
```

Response:
```json
{
  "id": 1,
  "userId": 101,
  "currency": "INR",
  "balance": 500,
  "availableBalance": 500
}
```

---

## 3. Debit Money from Wallet

- Method: POST
- Endpoint: /api/v1/wallets/debit
- Description: Deduct money from the wallet.

Request body:
```json
{
  "userId": 101,
  "currency": "INR",
  "amount": 200
}
```

Response:
```json
{
  "id": 1,
  "userId": 101,
  "currency": "INR",
  "balance": 300,
  "availableBalance": 300
}
```

Note:
- If balance is insufficient, the API throws an error.

---

## 4. Get Wallet Details

- Method: GET
- Endpoint: /api/v1/wallets/{userId}
- Description: Get wallet information for a specific user.

Example:
```http
GET /api/v1/wallets/101
```

Response:
```json
{
  "id": 1,
  "userId": 101,
  "currency": "INR",
  "balance": 300,
  "availableBalance": 300
}
```

---

## 5. Place a Hold on Funds

- Method: POST
- Endpoint: /api/v1/wallets/hold
- Description: Temporarily reserve funds so they cannot be used elsewhere.

Request body:
```json
{
  "userId": 101,
  "currency": "INR",
  "amount": 100
}
```

Response:
```json
{
  "holdReference": "HOLD-1720000000000",
  "amount": 100,
  "status": "ACTIVE"
}
```

---

## 6. Capture a Hold

- Method: POST
- Endpoint: /api/v1/wallets/capture
- Description: Confirm a previously created hold.

Request body:
```json
{
  "holdReference": "HOLD-1720000000000"
}
```

Response:
```json
{
  "id": 1,
  "userId": 101,
  "currency": "INR",
  "balance": 200,
  "availableBalance": 200
}
```

---

## 7. Release a Hold

- Method: POST
- Endpoint: /api/v1/wallets/release/{holdReference}
- Description: Cancel a hold and return the reserved funds.

Example:
```http
POST /api/v1/wallets/release/HOLD-1720000000000
```

Response:
```json
{
  "holdReference": "HOLD-1720000000000",
  "amount": 100,
  "status": "RELEASED"
}
```

---

## Quick Summary

| Endpoint | Purpose | Payload |
|---|---|---|
| POST /api/v1/wallets | Create wallet | {userId, currency} |
| POST /api/v1/wallets/credit | Add money | {userId, currency, amount} |
| POST /api/v1/wallets/debit | Spend money | {userId, currency, amount} |
| GET /api/v1/wallets/{userId} | View wallet | No body |
| POST /api/v1/wallets/hold | Reserve funds | {userId, currency, amount} |
| POST /api/v1/wallets/capture | Confirm hold | {holdReference} |
| POST /api/v1/wallets/release/{holdReference} | Cancel hold | No body |

# Wallet Service API

Base URL: http://localhost:8088

## 1. Create Wallet
- Method: POST
- Path: /api/v1/wallets
- Purpose: create a wallet for a user.
- Why created: every user needs a wallet to hold balance.

## 2. Credit Wallet
- Method: POST
- Path: /api/v1/wallets/credit
- Purpose: add money to a wallet.
- Why created: used for top-ups or credits.

## 3. Debit Wallet
- Method: POST
- Path: /api/v1/wallets/debit
- Purpose: deduct money from a wallet.
- Why created: used for payments or withdrawals.

## 4. Get Wallet
- Method: GET
- Path: /api/v1/wallets/{userId}
- Purpose: read wallet balance for a user.
- Why created: used to inspect wallet status.

## 5. Hold Funds
- Method: POST
- Path: /api/v1/wallets/hold
- Purpose: temporarily reserve funds.
- Why created: used during payment authorization.

## 6. Capture Hold
- Method: POST
- Path: /api/v1/wallets/capture
- Purpose: confirm a held amount.
- Why created: used after payment is finalized.

## 7. Release Hold
- Method: POST
- Path: /api/v1/wallets/release/{holdReference}
- Purpose: cancel a hold.
- Why created: used when a hold is canceled.

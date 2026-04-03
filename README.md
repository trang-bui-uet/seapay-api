# SePay Webhook API

Spring Boot API to receive SePay webhook events, store transactions in PostgreSQL, and display transactions via HTML.

## Requirements

- Docker Desktop
- Docker Compose
- ngrok account (for public webhook URL)

## 1) Configure environment

Project already includes `.env`:

```env
APP_PORT=8080
POSTGRES_DB=seapay
POSTGRES_USER=seapay
POSTGRES_PASSWORD=seapay
SEPAY_WEBHOOK_API_KEY=abc123
```

Update values if needed.

## 2) Run backend + postgres

```bash
docker compose up -d --build
```

Check containers:

```bash
docker compose ps
```

Stop services:

```bash
docker compose down
```

Stop and remove DB volume:

```bash
docker compose down -v
```

## 3) Test APIs locally

Health-style endpoint:

- `GET http://localhost:8080/api/hello`

Webhook endpoint:

- `POST http://localhost:8080/api/webhooks/sepay`
- Header: `Authorization: Apikey <SEPAY_WEBHOOK_API_KEY>`
- Body example:

```json
{
  "id": 92704,
  "gateway": "Vietcombank",
  "transactionDate": "2023-03-25 14:02:37",
  "accountNumber": "0123499999",
  "code": null,
  "content": "chuyen tien mua iphone",
  "transferType": "in",
  "transferAmount": 2277000,
  "accumulated": 19077000,
  "subAccount": null,
  "referenceCode": "MBVCB.3278907687",
  "description": ""
}
```

Transactions HTML page:

- `GET http://localhost:8080/api/html`

## 4) Expose local API with ngrok

### Step 1: Install and authenticate ngrok

After installing ngrok, run:

```bash
ngrok config add-authtoken <YOUR_NGROK_AUTHTOKEN>
```

### Step 2: Start tunnel to backend

```bash
ngrok http 8080
```

You will get a public HTTPS URL, for example:

`https://abc123.ngrok-free.app`

### Step 3: Configure SePay webhook URL

Set webhook URL in SePay dashboard to:

`https://abc123.ngrok-free.app/api/webhooks/sepay`

Important:

- Use HTTPS URL from ngrok.
- Keep header format exactly: `Authorization: Apikey <SEPAY_WEBHOOK_API_KEY>`.
- If ngrok URL changes, update URL in SePay dashboard.

## 5) Verify webhook flow

1. Keep `docker compose` and `ngrok` running.
2. Trigger payment/webhook from SePay sandbox or dashboard.
3. Open `http://localhost:8080/api/html` to see saved transactions from PostgreSQL.

## Notes

- Data is persisted in Docker volume `postgres-data`.
- Change the webhook key via `.env` (`SEPAY_WEBHOOK_API_KEY`).

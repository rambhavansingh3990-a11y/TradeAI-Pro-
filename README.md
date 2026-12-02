# TradeAI Pro

TradeAI Pro is an Android **paper-analysis learning app**. The first build contains a native Java dashboard and a demonstration indicator engine.

## Current build status

- Android Java app (min SDK 23)
- EMA, RSI and MACD-proxy educational calculations
- PAPER BUY / PAPER SELL / WAIT labels
- Generated demo prices only
- No broker login, no order execution, no OTC feed, and no live market connection

**Important:** The displayed prices are synthetic demo values. They are not NSE/BSE quotes and must not be used to make financial decisions.

## Build an APK

Every push to `main` or a manual run starts the GitHub Actions workflow:

1. Open the **Actions** tab.
2. Select **Build TradeAI Pro APK**.
3. Open the latest successful run.
4. Under **Artifacts**, download `TradeAI-Pro-debug-apk`.
5. Extract the ZIP and install `app-debug.apk` on Android.

## Live data integration (future phase)

A live Indian market feed requires an eligible account and an officially authorized data-provider app/API setup. API secrets must stay on a secure backend and must never be committed to GitHub or embedded in the APK. No provider credentials are included in this repository.

This project is for market education and paper simulation only. It does not place trades or provide personalized investment advice.

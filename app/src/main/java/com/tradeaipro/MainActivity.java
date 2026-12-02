package com.tradeaipro;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import android.widget.Toast;
import android.graphics.drawable.GradientDrawable;

import java.util.Locale;
import java.util.Random;

public class MainActivity extends Activity {
    private LinearLayout root;
    private TextView signalText, priceText, detailText, emaText, rsiText, macdText, disclaimerText;
    private Spinner symbolSpinner;
    private int refreshCount = 0;
    private final String[] symbols = {"NIFTY 50", "SENSEX", "RELIANCE", "TCS", "INFOSYS"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        buildScreen();
        updateAnalysis();
    }

    private void buildScreen() {
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(Color.rgb(10, 15, 29));
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(24), dp(20), dp(28));
        scroll.addView(root);

        TextView brand = text("TRADEAI PRO", 26, Color.WHITE, true);
        root.addView(brand);
        TextView subtitle = text("MARKET LEARNING • PAPER ANALYSIS", 11, Color.rgb(132, 153, 183), true);
        subtitle.setPadding(0, dp(4), 0, dp(18));
        root.addView(subtitle);

        LinearLayout mode = new LinearLayout(this);
        mode.setGravity(Gravity.CENTER_VERTICAL);
        TextView modeLabel = text("MODE", 12, Color.rgb(166, 184, 210), true);
        mode.addView(modeLabel, new LinearLayout.LayoutParams(0, dp(48), 1));
        TextView demo = text("DEMO DATA", 12, Color.rgb(255, 205, 96), true);
        demo.setGravity(Gravity.CENTER);
        demo.setPadding(dp(12), dp(8), dp(12), dp(8));
        demo.setBackground(round(Color.rgb(65, 49, 22), 18));
        mode.addView(demo);
        root.addView(mode);

        addGap(14);
        addLabel("SELECT MARKET");
        symbolSpinner = new Spinner(this);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, symbols);
        symbolSpinner.setAdapter(adapter);
        symbolSpinner.setBackground(round(Color.rgb(25, 35, 56), 12));
        root.addView(symbolSpinner, new LinearLayout.LayoutParams(-1, dp(48)));

        addGap(18);
        LinearLayout signalCard = card();
        signalCard.addView(text("EDUCATIONAL PAPER SIGNAL", 11, Color.rgb(155, 174, 203), true));
        signalText = text("WAIT", 32, Color.WHITE, true);
        signalText.setPadding(0, dp(8), 0, dp(4));
        signalCard.addView(signalText);
        detailText = text("Waiting for analysis", 13, Color.rgb(185, 199, 220), false);
        signalCard.addView(detailText);
        root.addView(signalCard);

        addGap(12);
        LinearLayout priceCard = card();
        priceCard.addView(text("SAMPLE LAST PRICE", 11, Color.rgb(155, 174, 203), true));
        priceText = text("—", 25, Color.WHITE, true);
        priceText.setPadding(0, dp(8), 0, 0);
        priceCard.addView(priceText);
        root.addView(priceCard);

        addGap(12);
        addLabel("INDICATOR SNAPSHOT");
        LinearLayout indicators = card();
        emaText = text("EMA 20 / 50: —", 14, Color.WHITE, true);
        rsiText = text("RSI (14): —", 14, Color.WHITE, true);
        macdText = text("MACD: —", 14, Color.WHITE, true);
        indicators.addView(emaText); addGapTo(indicators, 8);
        indicators.addView(rsiText); addGapTo(indicators, 8);
        indicators.addView(macdText);
        root.addView(indicators);

        addGap(16);
        Button refresh = new Button(this);
        refresh.setText("RUN DEMO ANALYSIS");
        refresh.setTextColor(Color.WHITE);
        refresh.setAllCaps(false);
        refresh.setTextSize(14);
        refresh.setBackground(round(Color.rgb(44, 104, 225), 14));
        refresh.setOnClickListener(v -> {
            refreshCount++;
            updateAnalysis();
            Toast.makeText(this, "Demo analysis refreshed", Toast.LENGTH_SHORT).show();
        });
        root.addView(refresh, new LinearLayout.LayoutParams(-1, dp(50)));

        addGap(16);
        disclaimerText = text("IMPORTANT: This build uses generated demonstration prices only. It is not connected to NSE, BSE, Zerodha, Upstox, or any broker. PAPER BUY / PAPER SELL / WAIT are educational simulation labels, not financial advice or instructions to place trades. Do not deposit money based on this app.", 11, Color.rgb(165, 180, 204), false);
        disclaimerText.setPadding(dp(14), dp(14), dp(14), dp(14));
        disclaimerText.setBackground(round(Color.rgb(24, 33, 51), 12));
        root.addView(disclaimerText);

        TextView footer = text("TradeAI Pro • Version 1.0.0 • OTC not included", 10, Color.rgb(105, 124, 153), false);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(0, dp(20), 0, 0);
        root.addView(footer);

        setContentView(scroll);
    }

    private void updateAnalysis() {
        String symbol = symbols[symbolSpinner == null ? 0 : symbolSpinner.getSelectedItemPosition()];
        double[] close = sampleCloses(120, symbol.hashCode() + refreshCount * 31);
        double ema20 = ema(close, 20);
        double ema50 = ema(close, 50);
        double rsi = rsi(close, 14);
        double macd = ema(close, 12) - ema(close, 26);
        double previous = close[close.length - 1];
        String signal = "WAIT";
        String reason = "Mixed indicator conditions — no clear simulated edge.";
        int signalColor = Color.rgb(235, 190, 86);

        if (ema20 > ema50 && rsi >= 52 && rsi <= 68 && macd > 0) {
            signal = "PAPER BUY";
            reason = "Demo trend and momentum conditions are aligned.";
            signalColor = Color.rgb(73, 210, 145);
        } else if (ema20 < ema50 && rsi >= 32 && rsi <= 48 && macd < 0) {
            signal = "PAPER SELL";
            reason = "Demo trend and momentum conditions are aligned.";
            signalColor = Color.rgb(255, 112, 112);
        }

        signalText.setText(signal);
        signalText.setTextColor(signalColor);
        detailText.setText(reason);
        priceText.setText(String.format(Locale.US, "%s  •  %.2f", symbol, previous));
        emaText.setText(String.format(Locale.US, "EMA 20: %.2f     EMA 50: %.2f", ema20, ema50));
        rsiText.setText(String.format(Locale.US, "RSI (14): %.1f", rsi));
        macdText.setText(String.format(Locale.US, "MACD proxy: %.4f", macd));
    }

    private double[] sampleCloses(int n, int seed) {
        Random random = new Random(seed);
        double[] values = new double[n];
        double price = 1000.0 + Math.abs(seed % 9000);
        for (int i = 0; i < n; i++) {
            double drift = Math.sin((i + refreshCount) / 9.0) * 0.22;
            price += drift + (random.nextDouble() - 0.49) * 5.0;
            values[i] = price;
        }
        return values;
    }

    private double ema(double[] data, int period) {
        double alpha = 2.0 / (period + 1.0);
        double value = data[0];
        for (int i = 1; i < data.length; i++) value = alpha * data[i] + (1 - alpha) * value;
        return value;
    }

    private double rsi(double[] data, int period) {
        double gains = 0, losses = 0;
        int start = Math.max(1, data.length - period);
        for (int i = start; i < data.length; i++) {
            double change = data[i] - data[i - 1];
            if (change > 0) gains += change; else losses -= change;
        }
        if (losses == 0) return 100;
        double rs = gains / losses;
        return 100 - (100 / (1 + rs));
    }

    private LinearLayout card() {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(16), dp(16), dp(16), dp(16));
        box.setBackground(round(Color.rgb(20, 29, 48), 16));
        return box;
    }

    private void addLabel(String value) {
        TextView t = text(value, 11, Color.rgb(143, 164, 194), true);
        t.setPadding(0, 0, 0, dp(8));
        root.addView(t);
    }

    private void addGap(int h) {
        View v = new View(this);
        root.addView(v, new LinearLayout.LayoutParams(1, dp(h)));
    }

    private void addGapTo(LinearLayout parent, int h) {
        View v = new View(this);
        parent.addView(v, new LinearLayout.LayoutParams(1, dp(h)));
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private GradientDrawable round(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        return d;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}

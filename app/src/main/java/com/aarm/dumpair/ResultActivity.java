package com.aarm.dumpair;

import android.os.Bundle;
import android.content.Intent;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class ResultActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        int applianceId = getIntent().getIntExtra("appliance_id", -1);
        double repairCost = getIntent().getDoubleExtra("repair_cost", 0);
        int matchedRules = getIntent().getIntExtra("matched_rules", 0);
        Appliance appliance = new DbHelper(this).getAppliance(applianceId);

        if (appliance == null || repairCost <= 0 || appliance.replacementPrice <= 0) {
            ((TextView) findViewById(R.id.resultBand)).setText("Unable to calculate");
            ((TextView) findViewById(R.id.resultRatio)).setText("—");
            ((TextView) findViewById(R.id.resultMessage)).setText("Check the appliance and replacement price.");
            findViewById(R.id.btnDone).setOnClickListener(v -> finish());
            return;
        }

        double ratio = repairCost / appliance.replacementPrice * 100.0;
        int band = ratio < 30 ? 0 : ratio <= 60 ? 1 : 2;
        StringBuilder reasons = new StringBuilder();
        reasons.append(String.format(Locale.UK, "Repair cost ratio: %.1f%%. ", ratio));
        reasons.append(matchedRules).append(" of 4 symptom rules matched. ");

        int age = getAge(appliance.purchaseDate);
        if (age > appliance.expectedLife * 0.75) {
            band = Math.min(2, band + 1);
            reasons.append("Age adjustment applied (").append(age).append(" years). ");
        }
        double pastSpend = new DbHelper(this).getRepairCost(appliance.id);
        if (pastSpend > appliance.replacementPrice * 0.30) {
            band = Math.min(2, band + 1);
            reasons.append("Spending adjustment applied (").append(format(pastSpend)).append(" past repair cost). ");
        }

        String bandName;
        String message;
        if (band == 0) {
            bandName = "LOWER BAND";
            message = "Repair may be financially reasonable.";
        } else if (band == 1) {
            bandName = "MODERATE BAND";
            message = "Compare quotations and consider the appliance’s condition.";
        } else {
            bandName = "HIGHER BAND";
            message = "Replacement may be worth considering.";
        }

        ((TextView) findViewById(R.id.resultBand)).setText(bandName);
        ((TextView) findViewById(R.id.resultRatio)).setText(String.format(Locale.UK, "%.1f%%", ratio));
        ((TextView) findViewById(R.id.resultMessage)).setText(message);
        ((TextView) findViewById(R.id.resultExplanation)).setText(reasons.toString()
                + "\n\nReplacement price: " + format(appliance.replacementPrice)
                + "\nSelected repair quotation: " + format(repairCost)
                + "\n\nThis is decision support, not a guaranteed diagnosis.");

        findViewById(R.id.btnDone).setOnClickListener(v ->
                finishToMain());
    }

    private void finishToMain() {
        Intent intent = new Intent(this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
    }

    private int getAge(String date) {
        try {
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
            Calendar purchased = Calendar.getInstance();
            purchased.setTime(format.parse(date));
            Calendar now = Calendar.getInstance();
            int age = now.get(Calendar.YEAR) - purchased.get(Calendar.YEAR);
            if (now.get(Calendar.DAY_OF_YEAR) < purchased.get(Calendar.DAY_OF_YEAR)) age--;
            return Math.max(0, age);
        } catch (Exception e) {
            return 0;
        }
    }

    private String format(double value) {
        return "PKR " + String.format(Locale.UK, "%,.0f", value);
    }
}

package com.aarm.dumpair;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SymptomActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_symptom);

        int applianceId = getIntent().getIntExtra("appliance_id", -1);
        Appliance appliance = new DbHelper(this).getAppliance(applianceId);
        TextView title = findViewById(R.id.symptomTitle);
        if (appliance != null) title.setText(appliance.name);

        CheckBox check1 = findViewById(R.id.check1);
        CheckBox check2 = findViewById(R.id.check2);
        CheckBox check3 = findViewById(R.id.check3);
        CheckBox check4 = findViewById(R.id.check4);

        if (appliance != null && appliance.category.equalsIgnoreCase("Washing Machine")) {
            check1.setText("Does not drain");
            check2.setText("Door does not unlock");
            check3.setText("Makes a grinding noise");
            check4.setText("Drum does not spin");
        } else {
            check1.setText("Does not start");
            check2.setText("Rotates slowly");
            check3.setText("Makes unusual noise");
            check4.setText("Stops unexpectedly");
        }

        findViewById(R.id.btnSeeResult).setOnClickListener(v -> {
            if (appliance == null) {
                Toast.makeText(this, "Appliance not found.", Toast.LENGTH_SHORT).show();
                return;
            }
            String quoteText = ((EditText) findViewById(R.id.repairQuote)).getText().toString().trim();
            double repairCost;
            try {
                repairCost = Double.parseDouble(quoteText);
                if (repairCost <= 0) throw new NumberFormatException();
            } catch (Exception e) {
                Toast.makeText(this, "Enter a valid repair quotation.", Toast.LENGTH_SHORT).show();
                return;
            }
            int matched = 0;
            if (check1.isChecked()) matched++;
            if (check2.isChecked()) matched++;
            if (check3.isChecked()) matched++;
            if (check4.isChecked()) matched++;

            Intent intent = new Intent(this, ResultActivity.class);
            intent.putExtra("appliance_id", appliance.id);
            intent.putExtra("repair_cost", repairCost);
            intent.putExtra("matched_rules", matched);
            startActivity(intent);
        });
    }
}

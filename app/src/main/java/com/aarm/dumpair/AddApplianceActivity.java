package com.aarm.dumpair;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddApplianceActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_appliance);

        Spinner category = findViewById(R.id.inputCategory);
        category.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Ceiling Fan", "Washing Machine", "Refrigerator"}));

        findViewById(R.id.btnSaveAppliance).setOnClickListener(v -> {
            String name = text(R.id.inputName);
            String brand = text(R.id.inputBrand);
            String date = text(R.id.inputPurchaseDate);
            String categoryName = category.getSelectedItem().toString();
            if (name.isEmpty() || brand.isEmpty() || date.isEmpty()) {
                Toast.makeText(this, "Please complete the required fields.", Toast.LENGTH_SHORT).show();
                return;
            }
            try {
                double purchase = Double.parseDouble(text(R.id.inputPurchasePrice));
                double replacement = Double.parseDouble(text(R.id.inputReplacementPrice));
                int life = Integer.parseInt(text(R.id.inputLife));
                if (purchase <= 0 || replacement <= 0 || life <= 0) throw new NumberFormatException();
                new DbHelper(this).addAppliance(name, categoryName, brand, date, purchase, replacement, life);
                finish();
            } catch (Exception e) {
                Toast.makeText(this, "Enter valid positive prices and life.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private String text(int id) {
        return ((EditText) findViewById(id)).getText().toString().trim();
    }
}

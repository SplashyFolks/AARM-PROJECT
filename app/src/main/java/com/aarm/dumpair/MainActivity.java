package com.aarm.dumpair;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnAddAppliance).setOnClickListener(v ->
                startActivity(new Intent(this, AddApplianceActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        LinearLayout list = findViewById(R.id.applianceList);
        list.removeAllViews();
        DbHelper db = new DbHelper(this);
        for (Appliance appliance : db.getAppliances()) {
            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(20, 18, 20, 18);
            card.setGravity(Gravity.CENTER_VERTICAL);

            TextView title = new TextView(this);
            title.setText(appliance.name);
            title.setTextSize(18);
            title.setTypeface(title.getTypeface(), android.graphics.Typeface.BOLD);

            TextView meta = new TextView(this);
            meta.setText(appliance.category + "  •  " + appliance.brand);
            meta.setTextColor(getColor(R.color.muted));

            card.addView(title);
            card.addView(meta);
            card.setOnClickListener(v -> {
                Intent intent = new Intent(this, SymptomActivity.class);
                intent.putExtra("appliance_id", appliance.id);
                startActivity(intent);
            });
            list.addView(card);
        }
    }
}

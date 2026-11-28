package com.example.task13_2026_listview;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class SecondActivity extends AppCompatActivity {

    ListView lvSeries;
    TextView tvNumberId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        lvSeries = findViewById(R.id.lvSeries);
        tvNumberId = findViewById(R.id.tvNumberId);

        Intent gi = getIntent();
        int startNum = gi.getIntExtra("START_NUM", 0);
        int step = gi.getIntExtra("STEP", 1);
        int base = gi.getIntExtra("BASE", 10);
    }
}
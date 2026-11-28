package com.example.task13_2026_listview;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class SecondActivity extends AppCompatActivity implements AdapterView

        .OnItemClickListener {

    ListView lvSeries;
    TextView tvNumberId;

    private int[] decimalValues = new int[20];
    private ArrayList<String> displayList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        lvSeries = findViewById(R.id.lvSeries);
        tvNumberId = findViewById(R.id.tvNumberId);

        lvSeries.setOnItemClickListener(this);

        Intent gi = getIntent();
        int startNum = gi.getIntExtra("START_NUM", 0);
        int step = gi.getIntExtra("STEP", 1);
        int base = gi.getIntExtra("BASE", 10);


        for (int i = 0; i < 20; i++) {
            int currentVal = startNum + (i * step);
            decimalValues[i] = currentVal;

            String formattedVal = Integer.toString(currentVal, base);
            displayList.add(formattedVal);
        }

        ArrayAdapter<String> adp = new ArrayAdapter<>(this,android.R.layout.simple_list_item_1, displayList);
        lvSeries.setAdapter(adp);
    }

    @Override
    public void onItemClick(AdapterView<?> adapterView, View view, int pos, long l) {
        int num = decimalValues[pos];
        String decStr = String.valueOf(num);
        String binStr = Integer.toBinaryString(num);
        String hexStr = Integer.toHexString(num).toUpperCase();
        String parity;
        if (num % 2 == 0) {
            parity = "זוגי";
        }
        else {
            parity = "אי זוגי";
        }


        int activeBits = Integer.bitCount(num);

        String idCard = "תעודת זהות למספר:\n" +
                "• עשרוני (DEC): " + decStr + "\n" +
                "• בינארי (BIN): " + binStr + "\n" +
                "• הקסדצימלי (HEX): " + hexStr + "\n" +
                "• זוגיות: " + parity + "\n" +
                "• מספר ביטים דולקים (1): " + activeBits;

        tvNumberId.setText(idCard);
    }

    public void onClick(View view) {
        finish();
    }
}
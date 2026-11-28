package com.example.task13_2026_listview;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etStartNum, etStep;
    RadioGroup rgBase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etStartNum = findViewById(R.id.etStartNum);
        etStep = findViewById(R.id.etStep);
        rgBase = findViewById(R.id.rgBase);
    }

    public void onClick(View view) {
        String startStr = etStartNum.getText().toString();
        String stepStr = etStep.getText().toString();

        if (startStr == null) {
            showHintError(etStartNum, "שגיאה: חובה להזין מספר התחלתי");
            return;
        }
        if (stepStr == null) {
            showHintError(etStep, "שגיאה: חובה להזין גודל קפיצה");
            return;
        }

        int startNum;
        int step;
        try {
            startNum = Integer.parseInt(startStr);
        } catch (NumberFormatException e) {
            showHintError(etStartNum, "שגיאה: מספר לא תקין");
            return;
        }
        try {
            step = Integer.parseInt(stepStr);
        } catch (NumberFormatException e) {
            showHintError(etStep, "שגיאה: מספר לא תקין");
            return;
        }

        int selectedRadioId = rgBase.getCheckedRadioButtonId();
        int base = 10;
        if (selectedRadioId == R.id.rbDec) {
            base = 10;
        } else if (selectedRadioId == R.id.rbBin) {
            base = 2;
        } else if (selectedRadioId == R.id.rbHex) {
            base = 16;
        }

        Intent intent = new Intent(MainActivity.this, SecondActivity.class);
        intent.putExtra("START_NUM", startNum);
        intent.putExtra("STEP", step);
        intent.putExtra("BASE", base);
        startActivity(intent);

    }

    private void showHintError(EditText editText, String errorMessage) {
        editText.setText("");
        editText.setHint(errorMessage);
        editText.setHintTextColor(Color.RED);
    }

}
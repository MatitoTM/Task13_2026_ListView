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

/**
 * המסך השני של האפליקציה.
 * מציג ב-ListView את 20 האיברים הראשונים של הסדרה החשבונית בבסיס שנבחר,
 * ומאפשר לחיצה על כל איבר להצגת "תעודת הזהות" המלאה שלו (DEC, BIN, HEX, זוגיות וביטים דולקים).
 */
public class SecondActivity extends AppCompatActivity implements AdapterView

        .OnItemClickListener {

    ListView lvSeries;
    TextView tvNumberId;

    private int[] decimalValues = new int[20];
    private ArrayList<String> displayList = new ArrayList<>();

    /**
     * מתודת אתחול של המסך השני.
     * קולטת את הנתונים שהועברו מהמסך הראשון, מחשבת את 20 האיברים הראשונים של הסדרה
     * ומחברת אותם אל ה-ListView באמצעות ArrayAdapter.
     */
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

    /**
     * מופעלת כאשר המשתמש לוחץ על אחד האיברים בתוך ה-ListView.
     * שולפת את הערך העשרוני של האיבר, מחשבת את ייצוגיו בכל הבסיסים, את זוגיותו
     * ואת מספר הביטים הדולקים (1), ומציגה את המידע ב-TextView.
     *
     * @param adapterView ה-ListView שבו התבצעה הלחיצה
     * @param view        תצוגת השורה הספציפית שנלחצה
     * @param pos         המיקום (האינדקס) של השורה שנלחצה ברשימה (0 עד 19)
     * @param l           המזהה של השורה שנלחצה
     */
    @Override
    public void onItemClick(AdapterView<?> adapterView, View view, int pos, long l) {
        int num = decimalValues[pos];
        String decStr = String.valueOf(num);
        String binStr = Integer.toBinaryString(num);
        String hexStr = Integer.toHexString(num);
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

    /**
     * מטפלת בלחיצה על כפתור "חזור למסך הראשי".
     * סוגרת את המסך הנוכחי ומחזירה את המשתמש אל {@link MainActivity}.
     */
    public void onClick(View view) {
        finish();
    }
}
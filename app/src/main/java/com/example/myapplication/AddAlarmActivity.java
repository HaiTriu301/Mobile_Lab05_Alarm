package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TimePicker;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class AddAlarmActivity extends AppCompatActivity {

    private TimePicker timePicker;
    private EditText edtLabel;
    private Button btnSave;
    private CheckBox cbMon, cbTue, cbWed, cbThu, cbFri, cbSat, cbSun;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_alarm);

        timePicker = findViewById(R.id.timePicker);
        edtLabel = findViewById(R.id.edtLabel);
        btnSave = findViewById(R.id.btnSave);
        cbMon = findViewById(R.id.cbMon);
        cbTue = findViewById(R.id.cbTue);
        cbWed = findViewById(R.id.cbWed);
        cbThu = findViewById(R.id.cbThu);
        cbFri = findViewById(R.id.cbFri);
        cbSat = findViewById(R.id.cbSat);
        cbSun = findViewById(R.id.cbSun);

        btnSave.setOnClickListener(v -> {

            int hour = timePicker.getHour();
            int minute = timePicker.getMinute();

            String label = edtLabel.getText().toString();
            if (label.isEmpty()) {
                label = "A New Alarm!";
            }

            boolean[] days = new boolean[]{
                    cbMon.isChecked(),
                    cbTue.isChecked(),
                    cbWed.isChecked(),
                    cbThu.isChecked(),
                    cbFri.isChecked(),
                    cbSat.isChecked(),
                    cbSun.isChecked()
            };

            Alarm alarm = new Alarm(hour, minute, label, days);

            Intent resultIntent = new Intent();
            resultIntent.putExtra("alarm", alarm);
            setResult(RESULT_OK, resultIntent);

            String timeSet = String.format(Locale.getDefault(), "%02d:%02d", hour, minute);
            Toast.makeText(
                            this,
                            "Báo thức đã đặt lúc: " + timeSet,
                            Toast.LENGTH_SHORT)
                    .show();

            finish();
        });
    }
}
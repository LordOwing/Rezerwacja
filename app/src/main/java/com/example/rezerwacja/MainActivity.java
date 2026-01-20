package com.example.rezerwacja;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TimePicker;
import android.widget.Toast;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class MainActivity extends AppCompatActivity {

    DatePicker datePicker;
    TimePicker timePicker;
    Button btnConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        datePicker = findViewById(R.id.datePicker);
        timePicker = findViewById(R.id.timePicker);
        btnConfirm = findViewById(R.id.btnConfirm);

        timePicker.setIs24HourView(true);

        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                checkReservation();
            }
        });
    }

    private void checkReservation() {

        int day = datePicker.getDayOfMonth();
        int month = datePicker.getMonth();
        int year = datePicker.getYear();

        int hour = timePicker.getHour();
        int minute = timePicker.getMinute();

        LocalDate date = LocalDate.of(year, month + 1, day);
        LocalTime time = LocalTime.of(hour, minute);
        LocalDateTime selectedDateTime = LocalDateTime.of(date, time);
        LocalDateTime now = LocalDateTime.now();


        if (selectedDateTime.isBefore(now)) {
            Toast.makeText(
                    this,
                    "Błąd: wybrano termin z przeszłości!",
                    Toast.LENGTH_LONG
            ).show();
            return;
        }


        DayOfWeek dayOfWeek = date.getDayOfWeek();
        if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY) {
            Toast.makeText(
                    this,
                    "W weekendy nie przyjmujemy rezerwacji!",
                    Toast.LENGTH_LONG
            ).show();
            return;
        }


        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd.MM.yyyy 'o godzinie' HH:mm");

        Toast.makeText(
                this,
                "Zarezerwowano: " + selectedDateTime.format(formatter),
                Toast.LENGTH_LONG
        ).show();
    }
}

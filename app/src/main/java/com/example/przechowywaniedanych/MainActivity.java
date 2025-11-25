package com.example.przechowywaniedanych;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.Switch;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "MyPrefsFile";
    private static final String DATA_KEY = "UserInputData";
    private static final String SWITCH_KEY = "UserInputSwitch";
    private static final String COUNT_KEY = "UserInputCount";

    private EditText editTextDane;
    private Switch slicz;
    private TextView licznik;
    private int licznikCount = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextDane = findViewById(R.id.editTextDane);
        slicz = findViewById(R.id.przelacznik);
        licznik = findViewById(R.id.licznikWlaczen);

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        String savedData = prefs.getString(DATA_KEY, "Brak zapisanych danych.");
        Boolean savedSwitch = prefs.getBoolean(SWITCH_KEY, false);
        int savedCount = prefs.getInt(COUNT_KEY, 0);
        savedCount++;
        licznikCount = savedCount;

        editTextDane.setText(savedData);
        slicz.setChecked(savedSwitch);
        licznik.setText("Aplikacja została uruchomiona " + savedCount + " razy.");

        Toast.makeText(MainActivity.this, "Dane wczytane!", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onStop() {
        super.onStop();

        editTextDane = findViewById(R.id.editTextDane);
        slicz = findViewById(R.id.przelacznik);
        licznik = findViewById(R.id.licznikWlaczen);

        SharedPreferences.Editor editor = getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit();

        editor.putString(DATA_KEY, editTextDane.getText().toString());
        editor.putBoolean(SWITCH_KEY, slicz.isChecked());
        editor.putInt(COUNT_KEY, licznikCount);

        editor.apply();

        Toast.makeText(MainActivity.this, "Dane zapisane!", Toast.LENGTH_SHORT).show();
    }
}
package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    static int licznikPolubien = 0;
    TextView textViewLiczbaPolubien;
    static  int licznikZapisanych = 1;
    TextView textViewZapisanePolubiena;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        textViewLiczbaPolubien = findViewById(R.id.polubienia);
        textViewZapisanePolubiena = findViewById(R.id.zapisane_polubienia);
    }

    public void polub(View view) {
        licznikPolubien++;
        textViewLiczbaPolubien.setText(licznikPolubien + " polubień");
    }

    public void usun(View view) {
        if (licznikPolubien > 0){
            licznikPolubien--;
            textViewLiczbaPolubien.setText(licznikPolubien + " polubień");
        }
    }

    public void zapisz(View view) {
        textViewZapisanePolubiena.setText(textViewZapisanePolubiena.getText() + "\n" + licznikZapisanych + ". " + licznikPolubien + " polubień");
        licznikZapisanych++;
    }
}
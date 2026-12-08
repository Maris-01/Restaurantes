package com.example.restaurant;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class Comi1Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.comida);

        //botones
        Button comida11 = findViewById(R.id.btnComida11);
        if (comida11 != null) {
            comida11.setOnClickListener(v ->
                    startActivity(new Intent(Comi1Activity.this, tortaAhogada.class)));
        }

        Button comida12 = findViewById(R.id.btnComida12);
        if (comida12 != null) {
            comida12.setOnClickListener(v ->
                    startActivity(new Intent(Comi1Activity.this, tortaJamon.class)));
        }

        Button comida13 = findViewById(R.id.btnComida13);
        if (comida13 != null) {
            comida13.setOnClickListener(v ->
                    startActivity(new Intent(Comi1Activity.this, tortaCubana.class)));
        }

        ImageButton breg = findViewById(R.id.breg);
        if (breg != null) {
            breg.setOnClickListener(v -> finish());
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

    }
}

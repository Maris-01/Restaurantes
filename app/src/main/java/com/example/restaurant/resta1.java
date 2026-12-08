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

public class resta1 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_resta1);

        Button comida = findViewById(R.id.comida);
        comida.setOnClickListener(v ->
                startActivity(new Intent(resta1.this, Comi1Activity.class)));

        Button bebidas1 = findViewById(R.id.bebidas1);
        bebidas1.setOnClickListener(v ->
                startActivity(new Intent(resta1.this, bebi1Acivity.class)));

        Button aperitivos = findViewById(R.id.comida3);
        aperitivos.setOnClickListener(v ->
                startActivity(new Intent(resta1.this, Ape1Activity.class)));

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
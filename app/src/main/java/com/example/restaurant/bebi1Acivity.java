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

public class bebi1Acivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.bebi1);

        //botones
        Button bebi11 = findViewById(R.id.btnBebi11);
        if (bebi11 != null) {
            bebi11.setOnClickListener(v ->
                    startActivity(new Intent(bebi1Acivity.this, Aguas.class)));
        }

        Button Bebi12 = findViewById(R.id.btnBebi12);
        if (Bebi12 != null) {
            Bebi12.setOnClickListener(v ->
                    startActivity(new Intent(bebi1Acivity.this, Refresco.class)));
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
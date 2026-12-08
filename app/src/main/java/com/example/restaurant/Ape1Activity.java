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

public class Ape1Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_ape1);

        //botones
        Button aper1 = findViewById(R.id.btnaper1);
        if (aper1 != null) {
            aper1.setOnClickListener(v ->
                    startActivity(new Intent(Ape1Activity.this, papasActivity.class)));
        }

        Button aper2 = findViewById(R.id.btnaper2);
        if (aper2 != null) {
            aper2.setOnClickListener(v ->
                    startActivity(new Intent(Ape1Activity.this, Ensalada.class)));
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
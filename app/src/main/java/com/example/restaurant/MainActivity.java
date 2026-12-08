package com.example.restaurant;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.restaurant.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());

        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });


        configurarBoton(R.id.rest1, "Restaurante 1");
        configurarBoton(R.id.rest2, "Restaurante 2");
        configurarBoton(R.id.rest3, "Restaurante 3");
        configurarBoton(R.id.rest4, "Restaurante 4");
    }

    private void configurarBoton(int id, String nombre) {
        Button button = findViewById(id);
        if (button != null) {
            button.setOnClickListener(v -> {
                Intent intent = new Intent(this, resta1.class);
                intent.putExtra("nombre", nombre);
                startActivity(intent);
            });
        }
    }
}
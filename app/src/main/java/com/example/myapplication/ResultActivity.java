package com.example.myapplication;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView tvResultado = findViewById(R.id.tvResultado);
        double score = getIntent().getDoubleExtra("score", 0.0);
        tvResultado.setText(getString(R.string.resultado_text, score));
    }
}
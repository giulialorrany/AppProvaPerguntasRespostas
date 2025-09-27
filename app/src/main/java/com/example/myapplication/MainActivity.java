package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private RadioGroup radioGroup1, radioGroup2, radioGroup3, radioGroup4;
    private Button btnEnviarProva;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        radioGroup1 = findViewById(R.id.radioGroup1);
        radioGroup2 = findViewById(R.id.radioGroup2);
        radioGroup3 = findViewById(R.id.radioGroup3);
        radioGroup4 = findViewById(R.id.radioGroup4);
        btnEnviarProva = findViewById(R.id.btnEnviarProva);

        btnEnviarProva.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Verifica se todos os radio groups estão selecionados
                if (radioGroup1.getCheckedRadioButtonId() == -1 ||
                        radioGroup2.getCheckedRadioButtonId() == -1 ||
                        radioGroup3.getCheckedRadioButtonId() == -1 ||
                        radioGroup4.getCheckedRadioButtonId() == -1) {
                    Toast.makeText(MainActivity.this, "Por favor, preencha todas as respostas!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Calcula a nota
                double score = 0;
                boolean allFilled = true;

                // Questão 1: Verdadeiro
                RadioButton rb1 = findViewById(radioGroup1.getCheckedRadioButtonId());
                if (rb1.getText().toString().equals("Certo")) score += 2.5;

                // Questão 2: Verdadeiro
                RadioButton rb2 = findViewById(radioGroup2.getCheckedRadioButtonId());
                if (rb2.getText().toString().equals("Certo")) score += 2.5;

                // Questão 3: Falso
                RadioButton rb3 = findViewById(radioGroup3.getCheckedRadioButtonId());
                if (rb3.getText().toString().equals("Errado")) score += 2.5;

                // Questão 4: Verdadeiro
                RadioButton rb4 = findViewById(radioGroup4.getCheckedRadioButtonId());
                if (rb4.getText().toString().equals("Certo")) score += 2.5;

                // Adiciona ponto extra por validação
                score += 1.0;

                // Navega para a tela de resultado
                Intent intent = new Intent(MainActivity.this, ResultActivity.class);
                intent.putExtra("score", score);
                startActivity(intent);
            }
        });
    }
}
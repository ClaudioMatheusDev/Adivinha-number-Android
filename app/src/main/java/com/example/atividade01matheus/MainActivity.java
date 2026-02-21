package com.example.atividade01matheus;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private int numeroSorteado;
    private EditText inputValor;
    private Button btnSortear, btnVerificar;
    private TextView txtResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputValor = findViewById(R.id.TextInputValor);
        btnSortear = findViewById(R.id.BtnSortear);
        btnVerificar = findViewById(R.id.BtnVerificar);
        txtResultado = findViewById(R.id.TextViewResult);

        btnSortear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Random random = new Random();
                numeroSorteado = random.nextInt(101);

                inputValor.setEnabled(true);
                btnVerificar.setEnabled(true);
                inputValor.setText("");
                inputValor.requestFocus();

                txtResultado.setText("Número sorteado! Tente adivinhar.");
                Toast.makeText(MainActivity.this, "Número Gerado!", Toast.LENGTH_SHORT).show();
            }
        });

        btnVerificar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String valorDigitadoStr = inputValor.getText().toString();

                if (valorDigitadoStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Digite um número!", Toast.LENGTH_SHORT).show();
                    return;
                }

                int chute = Integer.parseInt(valorDigitadoStr);

                if (chute == numeroSorteado) {
                    txtResultado.setText("PARABÉNS VOCÊ ACERTOU!");
                    Toast.makeText(MainActivity.this, "PARABÉNS VOCÊ ACERTOU!", Toast.LENGTH_LONG).show();

                    inputValor.setEnabled(false);
                    btnVerificar.setEnabled(false);
                } else if (chute < numeroSorteado) {
                    Toast.makeText(MainActivity.this, "DIGITE UM NÚMERO MAIOR", Toast.LENGTH_SHORT).show();
                    inputValor.requestFocus();
                } else {
                    Toast.makeText(MainActivity.this, "DIGITE UM NÚMERO MENOR", Toast.LENGTH_SHORT).show();
                    inputValor.requestFocus();
                }
            }
        });
    }
}
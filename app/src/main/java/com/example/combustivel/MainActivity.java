package com.example.combustivel;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class MainActivity extends AppCompatActivity {

    TextInputEditText rend_etanol, rend_gasol, preco_etanol, preco_gasol;
    TextView result;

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

        rend_etanol = findViewById(R.id.rendEtanol);
        rend_gasol = findViewById(R.id.rendGasolina);
        preco_etanol = findViewById(R.id.precoEtanol);
        preco_gasol = findViewById(R.id.precoGasolina);
        result = findViewById(R.id.txtResultado);
    }

    public void calcular(View v){

        String r_etanol = rend_etanol.getText().toString();
        String r_gasol = rend_gasol.getText().toString();
        String p_etanol = preco_etanol.getText().toString();
        String p_gasol = preco_gasol.getText().toString();
        String texto;

        if (r_etanol.isEmpty() || r_gasol.isEmpty() || p_etanol.isEmpty() || p_gasol.isEmpty()) {
            //result.setText("Digite todos os campos antes de pressionar CALCULAR");
            Toast.makeText(
                    getApplicationContext(),
                    "Digite todos os campos antes de pressionar CALCULAR",
                    Toast.LENGTH_LONG).show();
        } else {
            Double retanol = Double.parseDouble(r_etanol);
            Double rgasol = Double.parseDouble(r_gasol);
            Double petanol = Double.parseDouble(p_etanol);
            Double pgasol = Double.parseDouble(p_gasol);
            Double custoEtanol = 400/retanol*petanol;
            Double custoGasolina = 400/rgasol*pgasol;
            texto = String.format("Etanol: R$ %.2f - Gasolina: R$ %.2f", custoEtanol, custoGasolina);
            result.setText(texto);
        }

    }

}

package com.example.myapplication;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends Activity {

    Button btnAdauga, btnLista;
    TextView tvRezultat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnAdauga = findViewById(R.id.btnAdauga);
        btnLista = findViewById(R.id.btnLista);
        tvRezultat = findViewById(R.id.tvRezultat);

        btnAdauga.setOnClickListener(v -> {
            Intent intent = new Intent(
                    this, AdaugaActivity.class
            );
            startActivityForResult(intent, 1);
        });

        btnLista.setOnClickListener(v -> {
            Intent intent = new Intent(
                    this, ListaActivity.class
            );
            startActivity(intent);
        });
    }

    @Override
    protected void onActivityResult(int requestCode,
                                    int resultCode,
                                    Intent data) {

        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1 &&
                resultCode == RESULT_OK &&
                data != null &&
                data.getExtras() != null) {

            MasinaMM masina =
                    MasinaMM.fromBundle(data.getExtras());

            tvRezultat.setText(masina.getDetalii());
        }
    }
}

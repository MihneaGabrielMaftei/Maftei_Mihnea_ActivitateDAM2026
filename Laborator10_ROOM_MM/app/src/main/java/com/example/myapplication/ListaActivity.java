
package com.example.myapplication;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class ListaActivity extends Activity {

    ListView lvMasini;
    EditText etCautaId;
    Button btnCauta, btnToate;
    TextView tvGol;

    ArrayAdapter<MasinaMM> adapter;
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista);

        lvMasini = findViewById(R.id.lvMasini);
        etCautaId = findViewById(R.id.etCautaId);
        btnCauta = findViewById(R.id.btnCauta);
        btnToate = findViewById(R.id.btnToate);
        tvGol = findViewById(R.id.tvGol);

        db = AppDatabase.getInstance(this);

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                new ArrayList<>()
        );

        lvMasini.setAdapter(adapter);
        lvMasini.setEmptyView(tvGol);

        incarcaToate();

        btnToate.setOnClickListener(v -> {
            etCautaId.setText("");
            incarcaToate();
        });

        btnCauta.setOnClickListener(v -> {

            String text = etCautaId.getText()
                    .toString().trim();

            if (text.isEmpty()) {
                Toast.makeText(this,
                        "Introdu ID-ul",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            int id;

            try {
                id = Integer.parseInt(text);
            } catch (NumberFormatException e) {
                Toast.makeText(this,
                        "ID invalid",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            AppDatabase.executor.execute(() -> {

                MasinaMM masina =
                        db.masinaDao().cautaDupaId(id);

                ArrayList<MasinaMM> rezultat =
                        new ArrayList<>();

                if (masina != null) {
                    rezultat.add(masina);
                }

                runOnUiThread(() -> {
                    tvGol.setText("Masina negasita");
                    afiseazaMasini(rezultat);
                });
            });
        });
    }

    private void incarcaToate() {

        AppDatabase.executor.execute(() -> {

            List<MasinaMM> lista =
                    db.masinaDao().toateMasinile();

            runOnUiThread(() -> {
                tvGol.setText("Nu exista masini");
                afiseazaMasini(lista);
            });
        });
    }

    private void afiseazaMasini(List<MasinaMM> lista) {

        adapter.clear();
        adapter.addAll(lista);
        adapter.notifyDataSetChanged();
    }
}


package com.example.myapplication;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

public class AdaugaActivity extends Activity {

    EditText etMarca, etModel;
    CheckBox cbNoua;
    RadioGroup rgCombustibil;
    Spinner spCategorie;
    RatingBar ratingBar;
    Switch swAutomata;
    Button btnSalveaza;

    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adauga);

        etMarca = findViewById(R.id.etMarca);
        etModel = findViewById(R.id.etModel);
        cbNoua = findViewById(R.id.cbNoua);
        rgCombustibil = findViewById(R.id.rgCombustibil);
        spCategorie = findViewById(R.id.spCategorie);
        ratingBar = findViewById(R.id.ratingBar);
        swAutomata = findViewById(R.id.swAutomata);
        btnSalveaza = findViewById(R.id.btnSalveaza);

        db = AppDatabase.getInstance(this);

        String[] categorii = {
                "Sedan", "SUV", "Hatchback"
        };

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        categorii
                );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spCategorie.setAdapter(adapter);

        btnSalveaza.setOnClickListener(v -> {

            String marca = etMarca.getText()
                    .toString().trim();

            String model = etModel.getText()
                    .toString().trim();

            if (marca.isEmpty() || model.isEmpty()) {
                Toast.makeText(this,
                        "Completeaza campurile",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            String combustibil = "Benzina";

            if (rgCombustibil.getCheckedRadioButtonId()
                    == R.id.rbDiesel) {
                combustibil = "Diesel";
            }

            String categorie =
                    spCategorie.getSelectedItem().toString();

            MasinaMM masina = new MasinaMM(
                    marca,
                    model,
                    combustibil,
                    categorie,
                    cbNoua.isChecked(),
                    swAutomata.isChecked(),
                    ratingBar.getRating()
            );

            btnSalveaza.setEnabled(false);

            AppDatabase.executor.execute(() -> {

                try {
                    long id = db.masinaDao().insereaza(masina);
                    masina.id = (int) id;

                    runOnUiThread(() -> {

                        Toast.makeText(this,
                                "Masina salvata",
                                Toast.LENGTH_SHORT).show();

                        Intent intent = new Intent();
                        intent.putExtras(masina.toBundle());

                        setResult(RESULT_OK, intent);
                        finish();
                    });

                } catch (Exception e) {

                    runOnUiThread(() -> {
                        btnSalveaza.setEnabled(true);

                        Toast.makeText(this,
                                "Eroare la salvare",
                                Toast.LENGTH_SHORT).show();
                    });
                }
            });
        });
    }
}

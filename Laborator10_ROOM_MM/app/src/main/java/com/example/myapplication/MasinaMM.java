
package com.example.myapplication;

import android.os.Bundle;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.Ignore;

@Entity(tableName = "masini")
public class MasinaMM {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String marca;
    public String model;
    public String combustibil;
    public String categorie;
    public boolean noua;
    public boolean automata;
    public float rating;

    public MasinaMM() {
    }

    @Ignore
    public MasinaMM(String marca, String model,
                    String combustibil, String categorie,
                    boolean noua, boolean automata,
                    float rating) {

        this.marca = marca;
        this.model = model;
        this.combustibil = combustibil;
        this.categorie = categorie;
        this.noua = noua;
        this.automata = automata;
        this.rating = rating;
    }

    public Bundle toBundle() {
        Bundle b = new Bundle();

        b.putInt("id", id);
        b.putString("marca", marca);
        b.putString("model", model);
        b.putString("combustibil", combustibil);
        b.putString("categorie", categorie);
        b.putBoolean("noua", noua);
        b.putBoolean("automata", automata);
        b.putFloat("rating", rating);

        return b;
    }

    public static MasinaMM fromBundle(Bundle b) {

        MasinaMM masina = new MasinaMM(
                b.getString("marca"),
                b.getString("model"),
                b.getString("combustibil"),
                b.getString("categorie"),
                b.getBoolean("noua"),
                b.getBoolean("automata"),
                b.getFloat("rating")
        );

        masina.id = b.getInt("id");

        return masina;
    }

    public String getDetalii() {
        return "ID: " + id +
                "\nMarca: " + marca +
                "\nModel: " + model +
                "\nCombustibil: " + combustibil +
                "\nCategorie: " + categorie +
                "\nNoua: " + (noua ? "Da" : "Nu") +
                "\nAutomata: " + (automata ? "Da" : "Nu") +
                "\nRating: " + rating;
    }

    @Override
    public String toString() {
        return id + ". " + marca + " " + model
                + " - " + categorie;
    }
}

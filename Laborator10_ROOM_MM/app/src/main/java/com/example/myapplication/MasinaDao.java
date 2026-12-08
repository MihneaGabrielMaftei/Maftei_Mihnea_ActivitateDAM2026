
package com.example.myapplication;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Delete;

import java.util.List;

@Dao
public interface MasinaDao {

    @Insert
    long insereaza(MasinaMM masina);

    @Query("SELECT * FROM masini ORDER BY id DESC")
    List<MasinaMM> toateMasinile();

    @Query("SELECT * FROM masini WHERE id = :id LIMIT 1")
    MasinaMM cautaDupaId(int id);

    @Update
    void modifica(MasinaMM masina);

    @Delete
    void sterge(MasinaMM masina);
}

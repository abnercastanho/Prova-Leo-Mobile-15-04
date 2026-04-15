package com.example.provaleo_abnercardoso;

import androidx.room.Database;
import androidx.room.RoomDatabase;

// Define as entidades (tabelas) do banco e a versão
@Database(entities = {Product.class}, version = 1)
public abstract class ProductDatabase extends RoomDatabase {

    // Método abstrato que retorna o DAO
    public abstract ProductDao productDao();
}
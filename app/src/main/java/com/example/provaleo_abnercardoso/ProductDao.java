package com.example.provaleo_abnercardoso;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

// Indica que essa interface é um DAO (Data Access Object)
@Dao
public interface ProductDao {

    @Insert
    void inserir(Product product);

    @Query("SELECT * FROM Product")
    List<Product> lista = productDao.listarTodos();

    @Delete
    void deletar(Product product);

    @Query("DELETE FROM Product")
    void deletarTodos();
}
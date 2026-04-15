package com.example.provaleo_abnercardoso;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Product {

    // Chave primária do produto (gerada automaticamente)
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String nome;
    public String codigo;
    public double preco;
    public int quantidade;
}

package com.example.provaleo_abnercardoso;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button; // Adicionado
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;

import java.util.ArrayList;
import java.util.List;

public class ListaActivity extends AppCompatActivity {

    private ListView listViewProdutos;
    private Button btnVoltar; // Adicionado
    private ProductDao productDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista);

        // 1. Vincular os componentes do XML
        listViewProdutos = findViewById(R.id.listViewProdutos);
        btnVoltar = findViewById(R.id.btnVoltar); // Adicionado

        // 2. Configurar o clique do botão Voltar
        btnVoltar.setOnClickListener(v -> {
            finish(); // Fecha esta tela e volta para a anterior
        });

        // 3. Banco de dados Room
        ProductDatabase db = Room.databaseBuilder(
                        getApplicationContext(),
                        ProductDatabase.class,
                        "banco_produtos"
                )
                .allowMainThreadQueries()
                .build();

        productDao = db.productDao();

        // 4. Buscar e exibir os dados
        carregarProdutos();
    }

    private void carregarProdutos() {
        List<Product> lista = productDao.listarTodos();
        List<String> listaTexto = new ArrayList<>();

        if (lista != null && !lista.isEmpty()) {
            for (Product p : lista) {
                String nome = (p.nome != null) ? p.nome : "Sem nome";
                String codigo = (p.codigo != null) ? p.codigo : "Sem código";
                String preco = String.format("%.2f", p.preco);

                listaTexto.add(nome + " - " + codigo + " - R$ " + preco);
            }
        } else {
            listaTexto.add("Nenhum produto cadastrado.");
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                listaTexto
        );

        listViewProdutos.setAdapter(adapter);
    }
}
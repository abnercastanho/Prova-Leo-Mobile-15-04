package com.example.provaleo_abnercardoso;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    // Campos de entrada
    private EditText etNomeProduto, etCodigoProduto, etPrecoProduto, etQuantidadeProduto;

    // Objeto para interagir com o banco de dados (DAO)
    private ProductDao productDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Define o layout da tela

        // Inicializa os campos de entrada de dados do layout
        etNomeProduto = findViewById(R.id.etNome);
        etCodigoProduto = findViewById(R.id.etCodigo);
        etPrecoProduto = findViewById(R.id.etPreco);
        etQuantidadeProduto = findViewById(R.id.etQuantidade);

        // Botões
        Button btnSalvar = findViewById(R.id.btnSalvar);
        Button btnListar = findViewById(R.id.btnListar);

        // Configuração do banco de dados usando Room
        ProductDatabase db = Room.databaseBuilder(
                        getApplicationContext(),
                        ProductDatabase.class,
                        "banco_produtos"
                ).allowMainThreadQueries()
                .build();


        // Pegando o DAO
        productDao = db.productDao();

        // Evento do botão salvar
        btnSalvar.setOnClickListener(v -> {

            Log.d("MainActivity", "Botão salvar produto clicado");

            // Pegando dados digitados
            String nome = etNomeProduto.getText().toString();
            String codigo = etCodigoProduto.getText().toString();
            String precoStr = etPrecoProduto.getText().toString();
            String quantidadeStr = etQuantidadeProduto.getText().toString();

            Log.d("MainActivity", "Dados: " + nome + ", " + codigo + ", " + precoStr + ", " + quantidadeStr);

            // Validação básica
            if (!nome.isEmpty() && !codigo.isEmpty() && !precoStr.isEmpty() && !quantidadeStr.isEmpty()) {

                double preco = Double.parseDouble(precoStr);
                int quantidade = Integer.parseInt(quantidadeStr);

                // validação simples (positivos)
                if (preco > 0 && quantidade > 0) {
                    // Criando objeto produto
                    Product produto = new Product();
                    produto.nome = nome;
                    produto.codigo = codigo;
                    produto.preco = preco;
                    produto.quantidade = quantidade;
                    // Inserindo no banco
                    productDao.inserir(produto);

                    Log.d("MainActivity", "Produto salvo no banco");

                    Toast.makeText(MainActivity.this, "Produto cadastrado!", Toast.LENGTH_SHORT).show();

                    // Limpando campos
                    etNomeProduto.setText("");
                    etCodigoProduto.setText("");
                    etPrecoProduto.setText("");
                    etQuantidadeProduto.setText("");
                }

            } else {
                Toast.makeText(MainActivity.this, "Valores devem ser positivos!", Toast.LENGTH_SHORT).show();
            }

        } else {
            Log.d("MainActivity", "Erro: campos vazios");

            Toast.makeText(MainActivity.this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
        }
    });

        // Botão para ir pra lista de produtos
        btnListar.setOnClickListener(v ->
    startActivity(new Intent(MainActivity.this, ListaActivity.class))
            );
    }
}
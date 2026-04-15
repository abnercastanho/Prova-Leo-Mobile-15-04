package com.example.provaleo_abnercardoso;

import android.os.Bundle;
import android.widget.EditText;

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
}
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.room.Room;
import com.example.provaleo_abnercardoso.Product;
import com.example.provaleo_abnercardoso.ProductDao;
import com.example.provaleo_abnercardoso.ProductDatabase;
import com.example.provaleo_abnercardoso.R;

import java.util.ArrayList;
import java.util.List;

public class ListaActivity extends AppCompatActivity {

    private ListView listViewProdutos;
    private ProductDao productDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista);

        listViewProdutos = findViewById(R.id.listViewProdutos);

        // Banco de dados
        ProductDatabase db = Room.databaseBuilder(
                getApplicationContext(),
                ProductDatabase.class,
                "banco_produtos"
        ).allowMainThreadQueries().build();

        productDao = db.productDao();

        // Pegando os produtos
        List<Product> lista = productDao.listar();

        // Transformando em texto
        List<String> listaTexto = new ArrayList<>();

        for (Product p : lista) {
            listaTexto.add(p.nome + " - " + p.codigo + " - R$ " + p.preco);
        }
// Mostrando na tela
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                listaTexto
        );

        listViewProdutos.setAdapter(adapter);
    }
}

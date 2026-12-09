package com.example.aplicacion_tienda_ropa.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.aplicacion_tienda_ropa.R;
import com.example.aplicacion_tienda_ropa.adapters.ProductoAdapter;
import com.example.aplicacion_tienda_ropa.models.FilaProductos;
import com.example.aplicacion_tienda_ropa.models.Producto;
import com.example.aplicacion_tienda_ropa.utils.LeerProductos;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ListView listaProductosView;
    private EditText campoBusqueda;
    private ArrayList<Producto> listaProductos;
    private String idioma = "es";
    private String categoria = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Recuperamos los datos de navegacion enviados desde MenuActivity
        String recibido = getIntent().getStringExtra("idioma");
        if ("eu".equals(recibido)) {
            idioma = "eu";
        }

        String categoriaRecibida = getIntent().getStringExtra("categoria");
        if (categoriaRecibida != null) {
            categoria = categoriaRecibida;
        }

        // Inicialización de componentes
        listaProductosView = findViewById(R.id.listaProductos);
        campoBusqueda = findViewById(R.id.campoBusqueda);
        Button btnBuscar = findViewById(R.id.btnBuscar);
        ImageButton btnMenu = findViewById(R.id.btnMenu);

        if (idioma.equals("eu")) {
            btnBuscar.setText(getString(R.string.buscar_eu));
        }

        // Navegacion hacia la pantalla de menú
        btnMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, MenuActivity.class);
                intent.putExtra("idioma", idioma);
                startActivity(intent);
            }
        });

        btnBuscar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                buscarProductos();
            }
        });

        // Carga inicial del catalogo desde el XML
        try {
            listaProductos = LeerProductos.leerProudctos(this, idioma, categoria);
            mostrarProductos(listaProductos);
        } catch (Exception e) {
            TextView titulo = findViewById(R.id.tituloProductos);
            titulo.setText(e.getMessage());
        }
    }

    /**
     * Transforma la lista de productos en una lista de parejas (FilaProductos)
     * para mostrarlos en formato cuadrícula de 2 columnas dentro del ListView.
     */
    private void mostrarProductos(ArrayList<Producto> lista) {
        ArrayList<FilaProductos> filas = new ArrayList<>();

        for (int i = 0; i < lista.size(); i += 2) {
            Producto primero = lista.get(i);
            Producto segundo = (i + 1 < lista.size()) ? lista.get(i + 1) : null;
            filas.add(new FilaProductos(primero, segundo));
        }

        listaProductosView.setAdapter(new ProductoAdapter(this, filas, idioma));
    }

    /**
     * Filtra la lista de productos en memoria comparando el texto ingresado
     * en el cuadro de busqueda con el nombre de cada producto.
     */
    private void buscarProductos() {
        String texto = campoBusqueda.getText().toString().toLowerCase().trim();
        ArrayList<Producto> encontrados = new ArrayList<>();

        for (Producto p : listaProductos) {
            if (p.getNombre().toLowerCase().contains(texto)) {
                encontrados.add(p);
            }
        }
        mostrarProductos(encontrados);
    }
}
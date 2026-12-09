package com.example.aplicacion_tienda_ropa.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.aplicacion_tienda_ropa.R;
import com.example.aplicacion_tienda_ropa.adapters.MiAdapter;
import com.example.aplicacion_tienda_ropa.models.OpcionCategoria;

import java.util.ArrayList;

public class MenuActivity extends AppCompatActivity implements View.OnClickListener {
    private Button btnCatalogo;
    private Button btnContacto;
    private ListView listaCategorias;
    private TextView tituloIdioma;
    private RadioGroup grupoIdioma;
    private RadioButton rbEu;
    private ArrayList<OpcionCategoria> opciones;
    private String idioma = "es";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnCatalogo = findViewById(R.id.btnCatalogo);
        btnContacto = findViewById(R.id.btnContacto);
        listaCategorias = findViewById(R.id.listaCategorias);
        tituloIdioma = findViewById(R.id.tituloIdioma);
        grupoIdioma = findViewById(R.id.grupoIdioma);
        rbEu = findViewById(R.id.rbEu);

        btnCatalogo.setOnClickListener(this);
        btnContacto.setOnClickListener(this);

        // Inicializacion de opciones de categorias
        opciones = new ArrayList<>();
        opciones.add(new OpcionCategoria("", R.string.cat_todo_es, R.string.cat_todo_eu, R.drawable.camiseta_estampada));
        opciones.add(new OpcionCategoria("Camisetas", R.string.cat_camisetas_es, R.string.cat_camisetas_eu, R.drawable.camiseta_basica));
        opciones.add(new OpcionCategoria("Camisas", R.string.cat_camisas_es, R.string.cat_camisas_eu, R.drawable.camisa_casual));
        opciones.add(new OpcionCategoria("Pantalones", R.string.cat_pantalones_es, R.string.cat_pantalones_eu, R.drawable.pantalon_vaquero));
        opciones.add(new OpcionCategoria("Chaquetas", R.string.cat_chaquetas_es, R.string.cat_chaquetas_eu, R.drawable.chaqueta_vaquera));
        opciones.add(new OpcionCategoria("Sudaderas", R.string.cat_sudaderas_es, R.string.cat_sudaderas_eu, R.drawable.sudadera));
        opciones.add(new OpcionCategoria("Calzado", R.string.cat_calzado_es, R.string.cat_calzado_eu, R.drawable.zapatillas_deportivas));
        opciones.add(new OpcionCategoria("Accesorios", R.string.cat_accesorios_es, R.string.cat_accesorios_eu, R.drawable.gorra));

        listaCategorias.setAdapter(new MiAdapter(this, opciones, idioma));

        // Seleccion de categoria: regresa a MainActivity filtrando los productos
        listaCategorias.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                OpcionCategoria opcion = opciones.get(position);

                Intent intent = new Intent(MenuActivity.this, MainActivity.class);
                // Cierra el menu y reutiliza la pantalla principal existente en lugar de crear una nueva encima
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                intent.putExtra("idioma", idioma);
                intent.putExtra("categoria", opcion.getCategoria());
                startActivity(intent);
            }
        });

        // Cambio de idioma de la aplicacion
        grupoIdioma.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.rbEu) {
                    ponerEuskera();
                } else {
                    ponerCastellano();
                }
            }
        });

        String recibido = getIntent().getStringExtra("idioma");
        if ("eu".equals(recibido)) {
            rbEu.setChecked(true);
        }
    }

    /**
     * Gestion de clics para desplegar la lista de categorias o navegar a Contacto.
     */
    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btnCatalogo) {
            // Alterna la visibilidad del menu desplegable de categorías
            if (listaCategorias.getVisibility() == View.VISIBLE) {
                listaCategorias.setVisibility(View.GONE);
            } else {
                listaCategorias.setVisibility(View.VISIBLE);
            }
        } else if (v.getId() == R.id.btnContacto) {
            Intent intent = new Intent(this, ContactoActivity.class);
            intent.putExtra("idioma", idioma);
            startActivity(intent);
        }
    }

    private void ponerCastellano() {
        idioma = "es";
        tituloIdioma.setText(getString(R.string.menu_idioma_es));
        btnCatalogo.setText(getString(R.string.menu_catalogo_es));
        btnContacto.setText(getString(R.string.menu_contacto_es));
        listaCategorias.setAdapter(new MiAdapter(this, opciones, idioma));
    }

    private void ponerEuskera() {
        idioma = "eu";
        tituloIdioma.setText(getString(R.string.menu_idioma_eu));
        btnCatalogo.setText(getString(R.string.menu_catalogo_eu));
        btnContacto.setText(getString(R.string.menu_contacto_eu));
        listaCategorias.setAdapter(new MiAdapter(this, opciones, idioma));
    }
}
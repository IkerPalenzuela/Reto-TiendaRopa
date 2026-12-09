package com.example.aplicacion_tienda_ropa.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.aplicacion_tienda_ropa.R;
import com.example.aplicacion_tienda_ropa.models.Producto;
import com.example.aplicacion_tienda_ropa.utils.ImagenesProducto;
import com.example.aplicacion_tienda_ropa.utils.LeerProductos;

import java.util.ArrayList;

public class DetalleProductoActivity extends AppCompatActivity implements View.OnClickListener {
    private ImageButton btnMenu;
    private Button btnVolver;
    private ImageView imagenDetalle;
    private TextView nombreDetalle;
    private TextView categoriaDetalle;
    private TextView precioDetalle;
    private TextView codigoDetalle;
    private TextView tituloDetalles;
    private TextView descripcionDetalle;
    private String idioma = "es";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalle_producto);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Vinculacion de vistas del layout
        btnMenu = findViewById(R.id.btnMenu);
        btnVolver = findViewById(R.id.btnVolver);
        imagenDetalle = findViewById(R.id.imagenDetalle);
        nombreDetalle = findViewById(R.id.nombreDetalle);
        categoriaDetalle = findViewById(R.id.categoriaDetalle);
        precioDetalle = findViewById(R.id.precioDetalle);
        codigoDetalle = findViewById(R.id.codigoDetalle);
        tituloDetalles = findViewById(R.id.tituloDetalles);
        descripcionDetalle = findViewById(R.id.descripcionDetalle);

        btnMenu.setOnClickListener(this);
        btnVolver.setOnClickListener(this);

        // Recuperamos el idioma y el codigo del producto enviados en el Intent
        String recibido = getIntent().getStringExtra("idioma");
        if ("eu".equals(recibido)) {
            idioma = "eu";
            btnVolver.setText(getString(R.string.detalle_volver_eu));
            tituloDetalles.setText(getString(R.string.detalle_titulo_eu));
        }

        String codigo = getIntent().getStringExtra("codigo");

        // Busqueda del producto en el XML por su codigo de referencia
        try {
            ArrayList<Producto> lista = LeerProductos.leerProudctos(this, idioma, "");
            for (Producto p : lista) {
                if (p.getCodigo().equals(codigo)) {
                    mostrarProducto(p);
                    break;
                }
            }
        } catch (Exception e) {
            nombreDetalle.setText(e.getMessage());
        }
    }

    /**
     * Rellena los campos de la interfaz con los datos del producto encontrado.
     */
    private void mostrarProducto(Producto producto) {
        nombreDetalle.setText(producto.getNombre());
        categoriaDetalle.setText(producto.getCategoria());
        precioDetalle.setText(producto.getPrecio() + " €");
        descripcionDetalle.setText(producto.getDescripcion());

        String etiquetaCodigo = idioma.equals("eu") ? getString(R.string.detalle_codigo_eu) : getString(R.string.detalle_codigo_es);
        codigoDetalle.setText(etiquetaCodigo + " " + producto.getCodigo());

        imagenDetalle.setImageResource(ImagenesProducto.obtenerImagen(producto.getImg()));
    }

    /**
     * Gestion de navegacion: abre el menu o cierra la pantalla actual para volver al catalogo.
     */
    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btnMenu) {
            Intent intent = new Intent(this, MenuActivity.class);
            intent.putExtra("idioma", idioma);
            startActivity(intent);
        } else if (v.getId() == R.id.btnVolver) {
            // finish() destruye esta Activity y regresa a la pantalla anterior del historial
            finish();
        }
    }
}
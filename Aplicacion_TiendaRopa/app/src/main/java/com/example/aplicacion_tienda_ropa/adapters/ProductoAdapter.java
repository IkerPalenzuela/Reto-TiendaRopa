package com.example.aplicacion_tienda_ropa.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.aplicacion_tienda_ropa.R;
import com.example.aplicacion_tienda_ropa.activities.DetalleProductoActivity;
import com.example.aplicacion_tienda_ropa.models.FilaProductos;
import com.example.aplicacion_tienda_ropa.models.Producto;
import com.example.aplicacion_tienda_ropa.utils.ImagenesProducto;

import java.util.ArrayList;

public class ProductoAdapter extends ArrayAdapter<FilaProductos> {
    private String idioma;

    public ProductoAdapter(Context contexto, ArrayList<FilaProductos> filas, String idioma) {
        super(contexto, 0, filas);
        this.idioma = idioma;
    }

    /**
     * Construye la vista de cada fila (pareja de productos) inflando item_fila_producto.xml.
     */
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View fila = LayoutInflater.from(getContext()).inflate(R.layout.item_fila_producto, parent, false);
        FilaProductos datos = getItem(position);

        // Tarjeta izquierda
        rellenarTarjeta(
                fila.findViewById(R.id.tarjeta1),
                (ImageView) fila.findViewById(R.id.imagenProducto1),
                (TextView) fila.findViewById(R.id.nombreProducto1),
                (TextView) fila.findViewById(R.id.precioProducto1),
                (TextView) fila.findViewById(R.id.descripcionProducto1),
                datos.getProducto1());

        // Tarjeta derecha (se oculta manteniendo el espacio reservado si no existe un segundo producto)
        View tarjeta2 = fila.findViewById(R.id.tarjeta2);
        if (datos.getProducto2() != null) {
            tarjeta2.setVisibility(View.VISIBLE);
            rellenarTarjeta(
                    tarjeta2,
                    (ImageView) fila.findViewById(R.id.imagenProducto2),
                    (TextView) fila.findViewById(R.id.nombreProducto2),
                    (TextView) fila.findViewById(R.id.precioProducto2),
                    (TextView) fila.findViewById(R.id.descripcionProducto2),
                    datos.getProducto2());
        } else {
            // INVISIBLE reserva el espacio gráfico para evitar desalineaciones en la cuadrícula
            tarjeta2.setVisibility(View.INVISIBLE);
        }

        return fila;
    }

    /**
     * Rellena los datos de una tarjeta individual y asigna el evento de clic para ver el detalle.
     */
    private void rellenarTarjeta(View tarjeta, ImageView imagen, TextView nombre,
                                 TextView precio, TextView descripcion, final Producto producto) {

        nombre.setText(producto.getNombre());
        precio.setText(producto.getPrecio() + " €");

        // Recorte de descripcion para mantener la uniformidad visual en las tarjetas
        String texto = producto.getDescripcion();
        if (texto.length() > 40) {
            texto = texto.substring(0, 40) + "...";
        }
        descripcion.setText(texto);

        imagen.setImageResource(ImagenesProducto.obtenerImagen(producto.getImg()));

        // Abre la pantalla de detalle enviando el codigo del producto seleccionado
        tarjeta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getContext(), DetalleProductoActivity.class);
                intent.putExtra("codigo", producto.getCodigo());
                intent.putExtra("idioma", idioma);
                getContext().startActivity(intent);
            }
        });
    }
}
package com.example.aplicacion_tienda_ropa.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.aplicacion_tienda_ropa.R;
import com.example.aplicacion_tienda_ropa.models.OpcionCategoria;

import java.util.ArrayList;

public class MiAdapter extends ArrayAdapter<OpcionCategoria> {
    private String idioma;

    public MiAdapter(Context contexto, ArrayList<OpcionCategoria> opciones, String idioma) {
        super(contexto, 0, opciones);
        this.idioma = idioma;
    }

    /**
     * Infla la vista list_line.xml y asigna el icono y el texto traducido segun el idioma activo.
     */
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View fila = LayoutInflater.from(getContext()).inflate(R.layout.list_line, parent, false);
        OpcionCategoria opcion = getItem(position);

        ImageView imagen = fila.findViewById(R.id.imagenCategoria);
        TextView nombre = fila.findViewById(R.id.nombreCategoria);

        imagen.setImageResource(opcion.getImg());

        // Asigna la traduccion de la categoria segun el idioma guardado
        int idNombre = idioma.equals("eu") ? opcion.getNombreEu() : opcion.getNombreEs();
        nombre.setText(getContext().getString(idNombre));

        return fila;
    }
}
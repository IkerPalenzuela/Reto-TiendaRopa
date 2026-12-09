package com.example.aplicacion_tienda_ropa.activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.aplicacion_tienda_ropa.R;

public class ContactoActivity extends AppCompatActivity implements View.OnClickListener {
    private ImageButton btnMenu;
    private TextView tituloContacto;
    private Button btnLlamar;
    private Button btnEmail;
    private Button btnMapa;
    private String idioma = "es";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_contacto);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnMenu = findViewById(R.id.btnMenu);
        tituloContacto = findViewById(R.id.tituloContacto);
        btnLlamar = findViewById(R.id.btnLlamar);
        btnEmail = findViewById(R.id.btnEmail);
        btnMapa = findViewById(R.id.btnMapa);

        btnMenu.setOnClickListener(this);
        btnLlamar.setOnClickListener(this);
        btnEmail.setOnClickListener(this);
        btnMapa.setOnClickListener(this);

        String recibido = getIntent().getStringExtra("idioma");
        if ("eu".equals(recibido)) {
            idioma = "eu";
            ponerEuskera();
        } else {
            ponerCastellano();
        }
    }

    /**
     * Lógica de respuesta a eventos de clic usando Intents explícitos e implícitos.
     */
    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.btnMenu) {
            // Intent explícito para navegar a MenuActivity
            Intent intent = new Intent(this, MenuActivity.class);
            intent.putExtra("idioma", idioma);
            startActivity(intent);

        } else if (v.getId() == R.id.btnLlamar) {
            // Intent implícito para abrir el marcador telefónico sin realizar la llamada directamente
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:+34943000000"));
            startActivity(intent);

        } else if (v.getId() == R.id.btnEmail) {
            // Intent implícito para abrir aplicaciones de correo electrónico
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:tienda@ejemplo.com"));
            startActivity(intent);

        } else if (v.getId() == R.id.btnMapa) {
            // Intent implícito para abrir la ubicación en Google Maps
            Uri ubicacion = Uri.parse("geo:43.3391,-1.7893?q=Plaiaundi");
            Intent intent = new Intent(Intent.ACTION_VIEW, ubicacion);
            startActivity(intent);
        }
    }

    private void ponerCastellano() {
        tituloContacto.setText(getString(R.string.titulo_contacto_es));
        btnLlamar.setText(getString(R.string.contacto_llamar_es));
        btnEmail.setText(getString(R.string.contacto_gmail_es));
        btnMapa.setText(getString(R.string.contacto_mapa_es));
    }

    private void ponerEuskera() {
        tituloContacto.setText(getString(R.string.titulo_contacto_eu));
        btnLlamar.setText(getString(R.string.contacto_llamar_eu));
        btnEmail.setText(getString(R.string.contacto_gmail_eu));
        btnMapa.setText(getString(R.string.contacto_mapa_eu));
    }
}
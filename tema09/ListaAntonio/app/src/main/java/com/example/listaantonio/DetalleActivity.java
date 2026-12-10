package com.example.listaantonio;

import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import com.google.android.material.appbar.MaterialToolbar;
import org.json.JSONException;
import org.json.JSONObject;

public class DetalleActivity extends AppCompatActivity {

    public static final String EXTRA_ID = "id";
    private static final String TAG = "DetalleActivity";

    private ImageView ivImagenDetalle;
    private TextView tvTituloDetalle;
    private TextView tvPlataformaDetalle;
    private TextView tvErrorDetalle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detalle);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        ivImagenDetalle = findViewById(R.id.ivImagenDetalle);
        tvTituloDetalle = findViewById(R.id.tvTituloDetalle);
        tvPlataformaDetalle = findViewById(R.id.tvPlataformaDetalle);
        tvErrorDetalle = findViewById(R.id.tvErrorDetalle);

        int id = getIntent().getIntExtra(EXTRA_ID, -1);
        cargarDetalle(id);
    }

    private void cargarDetalle(int id) {
        String url = Uri.parse("http://10.0.2.2/api/ver.php").buildUpon()
                .appendQueryParameter("id", String.valueOf(id))
                .build().toString();

        RequestQueue cola = Volley.newRequestQueue(this);
        JsonObjectRequest peticion = new JsonObjectRequest(
                Request.Method.GET, url, null,
                respuesta -> mostrarDetalle(respuesta),
                error -> {
                    Log.e(TAG, "Error al pedir " + url, error);
                    if (error.networkResponse != null && error.networkResponse.statusCode == 404) {
                        tvErrorDetalle.setText(R.string.error_no_existe);
                    } else {
                        tvErrorDetalle.setText(R.string.error_conexion);
                    }
                    tvErrorDetalle.setVisibility(View.VISIBLE);
                });
        cola.add(peticion);
    }

    private void mostrarDetalle(JSONObject objeto) {
        try {
            String titulo = objeto.getString("titulo");
            String plataforma = objeto.getString("plataforma");
            String imagen = objeto.getString("imagen");

            if (getSupportActionBar() != null) {
                getSupportActionBar().setTitle(titulo);
            }
            tvTituloDetalle.setText(titulo);
            tvPlataformaDetalle.setText(plataforma);
            Glide.with(this)
                    .load(imagen)
                    .into(ivImagenDetalle);
        } catch (JSONException e) {
            Log.e(TAG, "Error al leer el JSON", e);
            Toast.makeText(this, R.string.error_json, Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
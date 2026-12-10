package com.example.listaantonio;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";
    private static final String URL_LISTAR = "http://10.0.2.2/api/listar.php";

    private ArrayList<Videojuego> videojuegos;
    private AdaptadorVideojuegos adaptador;
    private RequestQueue cola;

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

        videojuegos = new ArrayList<>();
        adaptador = new AdaptadorVideojuegos(videojuegos);

        RecyclerView rvVideojuegos = findViewById(R.id.rvVideojuegos);
        rvVideojuegos.setLayoutManager(new LinearLayoutManager(this));
        rvVideojuegos.addItemDecoration(
                new DividerItemDecoration(this, DividerItemDecoration.VERTICAL));
        rvVideojuegos.setAdapter(adaptador);

        cola = Volley.newRequestQueue(this);
        cargarVideojuegos();
    }

    private void cargarVideojuegos() {
        JsonArrayRequest peticion = new JsonArrayRequest(
                Request.Method.GET, URL_LISTAR, null,
                respuesta -> rellenarLista(respuesta),
                error -> {
                    Log.e(TAG, "Error al pedir " + URL_LISTAR, error);
                    Toast.makeText(this, R.string.error_conexion, Toast.LENGTH_LONG).show();
                });
        cola.add(peticion);
    }

    private void rellenarLista(JSONArray array) {
        videojuegos.clear();
        try {
            for (int i = 0; i < array.length(); i++) {
                JSONObject objeto = array.getJSONObject(i);
                videojuegos.add(new Videojuego(
                        objeto.getString("titulo"),
                        objeto.getString("plataforma"),
                        objeto.getString("imagen")));
            }
        } catch (JSONException e) {
            Log.e(TAG, "Error al leer el JSON", e);
            Toast.makeText(this, R.string.error_json, Toast.LENGTH_LONG).show();
        }
        adaptador.notifyDataSetChanged();
    }
}
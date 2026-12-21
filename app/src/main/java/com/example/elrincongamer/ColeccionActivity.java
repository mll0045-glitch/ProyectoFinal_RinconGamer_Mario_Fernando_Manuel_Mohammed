package com.example.elrincongamer;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class ColeccionActivity extends Activity {

    private TextView txtNombreUsuario;
    private RecyclerView recyclerJuegos;

    private TextView txtTotal;
    private TextView txtJugando;
    private TextView txtCompletados;
    private TextView txtPendientes;

    private TextView btnTodos;
    private TextView btnJugando;
    private TextView btnPendiente;
    private TextView btnCompletado;

    private LinearLayout btnPerfil;

    private JuegoAdapter adapter;

    private final List<Juego> todosLosJuegos = new ArrayList<>();

    private String filtroActual = "Todos";

    private final int COLOR_ACTIVO = Color.rgb(0, 213, 213);
    private final int COLOR_INACTIVO = Color.rgb(146, 153, 155);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.coleccion_activity);


        inicializarVistas();

        if (txtNombreUsuario == null ||
                recyclerJuegos == null ||
                txtTotal == null ||
                txtJugando == null ||
                txtCompletados == null ||
                txtPendientes == null ||
                btnTodos == null ||
                btnJugando == null ||
                btnPendiente == null ||
                btnCompletado == null ||
                btnPerfil == null) {

            Toast.makeText(
                    this,
                    "Error: revisa los ID de coleccion_activity.xml",
                    Toast.LENGTH_LONG
            ).show();

            finish();
            return;
        }

        // Se encarga de recuperar el nombre de usuario
        SharedPreferences preferencias =
                getSharedPreferences("Perfil", MODE_PRIVATE);

        String nombreUsuario = preferencias.getString(
                "nombre",
                getIntent().getStringExtra("nombreUsuario")
        );

        if (nombreUsuario == null || nombreUsuario.isEmpty()) {
            nombreUsuario = "AlexElGamer";
        }

        txtNombreUsuario.setText("Biblioteca de " + nombreUsuario);

        // Permite cargar los juegos
        cargarJuegosJSON();

        // Se encarga de configurar la lista
        configurarRecyclerView();

        // Esto es para actualizar las estadisticas
        actualizarEstadisticas();

        // Permite configurar los filtros
        configurarFiltros();

        // Configura la navegacion
        configurarNavegacion();
    }

    // Se encraga de inicializar las vistas
    private void inicializarVistas() {

        txtNombreUsuario = findViewById(R.id.txtNombreUsuario);

        recyclerJuegos = findViewById(R.id.recyclerJuegos);

        txtTotal = findViewById(R.id.txtTotal);
        txtJugando = findViewById(R.id.txtJugando);
        txtCompletados = findViewById(R.id.txtCompletados);
        txtPendientes = findViewById(R.id.txtPendientes);

        btnTodos = findViewById(R.id.btnTodos);
        btnJugando = findViewById(R.id.btnJugando);
        btnPendiente = findViewById(R.id.btnPendiente);
        btnCompletado = findViewById(R.id.btnCompletado);

        btnPerfil = findViewById(R.id.btnPerfil);
    }

    // Esta es la navegacion inferior
    private void configurarNavegacion() {

        btnPerfil.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ColeccionActivity.this,
                    Ajuste.class
            );

            startActivity(intent);
        });
    }

    // Se en carga de leer el json en local
    private void cargarJuegosJSON() {

        try {

            InputStream is = getAssets().open("juegos.json");

            byte[] buffer = new byte[is.available()];

            is.read(buffer);
            is.close();

            String json = new String(
                    buffer,
                    StandardCharsets.UTF_8
            );

            JSONArray array = new JSONArray(json);

            todosLosJuegos.clear();

            for (int i = 0; i < array.length(); i++) {

                JSONObject objeto = array.getJSONObject(i);

                Juego juego = new Juego(
                        objeto.getInt("id"),
                        objeto.getString("titulo"),
                        objeto.getString("genero"),
                        objeto.getString("plataforma"),
                        objeto.getString("estado"),
                        objeto.getDouble("valoracion"),
                        objeto.getString("portada")
                );

                todosLosJuegos.add(juego);
            }

        } catch (Exception e) {

            e.printStackTrace();

            Toast.makeText(
                    this,
                    "Error al cargar los juegos",
                    Toast.LENGTH_LONG
            ).show();
        }
    }

    // Se encarga de configurar el recyclerView
    private void configurarRecyclerView() {

        recyclerJuegos.setLayoutManager(
                new LinearLayoutManager(this)
        );

        adapter = new JuegoAdapter(todosLosJuegos);

        recyclerJuegos.setAdapter(adapter);

        recyclerJuegos.setNestedScrollingEnabled(true);
    }

    // Permite actualizar las estadisticas
    private void actualizarEstadisticas() {

        int jugando = 0;
        int completados = 0;
        int pendientes = 0;

        for (Juego juego : todosLosJuegos) {

            String estado = juego.getEstado().toLowerCase();

            switch (estado) {

                case "jugando":
                    jugando++;
                    break;

                case "completado":
                    completados++;
                    break;

                case "pendiente":
                    pendientes++;
                    break;
            }
        }

        txtTotal.setText(
                todosLosJuegos.size() + " juegos guardados"
        );

        txtJugando.setText(String.valueOf(jugando));

        txtCompletados.setText(String.valueOf(completados));

        txtPendientes.setText(String.valueOf(pendientes));
    }

    // Se encarga de configurar los filtros
    private void configurarFiltros() {

        btnTodos.setOnClickListener(v -> aplicarFiltro("Todos"));

        btnJugando.setOnClickListener(v -> aplicarFiltro("Jugando"));

        btnPendiente.setOnClickListener(v -> aplicarFiltro("Pendiente"));

        btnCompletado.setOnClickListener(v -> aplicarFiltro("Completado"));

        actualizarBotones();
    }

    // Permite aplicar filtro
    private void aplicarFiltro(String filtro) {

        filtroActual = filtro;

        List<Juego> listaFiltrada = new ArrayList<>();

        if (filtro.equals("Todos")) {

            listaFiltrada.addAll(todosLosJuegos);

        } else {

            for (Juego juego : todosLosJuegos) {

                if (juego.getEstado().equalsIgnoreCase(filtro)) {
                    listaFiltrada.add(juego);
                }
            }
        }

        adapter.actualizarLista(listaFiltrada);

        actualizarBotones();
    }

    // Permite actualizar la apariencia de los filtros
    private void actualizarBotones() {

        TextView[] botones = {
                btnTodos,
                btnJugando,
                btnPendiente,
                btnCompletado
        };

        String[] nombres = {
                "Todos",
                "Jugando",
                "Pendiente",
                "Completado"
        };

        for (int i = 0; i < botones.length; i++) {

            boolean seleccionado =
                    nombres[i].equals(filtroActual);

            if (seleccionado) {

                botones[i].setBackgroundResource(
                        R.drawable.bg_filter_selected
                );

                botones[i].setTextColor(Color.rgb(0, 23, 25));

            } else {

                botones[i].setBackgroundResource(
                        R.drawable.bg_filter_unselected
                );

                botones[i].setTextColor(COLOR_INACTIVO);
            }
        }
    }
}
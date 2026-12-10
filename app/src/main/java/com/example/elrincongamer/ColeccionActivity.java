package com.example.elrincongamer;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import android.app.Activity;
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

    private JuegoAdapter adapter;

    private final List<Juego> todosLosJuegos = new ArrayList<>();

    private String filtroActual = "Todos";

    private final int COLOR_ACTIVO = Color.rgb(0, 213, 213);
    private final int COLOR_INACTIVO = Color.rgb(146, 153, 155);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.coleccion_activity);

        txtNombreUsuario = findViewById(R.id.txtNombreUsuario);

        String nombreUsuario = getIntent().getStringExtra("nombreUsuario");

        if (nombreUsuario != null && !nombreUsuario.isEmpty()) {
            txtNombreUsuario.setText("Biblioteca de " + nombreUsuario);
        }

        inicializarVistas();

        cargarJuegosJSON();

        configurarRecyclerView();

        actualizarEstadisticas();

        configurarFiltros();
    }

    private void inicializarVistas() {

        recyclerJuegos = findViewById(R.id.recyclerJuegos);

        txtTotal = findViewById(R.id.txtTotal);
        txtJugando = findViewById(R.id.txtJugando);
        txtCompletados = findViewById(R.id.txtCompletados);
        txtPendientes = findViewById(R.id.txtPendientes);

        btnTodos = findViewById(R.id.btnTodos);
        btnJugando = findViewById(R.id.btnJugando);
        btnPendiente = findViewById(R.id.btnPendiente);
        btnCompletado = findViewById(R.id.btnCompletado);
    }

    // LEER JSON LOCAL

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

    private void configurarRecyclerView() {

        recyclerJuegos.setLayoutManager(
                new LinearLayoutManager(this)
        );

        adapter = new JuegoAdapter(todosLosJuegos);

        recyclerJuegos.setAdapter(adapter);

        recyclerJuegos.setNestedScrollingEnabled(true);
    }

    private void actualizarEstadisticas() {

        int jugando = 0;
        int completados = 0;
        int pendientes = 0;

        for (Juego juego : todosLosJuegos) {

            switch (juego.getEstado().toLowerCase()) {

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

    private void configurarFiltros() {

        btnTodos.setOnClickListener(v -> aplicarFiltro("Todos"));

        btnJugando.setOnClickListener(v -> aplicarFiltro("Jugando"));

        btnPendiente.setOnClickListener(v -> aplicarFiltro("Pendiente"));

        btnCompletado.setOnClickListener(v -> aplicarFiltro("Completado"));
    }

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
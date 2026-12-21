package com.example.elrincongamer;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class Ajuste extends Activity {

    private LinearLayout btnColeccion;
    private TextView txtNombre, btnEditar, btnCerrarSesion;
    private LinearLayout layoutEdicion;
    private EditText edtNombre;
    private Button btnGuardar, btnCambiarFondo;
    private ImageView imgPerfil;

    private SharedPreferences preferencias;

    private static final int CODIGO_SELECCION_IMAGEN = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.ajuste);

        // CONECTAR ELEMENTOS XML
        btnColeccion = findViewById(R.id.btnColeccion);
        txtNombre = findViewById(R.id.txtNombre);
        btnEditar = findViewById(R.id.btnEditar);
        btnCerrarSesion = findViewById(R.id.btnCerrarSesion);
        layoutEdicion = findViewById(R.id.layoutEdicion);
        edtNombre = findViewById(R.id.edtNombre);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnCambiarFondo = findViewById(R.id.btnCambiarFondo);
        imgPerfil = findViewById(R.id.imgPerfil);

        // Se encarga de comprobar los elementos
        if (btnColeccion == null || txtNombre == null ||
                btnEditar == null || btnCerrarSesion == null ||
                layoutEdicion == null || edtNombre == null ||
                btnGuardar == null || btnCambiarFondo == null ||
                imgPerfil == null) {

            Toast.makeText(
                    this,
                    "Error: revisa los ID de ajuste.xml",
                    Toast.LENGTH_LONG
            ).show();

            finish();
            return;
        }

        // Esta sería la preferencia del perfil
        preferencias = getSharedPreferences("Perfil", MODE_PRIVATE);

        // Esto permite recuperar el nombre
        String nombreGuardado = preferencias.getString(
                "nombre", "AlexElGamer"
        );

        txtNombre.setText(nombreGuardado);

        // Se encarga de ocultar la edicion al entrar
        layoutEdicion.setVisibility(View.GONE);

        // Recupera la foto guardada
        String fotoGuardada = preferencias.getString("foto", null);

        if (fotoGuardada != null) {
            try {
                imgPerfil.setImageURI(Uri.parse(fotoGuardada));
            } catch (Exception e) {
                imgPerfil.setImageResource(R.drawable.escudo);
            }
        } else {
            imgPerfil.setImageResource(R.drawable.escudo);
        }

        // Se encarga de volver a la colección
        btnColeccion.setOnClickListener(v -> {
            Intent intent = new Intent(
                    Ajuste.this,
                    ColeccionActivity.class
            );

            startActivity(intent);
            finish();
        });

        // Permite editar el perfil
        btnEditar.setOnClickListener(v -> {

            if (layoutEdicion.getVisibility() == View.VISIBLE) {
                layoutEdicion.setVisibility(View.GONE);

            } else {
                layoutEdicion.setVisibility(View.VISIBLE);
                edtNombre.setText(txtNombre.getText().toString());
            }
        });

        // Permite cambair la foto de perfil
        btnCambiarFondo.setOnClickListener(v -> {

            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.setType("image/*");
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            intent.addFlags(
                    Intent.FLAG_GRANT_READ_URI_PERMISSION |
                            Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION
            );

            try {
                startActivityForResult(
                        intent,
                        CODIGO_SELECCION_IMAGEN
                );
            } catch (Exception e) {
                Toast.makeText(
                        this,
                        "No se pudo abrir el selector de imágenes",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        // Permite guardar cambios
        btnGuardar.setOnClickListener(v -> {

            String nuevoNombre = edtNombre.getText()
                    .toString()
                    .trim();

            if (!nuevoNombre.isEmpty()) {

                txtNombre.setText(nuevoNombre);

                preferencias.edit()
                        .putString("nombre", nuevoNombre)
                        .apply();

                layoutEdicion.setVisibility(View.GONE);

                Toast.makeText(
                        this,
                        "Perfil actualizado",
                        Toast.LENGTH_SHORT
                ).show();

            } else {
                edtNombre.setError("Introduce un nombre");
            }
        });

        // Esta es la opción de cerrar sesión
        btnCerrarSesion.setOnClickListener(v -> {

            preferencias.edit()
                    .remove("sesion")
                    .apply();

            Intent intent = new Intent(
                    Ajuste.this,
                    MainActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
            finish();
        });
    }

    // Recibe la imagen seleccionada
    @Override
    protected void onActivityResult(
            int requestCode,
            int resultCode,
            Intent data
    ) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == CODIGO_SELECCION_IMAGEN &&
                resultCode == RESULT_OK &&
                data != null) {

            Uri uri = data.getData();

            if (uri != null) {

                try {
                    getContentResolver().takePersistableUriPermission(
                            uri,
                            Intent.FLAG_GRANT_READ_URI_PERMISSION
                    );

                    imgPerfil.setImageURI(uri);

                    preferencias.edit()
                            .putString("foto", uri.toString())
                            .apply();

                    Toast.makeText(
                            this,
                            "Foto de perfil actualizada",
                            Toast.LENGTH_SHORT
                    ).show();

                } catch (Exception e) {

                    Toast.makeText(
                            this,
                            "No se pudo cargar la imagen",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        }
    }
}
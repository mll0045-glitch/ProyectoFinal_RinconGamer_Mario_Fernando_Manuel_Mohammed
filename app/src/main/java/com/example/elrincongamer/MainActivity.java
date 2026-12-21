package com.example.elrincongamer;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.SharedPreferences;

public class MainActivity extends Activity {

    private EditText etUsuario;
    private EditText etPassword;
    private TextView btnEntrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(Color.rgb(16, 20, 18));
        getWindow().setNavigationBarColor(Color.rgb(11, 15, 14));

        setContentView(R.layout.activity_main);

        etUsuario = findViewById(R.id.etUsuario);
        etPassword = findViewById(R.id.etPassword);
        btnEntrar = findViewById(R.id.btnEntrar);

        btnEntrar.setOnClickListener(v -> {

            String usuario = etUsuario.getText().toString().trim();
            String password = etPassword.getText().toString();

            if (usuario.isEmpty()) {

                etUsuario.setError("Introduce tu usuario");

            } else if (password.isEmpty()) {

                etPassword.setError("Introduce tu contraseña");

            } else {

                Toast.makeText(
                        MainActivity.this,
                        "¡Bienvenido a Rincón Gamer, " + usuario + "!",
                        Toast.LENGTH_SHORT
                ).show();

                // Guarda el nombre de usuario
                SharedPreferences preferencias =
                        getSharedPreferences("Perfil", MODE_PRIVATE);

                preferencias.edit()
                        .putString("nombre", usuario)
                        .apply();

                // Permite abrir la configuracion
                Intent intent = new Intent(
                        MainActivity.this,
                        ColeccionActivity.class
                );

                intent.putExtra("nombreUsuario", usuario);

                startActivity(intent);

                finish();
            }
        });
    }
}
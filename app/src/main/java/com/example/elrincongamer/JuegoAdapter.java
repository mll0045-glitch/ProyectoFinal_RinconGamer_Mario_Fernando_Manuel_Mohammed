package com.example.elrincongamer;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class JuegoAdapter extends RecyclerView.Adapter<JuegoAdapter.GameViewHolder> {

    private final List<Juego> juegos = new ArrayList<>();

    public JuegoAdapter(List<Juego> lista) {
        juegos.addAll(lista);
    }

    @NonNull
    @Override
    public GameViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_juego, parent, false);

        return new GameViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull GameViewHolder holder, int position) {

        Juego juego = juegos.get(position);

        holder.txtTitulo.setText(juego.getTitulo());
        holder.txtGenero.setText(juego.getGenero());
        holder.txtPlataforma.setText(juego.getPlataforma());

        holder.txtEstado.setText(
                juego.getEstado().toUpperCase(Locale.ROOT)
        );

        holder.txtValoracion.setText(
                "★ " + String.format(
                        Locale.getDefault(),
                        "%.1f",
                        juego.getValoracion()
                )
        );

        int imagen = holder.itemView.getContext()
                .getResources()
                .getIdentifier(
                        juego.getPortada(),
                        "drawable",
                        holder.itemView.getContext().getPackageName()
                );

        if (imagen != 0) {
            holder.imgPortada.setImageResource(imagen);
        } else {
            holder.imgPortada.setImageResource(
                    android.R.drawable.ic_menu_gallery
            );
        }
    }

    @Override
    public int getItemCount() {
        return juegos.size();
    }

    public void actualizarLista(List<Juego> nuevaLista) {
        juegos.clear();
        juegos.addAll(nuevaLista);
        notifyDataSetChanged();
    }

    static class GameViewHolder extends RecyclerView.ViewHolder {

        ImageView imgPortada;
        TextView txtTitulo;
        TextView txtGenero;
        TextView txtPlataforma;
        TextView txtEstado;
        TextView txtValoracion;

        public GameViewHolder(@NonNull View itemView) {
            super(itemView);

            imgPortada = itemView.findViewById(R.id.imgPortada);
            txtTitulo = itemView.findViewById(R.id.txtTitulo);
            txtGenero = itemView.findViewById(R.id.txtGenero);
            txtPlataforma = itemView.findViewById(R.id.txtPlataforma);
            txtEstado = itemView.findViewById(R.id.txtEstado);
            txtValoracion = itemView.findViewById(R.id.txtValoracion);
        }
    }
}
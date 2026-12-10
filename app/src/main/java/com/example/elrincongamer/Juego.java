package com.example.elrincongamer;
public class Juego {

    private int id;
    private String titulo;
    private String genero;
    private String plataforma;
    private String estado;
    private double valoracion;
    private String portada;

    public Juego(int id, String titulo, String genero,
                String plataforma, String estado,
                double valoracion, String portada) {

        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.plataforma = plataforma;
        this.estado = estado;
        this.valoracion = valoracion;
        this.portada = portada;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getGenero() {
        return genero;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public String getEstado() {
        return estado;
    }

    public double getValoracion() {
        return valoracion;
    }

    public String getPortada() {
        return portada;
    }
}
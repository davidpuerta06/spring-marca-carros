package com.david.polimorfismo_spring.models;

public class Carro {

    private String nombreModelo;
    private int velocidadMaxima;
    private double precio;

    public Carro(String nombreModelo, int velocidadMaxima, double precio) {
        this.nombreModelo = nombreModelo;
        this.velocidadMaxima = velocidadMaxima;
        this.precio = precio;
    }

    public String getNombreModelo() {
        return nombreModelo;
    }

    public int getVelocidadMaxima() {
        return velocidadMaxima;
    }

    public double getPrecio() {
        return precio;
    }
}
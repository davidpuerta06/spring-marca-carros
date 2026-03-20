package com.david.polimorfismo_spring.models;

import com.david.polimorfismo_spring.models.Carro;

import java.util.List;

public class Marca {

    private String nombre;
    private String pais;
    private int fundacion;
    private List<Carro> autos;

    public Marca(String nombre, String pais, int fundacion, List<Carro> autos) {
        this.nombre = nombre;
        this.pais = pais;
        this.fundacion = fundacion;
        this.autos = autos;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPais() {
        return pais;
    }

    public int getFundacion() {
        return fundacion;
    }

    public List<Carro> getAutos() {
        return autos;
    }
}
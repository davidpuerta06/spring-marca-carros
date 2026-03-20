package com.david.polimorfismo_spring.repositories;

import com.david.polimorfismo_spring.models.Marca;
import com.david.polimorfismo_spring.models.Carro;

import java.util.ArrayList;
import java.util.List;

public class MarcaRepository {

    public static List<Marca> lista = new ArrayList<>();

    static {

        // Marca 1
        lista.add(new Marca("Ferrari", "Italia", 1939,
                List.of(
                        new Carro("F8 Tributo", 340, 1200000),
                        new Carro("SF90 Stradale", 350, 1500000)
                )));

        // Marca 2
        lista.add(new Marca("Lamborghini", "Italia", 1963,
                List.of(
                        new Carro("Aventador", 350, 1300000),
                        new Carro("Huracan", 325, 1000000)
                )));

        // Marca 3
        lista.add(new Marca("Bugatti", "Francia", 1909,
                List.of(
                        new Carro("Chiron", 420, 3000000)
                )));

        // Marca 4 (SIN carros)
        lista.add(new Marca("Koenigsegg", "Suecia", 1994,
                new ArrayList<>()));

        // Marca 5
        lista.add(new Marca("Porsche", "Alemania", 1931,
                List.of(
                        new Carro("911 Turbo", 330, 900000)
                )));

        // Marca 6
        lista.add(new Marca("McLaren", "Reino Unido", 1963,
                List.of(
                        new Carro("720S", 341, 1100000)
                )));

        // Marca 7
        lista.add(new Marca("Aston Martin", "Reino Unido", 1913,
                List.of(
                        new Carro("DB11", 322, 800000)
                )));

        // Marca 8 (SIN carros)
        lista.add(new Marca("Pagani", "Italia", 1992,
                new ArrayList<>()));

        // Marca 9
        lista.add(new Marca("Tesla", "USA", 2003,
                List.of(
                        new Carro("Model S Plaid", 322, 500000)
                )));

        // Marca 10
        lista.add(new Marca("BMW", "Alemania", 1916,
                List.of(
                        new Carro("M4", 290, 400000)
                )));

        // Completa hasta 20 (puedes copiar y cambiar nombres)

        lista.add(new Marca("Audi", "Alemania", 1909, new ArrayList<>()));
        lista.add(new Marca("Mercedes", "Alemania", 1926, new ArrayList<>()));
        lista.add(new Marca("Jaguar", "Reino Unido", 1922, new ArrayList<>()));
        lista.add(new Marca("Rolls Royce", "Reino Unido", 1906, new ArrayList<>()));
        lista.add(new Marca("Bentley", "Reino Unido", 1919, new ArrayList<>()));
        lista.add(new Marca("Maserati", "Italia", 1914, new ArrayList<>()));
        lista.add(new Marca("Lotus", "Reino Unido", 1948, new ArrayList<>()));
        lista.add(new Marca("Alfa Romeo", "Italia", 1910, new ArrayList<>()));
        lista.add(new Marca("Cadillac", "USA", 1902, new ArrayList<>()));
        lista.add(new Marca("Chevrolet", "USA", 1911, new ArrayList<>()));
    }
}
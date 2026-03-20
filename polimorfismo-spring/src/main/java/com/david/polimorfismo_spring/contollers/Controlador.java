package com.david.polimorfismo_spring.contollers;


import com.david.polimorfismo_spring.models.Carro;
import com.david.polimorfismo_spring.models.Marca;
import com.david.polimorfismo_spring.repositories.MarcaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class Controlador {

    // ✅ PUNTO 1
    @GetMapping("/punto1")
    public String punto1(Model model){

        String salida = MarcaRepository.lista.stream()
                .map(Marca::getNombre)
                .collect(Collectors.joining(", "));

        model.addAttribute("resultado", salida);

        return "vista1";
    }

    // ✅ PUNTO 2
    @GetMapping("/punto2")
    public String punto2(Model model){

        DoubleSummaryStatistics stats = MarcaRepository.lista.stream()
                .collect(Collectors.summarizingDouble(m -> m.getAutos().size()));

        model.addAttribute("conteo", stats.getCount());
        model.addAttribute("suma", stats.getSum());
        model.addAttribute("promedio", stats.getAverage());
        model.addAttribute("min", stats.getMin());
        model.addAttribute("max", stats.getMax());

        return "vista2";
    }

    // ✅ PUNTO 3
    @GetMapping("/punto3")
    public String punto3(Model model){

        List<String> carros = MarcaRepository.lista.stream()
                .flatMap(m -> m.getAutos().stream())
                .map(Carro::getNombreModelo)
                .toList();

        model.addAttribute("carros", carros);

        return "vista3";
    }

    // ✅ PUNTO 4
    @GetMapping("/punto4")
    public String punto4(Model model){

        Boolean sinCarros = MarcaRepository.lista.stream()
                .anyMatch(m -> m.getAutos().isEmpty());

        Boolean masDeUno = MarcaRepository.lista.stream()
                .anyMatch(m -> m.getAutos().size() > 1);

        Boolean ningunoMasDeTres = MarcaRepository.lista.stream()
                .noneMatch(m -> m.getAutos().size() > 3);

        model.addAttribute("sinCarros", sinCarros);
        model.addAttribute("masDeUno", masDeUno);
        model.addAttribute("ningunoMasDeTres", ningunoMasDeTres);

        return "vista4";
    }

    // ✅ PUNTO 5
    @GetMapping("/punto5")
    public String punto5(Model model){

        Carro carroMax = MarcaRepository.lista.stream()
                .flatMap(m -> m.getAutos().stream())
                .max((c1, c2) -> Integer.compare(c1.getVelocidadMaxima(), c2.getVelocidadMaxima()))
                .orElse(null);

        model.addAttribute("carro", carroMax);

        return "vista5";
    }
}
package com.iesvdm.mi_eventos.controller;

import com.iesvdm.mi_eventos.dto.ComprarEntradaDTO;
import com.iesvdm.mi_eventos.model.ComprarEntradas;
import com.iesvdm.mi_eventos.model.Evento;
import com.iesvdm.mi_eventos.repository.EventosDAO;
import jakarta.validation.Valid;
import lombok.Builder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.annotation.SessionScope;

import java.time.LocalDateTime;
import java.util.List;

@Controller
@Slf4j
@SessionAttributes({"comprarEntradaDTO", "evento"})
@RequestMapping("/evento/comprar")
public class EntradasController {

    @Autowired
    EventosDAO eventosDAO;

    @GetMapping("/paso1")
    public String paso1GET(Model model, ComprarEntradaDTO comprarEntradaDTO) {

        List<Evento> eventos = eventosDAO.findAll();
        model.addAttribute("eventos", eventos);

        model.addAttribute("comprarEntradaDTO", comprarEntradaDTO);

        log.info("paso1");
        log.info("----------> comprarEntradaDTO = {}", comprarEntradaDTO);

        return "paso1";

    }

    @GetMapping("/paso2")
    public String paso2GET(Model model, @Valid @ModelAttribute("comprarEntradaDTO") ComprarEntradaDTO comprarEntradaDTO, BindingResult bindingResult) {

        Evento evento = eventosDAO.findById(comprarEntradaDTO.getIdEvento());
        model.addAttribute("evento", evento);

        return "paso2";

    }

    @PostMapping("/paso2")
    public String paso1POST(@Valid ComprarEntradaDTO comprarEntradaDTO, BindingResult bindingResult, Model model){

        if(bindingResult.hasErrors()){

            List<Evento> eventos = eventosDAO.findAll();
            model.addAttribute("eventos", eventos);

            return "paso1";

        }

        Evento evento = eventosDAO.findById(comprarEntradaDTO.getIdEvento());
        model.addAttribute("evento", evento);

        model.addAttribute("comprarEntradaDTO", comprarEntradaDTO);

        log.info("paso2");
        log.info("----------> comprarEntradaDTO = {}", comprarEntradaDTO);

        return "paso2";

    }

    @PostMapping("/paso3")
    public String paso2POST(@Valid ComprarEntradaDTO comprarEntradaDTO, BindingResult bindingResult, @ModelAttribute Evento evento, Model model) {

        String zona = comprarEntradaDTO.getZona();

        double recargo = 0;
        double precioEntrada = evento.getPrecioBase();
        double precioEntradaTotal = 0;
        double precioTotal = 0;
        int numEntradas = comprarEntradaDTO.getCantidadEntradas();

        String txt = "Precio base (General): " + precioEntrada + "€";

        if(zona.equals("GRADA")) {

            recargo = evento.getRecargoGrada();
            precioEntradaTotal = precioEntrada + recargo;
            precioTotal = numEntradas * precioEntradaTotal;

            txt += "<br/>Recargo por zona (GRADA): +" + recargo + "€";
            txt += "<br/><br/>Precio por entrada: " + precioEntradaTotal + "€";
            txt += "<br/>Precio Total: " + precioTotal + "€";


        } else if(zona.equals("VIP")) {

            recargo = evento.getRecargoVip();
            precioEntradaTotal = precioEntrada + recargo;
            precioTotal = numEntradas * precioEntradaTotal;

            txt += "<br/>Recargo por zona (VIP): +" + recargo + "€";
            txt += "<br/><br/>Precio por entrada: " + precioEntradaTotal + "€";
            txt += "<br/>Precio Total: " + precioTotal + "€";


        } else if(zona.equals("GENERAL")) {

            precioEntradaTotal = precioEntrada;
            precioTotal = numEntradas * precioEntradaTotal;

            txt += "<br/><br/>Precio por entrada: " + precioEntradaTotal + "€";
            txt += "<br/>Precio Total: " + precioTotal + "€";

        }

        comprarEntradaDTO.setPrecioUnitario(precioEntradaTotal);
        comprarEntradaDTO.setPrecioTotal(precioTotal);

        model.addAttribute("texto", txt);

        log.info("paso3");
        log.info("txt ***************** {}", txt);
        log.info("----------> comprarEntradaDTO = {}", comprarEntradaDTO);

        return "paso3";

    }

    @PostMapping("completa")
    public String paso3POST(@ModelAttribute Evento evento , Model model, @Valid @ModelAttribute("comprarEntradaDTO") ComprarEntradaDTO comprarEntradaDTO, BindingResult bindingResult) {

        if(bindingResult.hasErrors()){

            model.addAttribute("evento", evento);

            return "paso3";

        }

        ComprarEntradas comprarEntradas = ComprarEntradas.builder()
                .eventoId(comprarEntradaDTO.getIdEvento())
                .nombreComprador(comprarEntradaDTO.getNombreComprador())
                .emailComprador(comprarEntradaDTO.getEmailComprador())
                .numeroEntradas(comprarEntradaDTO.getCantidadEntradas())
                .precioUnitario(comprarEntradaDTO.getPrecioUnitario())
                .precioTotal(comprarEntradaDTO.getPrecioTotal())
                .fechaCompra(LocalDateTime.now())
                .build();

        comprarEntradas = eventosDAO.createEntrada(comprarEntradas);

        model.addAttribute("comprarEntradas", comprarEntradas);
        model.addAttribute("evento", evento);

        return "completa";

    }

    @GetMapping("completa")
    public String fin() {

        return "redirect:/evento/comprar/paso1";

    }


}

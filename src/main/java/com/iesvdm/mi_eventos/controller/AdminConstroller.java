package com.iesvdm.mi_eventos.controller;

import com.iesvdm.mi_eventos.dto.EventoDTO;
import com.iesvdm.mi_eventos.model.Evento;
import com.iesvdm.mi_eventos.repository.EventosDAO;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@Slf4j
@RequestMapping("/admin")
@SessionAttributes({"eventos"})
public class AdminConstroller {

    @Autowired
    EventosDAO eventosDAO;

    @GetMapping("/eventos")
    public String eventosGet(Model model){

        List<Evento> eventos = eventosDAO.findAll();

        model.addAttribute("eventos",eventos);

        return "adminEventos";

    }

    @GetMapping("/eventos/crear")
    public String añadirEvento(Model model){

        model.addAttribute("eventoDTO",  new EventoDTO());

        return "crear";

    }

    @PostMapping("/eventos/crear")
    public String crearEvento(@Valid @ModelAttribute() EventoDTO eventoDTO, BindingResult bindingResult, Model model){

        if(bindingResult.hasErrors()){

            return "crear";

        }

        Evento evento = new Evento();

        evento.setNombre(eventoDTO.getNombre());
        evento.setDescripcion(eventoDTO.getDescripcion());
        evento.setFechaHora(eventoDTO.getFechaHora());
        evento.setLugar(eventoDTO.getLugar());
        evento.setPrecioBase(eventoDTO.getPrecioBase());
        evento.setRecargoGrada(eventoDTO.getRecargoGrada());
        evento.setRecargoVip(eventoDTO.getRecargoVip());

        log.info("------------------> evento:{}",evento);
        log.info("------------------> eventoDTO:{}",eventoDTO);

        eventosDAO.createEvento(evento);

        return "redirect:/admin/eventos";

    }

    @GetMapping("/eventos/borrar/{id}")
    private String eliminarEvento(Model model, @PathVariable Long id){

        Evento evento = eventosDAO.findById(id);

        model.addAttribute("evento",evento);

        return "eliminar";

    }

    @PostMapping("/eventos/borrar/{id}")
    public String borrarEvento(Model model, Evento evento){

        log.info("-------------------> evento:{}",evento);

        eventosDAO.eliminarEvento(evento.getId());

        return "redirect:/admin/eventos";

    }

    @GetMapping("/eventos/editar/{id}")
    public String editarEvento(Model model, @PathVariable Long id){

        Evento evento = eventosDAO.findById(id);
        EventoDTO eventoDTO = new EventoDTO();

        model.addAttribute("evento",evento);
        model.addAttribute("eventoDTO",  eventoDTO);

        return "editar";

    }

    @PostMapping("/eventos/editar/{id}")
    public String editarEventoPost (Model model, Evento evento, @ModelAttribute() @Valid EventoDTO eventoDTO, BindingResult bindingResult) {

        if(bindingResult.hasErrors()) {

            return "editar";

        }

        evento.setId(eventoDTO.getId());
        evento.setNombre(eventoDTO.getNombre());
        evento.setDescripcion(eventoDTO.getDescripcion());
        evento.setFechaHora(eventoDTO.getFechaHora());
        evento.setLugar(eventoDTO.getLugar());
        evento.setPrecioBase(eventoDTO.getPrecioBase());
        evento.setRecargoGrada(eventoDTO.getRecargoGrada());
        evento.setRecargoVip(eventoDTO.getRecargoVip());

        log.info("********************************> evento:{}",evento);
        log.info("********************************** eventoDTO:{}",eventoDTO);

        eventosDAO.actualizarEvento(evento);

        return "redirect:/admin/eventos";

    }



}

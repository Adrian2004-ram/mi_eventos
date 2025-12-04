package com.iesvdm.mi_eventos;

import com.iesvdm.mi_eventos.model.Evento;
import com.iesvdm.mi_eventos.repository.EventosDAO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class MiEventosApplicationTests {

    @Test
    void contextLoads() {
    }

    @Autowired
    EventosDAO eventosDAO;

    @Test
    void findById() {

        Evento evento = eventosDAO.findById((long) 1);

        System.out.println(evento);

    }

}

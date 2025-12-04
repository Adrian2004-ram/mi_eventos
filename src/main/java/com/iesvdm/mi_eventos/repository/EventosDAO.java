package com.iesvdm.mi_eventos.repository;

import com.iesvdm.mi_eventos.model.ComprarEntradas;
import com.iesvdm.mi_eventos.model.Evento;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public class EventosDAO {

    private final JdbcTemplate jdbcTemplate;

    public EventosDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Evento> findAll(){

        String sql = "SELECT * FROM eventos";

        List<Evento> eventos = jdbcTemplate.query(
                sql,
                (rs, rowNum) -> Evento.builder()
                        .id(rs.getLong("id"))
                        .nombre(rs.getString("nombre"))
                        .descripcion(rs.getString("descripcion"))
                        .fechaHora(rs.getTimestamp("fecha_hora").toLocalDateTime())
                        .lugar(rs.getString("lugar"))
                        .precioBase(rs.getDouble("precio_base"))
                        .recargoGrada(rs.getDouble("recargo_grada"))
                        .recargoVip(rs.getDouble("recargo_vip"))
                        .build());

        return eventos;

    }

    public void createEvento(Evento evento){

        String sql = """
                insert into eventos(nombre, descripcion, fecha_hora, lugar, precio_base, recargo_grada, recargo_vip)
                values(?,?,?,?,?,?,?)
                """;

        KeyHolder keyHolder = new GeneratedKeyHolder();
        String[] ids = {"id"};

        jdbcTemplate.update(con -> {
                PreparedStatement ps = con.prepareStatement(sql, ids);
                ps.setString(1, evento.getNombre());
                ps.setString(2, evento.getDescripcion());
                ps.setTimestamp(3, Timestamp.valueOf(evento.getFechaHora()));
                ps.setString(4, evento.getLugar());
                ps.setDouble(5, evento.getPrecioBase());
                ps.setDouble(6, evento.getRecargoGrada());
                ps.setDouble(7, evento.getRecargoVip());
                return ps;
        }, keyHolder);

        evento.setId(keyHolder.getKey().longValue());

    }

    public void eliminarEvento(Long  eventoId){

        int row = jdbcTemplate.update("""
            DELETE FROM compra_entradas WHERE id = ?
        """, eventoId);

        int rowUpdate = jdbcTemplate.update("""
            DELETE FROM eventos WHERE  id = ?
        """, eventoId);

    }

    public void actualizarEvento(Evento evento) {

        var update = jdbcTemplate.update("""
            update eventos set nombre=?, descripcion=?, fecha_hora=?, lugar=?, precio_base=?, recargo_grada=?, recargo_vip=? 
          where id=?
        """,
                evento.getNombre(),
                evento.getDescripcion(),
                evento.getFechaHora(),
                evento.getLugar(),
                evento.getPrecioBase(),
                evento.getRecargoGrada(),
                evento.getRecargoVip(),
                evento.getId());

    }

    public Evento findById(Long id){

        String sql = "SELECT * FROM eventos WHERE id = ?";

        Evento eventos = jdbcTemplate.queryForObject(
                sql,
                (rs, rowNum) -> Evento.builder()
                        .id(rs.getLong("id"))
                        .nombre(rs.getString("nombre"))
                        .descripcion(rs.getString("descripcion"))
                        .fechaHora(rs.getTimestamp("fecha_hora").toLocalDateTime())
                        .lugar(rs.getString("lugar"))
                        .precioBase(rs.getDouble("precio_base"))
                        .recargoGrada(rs.getDouble("recargo_grada"))
                        .recargoVip(rs.getDouble("recargo_vip"))
                        .build()
                , id);

        return eventos;

    }

    public ComprarEntradas createEntrada(ComprarEntradas comprarEntradas){

        String sql = """
                insert into compra_entradas(evento_id, nombre_comprador, email_comprador, numero_entradas, precio_unitario, precio_total, fecha_compra)
                values(?,?,?,?,?,?,?)
                """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        String[] ids = {"id"};

        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, ids);
            ps.setLong(1, comprarEntradas.getEventoId());
            ps.setString(2, comprarEntradas.getNombreComprador());
            ps.setString(3, comprarEntradas.getEmailComprador());
            ps.setInt(4, comprarEntradas.getNumeroEntradas());
            ps.setDouble(5, comprarEntradas.getPrecioUnitario());
            ps.setDouble(6, comprarEntradas.getPrecioTotal());
            ps.setTimestamp(7, Timestamp.valueOf(comprarEntradas.getFechaCompra()));
            return ps;
        }, keyHolder);

        comprarEntradas.setId(keyHolder.getKey().longValue());

        return comprarEntradas;

    }

}

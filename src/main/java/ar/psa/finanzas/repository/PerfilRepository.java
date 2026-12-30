package ar.psa.finanzas.repository;

import ar.psa.finanzas.domain.Perfil;
import java.sql.PreparedStatement;
import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

@Repository
public class PerfilRepository {

    private static final RowMapper<Perfil> MAPPER = (rs, i) ->
            new Perfil(rs.getLong("id"), rs.getString("nombre"), rs.getBigDecimal("tarifa_hora"));

    private final JdbcTemplate jdbc;

    public PerfilRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Perfil guardar(Perfil perfil) {
        KeyHolder clave = new GeneratedKeyHolder();
        jdbc.update(conexion -> {
            PreparedStatement sentencia = conexion.prepareStatement(
                    "INSERT INTO perfil (nombre, tarifa_hora) VALUES (?, ?)", new String[] {"id"});
            sentencia.setString(1, perfil.nombre());
            sentencia.setBigDecimal(2, perfil.tarifaHora());
            return sentencia;
        }, clave);
        return new Perfil(clave.getKey().longValue(), perfil.nombre(), perfil.tarifaHora());
    }

    public void actualizar(Perfil perfil) {
        jdbc.update("UPDATE perfil SET nombre = ?, tarifa_hora = ? WHERE id = ?",
                perfil.nombre(), perfil.tarifaHora(), perfil.id());
    }

    public Optional<Perfil> buscarPorId(Long id) {
        return jdbc.query("SELECT id, nombre, tarifa_hora FROM perfil WHERE id = ?", MAPPER, id)
                .stream().findFirst();
    }

    public Optional<Perfil> buscarPorNombre(String nombre) {
        return jdbc.query("SELECT id, nombre, tarifa_hora FROM perfil WHERE LOWER(nombre) = LOWER(?)",
                MAPPER, nombre).stream().findFirst();
    }

    public List<Perfil> listar() {
        return jdbc.query("SELECT id, nombre, tarifa_hora FROM perfil ORDER BY nombre", MAPPER);
    }
}

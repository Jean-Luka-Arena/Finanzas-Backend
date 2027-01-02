package ar.psa.finanzas.repository;

import java.util.HashMap;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class EmpleadoPerfilRepository {

    private final JdbcTemplate jdbc;

    public EmpleadoPerfilRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void asignar(String legajo, Long perfilId) {
        jdbc.update("DELETE FROM empleado_perfil WHERE legajo = ?", legajo);
        jdbc.update("INSERT INTO empleado_perfil (legajo, perfil_id) VALUES (?, ?)", legajo, perfilId);
    }

    /** Devuelve legajo → id de perfil. */
    public Map<String, Long> asignaciones() {
        Map<String, Long> asignaciones = new HashMap<>();
        jdbc.query("SELECT legajo, perfil_id FROM empleado_perfil",
                rs -> {
                    asignaciones.put(rs.getString("legajo"), rs.getLong("perfil_id"));
                });
        return asignaciones;
    }
}

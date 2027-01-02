package ar.psa.finanzas.repository;

import ar.psa.finanzas.domain.ConfiguracionCobro;
import ar.psa.finanzas.domain.Modalidad;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class ConfiguracionRepository {

    private final JdbcTemplate jdbc;

    public ConfiguracionRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void guardar(ConfiguracionCobro c) {
        jdbc.update("DELETE FROM configuracion_cobro WHERE proyecto_codigo = ?", c.proyectoCodigo());
        jdbc.update("INSERT INTO configuracion_cobro (proyecto_codigo, modalidad, markup, precio_acordado) "
                        + "VALUES (?, ?, ?, ?)",
                c.proyectoCodigo(), c.modalidad().name(), c.markup(), c.precioAcordado());
    }

    public Optional<ConfiguracionCobro> buscar(String proyectoCodigo) {
        return jdbc.query("SELECT proyecto_codigo, modalidad, markup, precio_acordado "
                        + "FROM configuracion_cobro WHERE proyecto_codigo = ?",
                (rs, i) -> new ConfiguracionCobro(
                        rs.getString("proyecto_codigo"),
                        Modalidad.valueOf(rs.getString("modalidad")),
                        rs.getBigDecimal("markup"),
                        rs.getBigDecimal("precio_acordado")),
                proyectoCodigo).stream().findFirst();
    }
}

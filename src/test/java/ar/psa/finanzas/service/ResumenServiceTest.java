package ar.psa.finanzas.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

import ar.psa.finanzas.client.EmpleadoImplementaciones;
import ar.psa.finanzas.client.ImplementacionesClient;
import ar.psa.finanzas.client.ProyectoImplementaciones;
import ar.psa.finanzas.client.TareaImplementaciones;
import ar.psa.finanzas.domain.Modalidad;
import ar.psa.finanzas.domain.exception.ProyectoSinConfigurarException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootTest
@AutoConfigureTestDatabase
class ResumenServiceTest {

    @Autowired
    private ResumenService service;

    @Autowired
    private PerfilService perfiles;

    @Autowired
    private EmpleadoService empleados;

    @Autowired
    private ConfiguracionService configuraciones;

    @Autowired
    private JdbcTemplate jdbc;

    @MockBean
    private ImplementacionesClient implementaciones;

    @BeforeEach
    void preparar() {
        jdbc.update("DELETE FROM configuracion_cobro");
        jdbc.update("DELETE FROM empleado_perfil");
        jdbc.update("DELETE FROM perfil");
        when(implementaciones.empleados()).thenReturn(
                List.of(new EmpleadoImplementaciones("L-1", "Ana", new BigDecimal("25"))));
        when(implementaciones.proyecto("P-1"))
                .thenReturn(Optional.of(new ProyectoImplementaciones("P-1", "Alta", "Por hora")));
        conTareas(tarea("T-1", "EN_CURSO", "10", null));
    }

    private static TareaImplementaciones tarea(String codigo, String estado, String horas, String costo) {
        return new TareaImplementaciones(codigo, "L-1", estado, new BigDecimal(horas),
                costo == null ? null : new BigDecimal(costo));
    }

    private void conTareas(TareaImplementaciones... tareas) {
        when(implementaciones.tareas("P-1")).thenReturn(List.of(tareas));
    }

    private void asignarSenior() {
        empleados.asignarPerfil("L-1", perfiles.crear("Senior", new BigDecimal("40")).id());
    }

    private void configurar(Modalidad modalidad, String precio) {
        configuraciones.guardar("P-1", modalidad, null, precio == null ? null : new BigDecimal(precio));
    }

    @Test
    void calculaCostoYFacturablePorTiempoYMateriales() {
        asignarSenior();
        configurar(Modalidad.TIEMPO_Y_MATERIALES, null);

        ResumenProyecto resumen = service.resumir("P-1");

        assertThat(resumen.costo()).isEqualByComparingTo("250");
        assertThat(resumen.facturable()).isEqualByComparingTo("520");
        assertThat(resumen.avisos()).isEmpty();
    }

    @Test
    void usaElCostoAplicadoALaTareaSiViene() {
        asignarSenior();
        configurar(Modalidad.TIEMPO_Y_MATERIALES, null);
        conTareas(tarea("T-1", "EN_CURSO", "10", "20"));

        assertThat(service.resumir("P-1").costo()).isEqualByComparingTo("200");
    }

    @Test
    void sumaLasTareasPorEmpleadoIncluidasLasCanceladas() {
        asignarSenior();
        configurar(Modalidad.TIEMPO_Y_MATERIALES, null);
        conTareas(tarea("T-1", "EN_CURSO", "10", null), tarea("T-2", "CANCELADA", "5", null));

        ResumenProyecto resumen = service.resumir("P-1");

        assertThat(resumen.horas()).isEqualByComparingTo("15");
        assertThat(resumen.detalle()).singleElement()
                .satisfies(d -> assertThat(d.facturable()).isEqualByComparingTo("780"));
    }

    @Test
    void llaveEnManoFacturaElPrecioAcordado() {
        configurar(Modalidad.LLAVE_EN_MANO, "1000");

        assertThat(service.resumir("P-1").facturable()).isEqualByComparingTo("1000");
    }

    @Test
    void internoNoSeFactura() {
        configurar(Modalidad.INTERNO, null);

        ResumenProyecto resumen = service.resumir("P-1");

        assertThat(resumen.costo()).isEqualByComparingTo("250");
        assertThat(resumen.facturable()).isEqualByComparingTo("0");
    }

    @Test
    void avisaSiUnEmpleadoNoTienePerfil() {
        configurar(Modalidad.TIEMPO_Y_MATERIALES, null);

        ResumenProyecto resumen = service.resumir("P-1");

        assertThat(resumen.facturable()).isEqualByComparingTo("0");
        assertThat(resumen.avisos()).singleElement().asString().contains("L-1");
    }

    @Test
    void rechazaUnProyectoSinConfigurar() {
        assertThatThrownBy(() -> service.resumir("P-1"))
                .isInstanceOf(ProyectoSinConfigurarException.class);
    }
}

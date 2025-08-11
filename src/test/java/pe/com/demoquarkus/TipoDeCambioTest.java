package java.pe.com.demoquarkus.test;

import com.xbank.cambio.service.CambioService;
import com.xbank.cambio.repository.ConsultaCambioRepository;
import jakarta.inject.Inject;
import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
public class CambioServiceTest {

    @Inject
    CambioService service;

    @Inject
    ConsultaCambioRepository repo;

    @Test
    public void testLimiteConsultas() {
        String dni = "12345678";
        for (int i = 0; i < 10; i++) {
            service.registrarConsulta(dni);
        }
        assertFalse(service.puedeConsultar(dni));
    }
}
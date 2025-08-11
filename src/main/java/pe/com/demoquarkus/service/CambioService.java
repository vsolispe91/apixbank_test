package java.pe.com.demoquarkus.service;

import com.xbank.cambio.model.ConsultaCambio;
import com.xbank.cambio.repository.ConsultaCambioRepository;
import com.xbank.cambio.client.TipoCambioClient;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.math.BigDecimal;
import java.time.LocalDate;

@ApplicationScoped
public class CambioService {

    @Inject
    ConsultaCambioRepository repo;

    @Inject
    TipoCambioClient client;

    public boolean puedeConsultar(String dni) {
        return repo.contarConsultasHoy(dni) < 10;
    }

    public void registrarConsulta(String dni) {
        ConsultaCambio consulta = new ConsultaCambio();
        consulta.dni = dni;
        consulta.fechaConsulta = LocalDate.now();
        consulta.persist();
    }

    public BigDecimal obtenerTipoCambio() {
        return client.obtenerTipoCambio();
    }
}
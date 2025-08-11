package java.pe.com.demoquarkus.repository;

import java.pe.com.demoquarkus.ConsultaCambio;
import jakarta.enterprise.context.ApplicationScoped;
import io.quarkus.hibernate.orm.panache.PanacheRepository;

import java.time.LocalDate;

@ApplicationScoped
public class ConsultaCambioRepository implements PanacheRepository<ConsultaCambio> {

    public long contarConsultasHoy(String dni) {
        return count("dni = ?1 and fechaConsulta = ?2", dni, LocalDate.now());
    }
}
package java.pe.com.demoquarkus.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import java.time.LocalDate;

@Entity
public class ConsultaCambio extends PanacheEntity {
    public String dni;
    public LocalDate fechaConsulta;
}

package java.pe.com.demoquarkus.client;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.math.BigDecimal;

@Path("/externo/tipo-cambio")
@RegisterRestClient(configKey = "tipo-cambio-api")
public interface TipoCambioClient {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    BigDecimal obtenerTipoCambio();
}
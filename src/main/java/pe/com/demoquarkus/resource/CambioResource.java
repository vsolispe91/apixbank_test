package com.xbank.cambio.api;

import com.xbank.cambio.model.TipoCambioResponse;
import com.xbank.cambio.service.CambioService;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/cambio")
public class CambioResource {

    @Inject
    CambioService service;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response consultar(@QueryParam("dni") String dni) {
        if (dni == null || dni.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST)
                           .entity("El campo dni es obligatorio").build();
        }

        if (!service.puedeConsultar(dni)) {
            return Response.status(Response.Status.TOO_MANY_REQUESTS)
                           .entity("Has superado el límite de 10 consultas por día").build();
        }

        service.registrarConsulta(dni);
        return Response.ok(new TipoCambioResponse(service.obtenerTipoCambio())).build();
    }
}
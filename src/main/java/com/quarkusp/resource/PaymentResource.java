package com.quarkusp.resource;

import com.quarkusp.model.Payment;
import com.quarkusp.service.PaymentService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

@Path("/payment")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PaymentResource {

    @Inject
    PaymentService service;

    @GET
    @Path("/{clientId}")
    @Produces(MediaType.APPLICATION_JSON)
    public List<Payment> list(
            @PathParam("clientId") String clientId
    ){
        return service.findAll(clientId);

    }

}

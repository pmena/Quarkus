package com.quarkusp.repository;

import com.quarkusp.model.Payment;
import jakarta.enterprise.context.ApplicationScoped;
import io.quarkus.hibernate.orm.panache.PanacheRepository;

@ApplicationScoped
public class PaymentRepository implements PanacheRepository<Payment> {
}

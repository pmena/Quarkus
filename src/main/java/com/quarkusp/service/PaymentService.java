package com.quarkusp.service;

import com.quarkusp.model.Payment;
import com.quarkusp.repository.PaymentRepository;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.Comparator;
import java.util.List;

@ApplicationScoped
public class PaymentService {

    @Inject
    PaymentRepository repository;

    public List<Payment> findAll(String id){
        return repository.find(
                  "clientId = ?1",
                        Sort.by("paymentId").descending(),
                        id
                )
                .list();
    }
}

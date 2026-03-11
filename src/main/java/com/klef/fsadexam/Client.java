package com.klef.fsadexam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import jakarta.transaction.Transactional;

@Component
public class ClientDemo implements CommandLineRunner
{
    @Autowired
    PaymentRepository repo;

    @Override
    @Transactional
    public void run(String... args) throws Exception
    {
        // Insert record
        Payment p = new Payment();
        p.setId(101);
        p.setName("Akhil");
        p.setDate("11-03-2026");
        p.setStatus("Success");

        repo.save(p);
        System.out.println("Record Inserted");

        // Delete using HQL
        repo.deleteByPaymentId(101);
        System.out.println("Record Deleted");
    }
}
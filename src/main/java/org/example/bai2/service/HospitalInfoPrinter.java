package org.example.bai2.service;

import org.example.bai2.model.Hospital;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class HospitalInfoPrinter implements CommandLineRunner {
    private final Hospital hospital;

    public HospitalInfoPrinter(Hospital hospital) {
        this.hospital = hospital;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Hospital Name: " + hospital.getHospitalName());
        System.out.println("Hospital Hotline: " + hospital.getHospitalHotline());
    }
}

package org.example.bai2.model;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Hospital {
    @Value("${hospital_name}")
    private String hospitalName;
    @Value("${hospital_hotline}")
    private String hospitalHotline;

    @PostConstruct
    public void printHospitalInfo() {
        System.out.println("Hospital Name: " + hospitalName);
        System.out.println("Hospital Hotline: " + hospitalHotline);
    }
}

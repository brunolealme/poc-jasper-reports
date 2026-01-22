package com.sample.demo_reports;

import com.sample.demo_reports.business.ReportService;
import com.sample.demo_reports.vo.CourseCertificate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@SpringBootApplication
public class App implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }

    @Autowired
    ReportService service;

    @Override
    public void run(String... args) throws Exception {
        final DateTimeFormatter pattern = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        CourseCertificate cert = new CourseCertificate(
                "Joao Da Silva",
                "Letras",
                "UNIVERSIDADE FEDERAL DO MARANHAO - UFMA",
                "1234567890-90",
                "09087654435",
                LocalDate.parse("10/09/2024", pattern),
                LocalDate.parse("01/01/2026", pattern));

        service.generateReport(cert);
    }
}
